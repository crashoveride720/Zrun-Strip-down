package com.baidu.datahub;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.datahub.protocol.IRequestListenerProtocol;
import com.baidu.datahub.protocol.OrderInfoProtocol;
import com.baidu.datahub.protocol.RoutePlanNodeProtocol;
import com.baidu.datahub.protocol.ShareETAInfoProtocol;
import com.baidu.datahub.protocol.ShareLocationInfoProtocol;
import com.baidu.datahub.protocol.ShareRouteInfoProtocol;
import com.baidu.datahub.protocol.SyncShareImpl;
import com.baidu.datahub.protocol.TokenInfoProtocol;
import com.baidu.datahub.protocol.WayPointInfoProtocol;
import com.baidu.mapapi.CoordType;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ShareLocationManager {
    private static final int CAR_POOL_PARENT_ORDER_STATUS = 10;
    private static final int DB_VERSION = 6;
    private static final String DEFAULT_PARENT_ORDER_ID = "-+~$#empty_parent_id#$~+-";
    private static final String ETA_PROTOCOL_V_SECOND = "v2";
    private static final String ETA_PROTOCOL_V_THIRD = "v3";
    private static final long MAX_ORDER = 50;
    private static final int MAX_RETRY_TIMES_NET_ERROR = 2;
    private static final int MAX_RETRY_TIMES_PART_REG_FAILED = 1;
    private static final int MAX_RETRY_TIMES_SERVER_ERROR = 1;
    private static final String TAG = "ShareLocationManager";
    private String mAuthToken;
    private BaseRequest mBaseRequest;
    private BDCache mCache;
    private int mCountRegisterNetError;
    private int mCountRegisterPartFailed;
    private int mCountRegisterServerError;
    private int mCountUpdateDriverStatusError;
    private int mCountUpdateNetError;
    private int mCountUpdateRouteInfoError;
    private int mCountUpdateServerError;
    private String mCuid;
    private SQLiteDatabase mDatabase;
    private boolean mFirstInitTimer;
    private String mHashCode;
    private int mInterval;
    private boolean mIsOrderRegisted;
    private boolean mIsStopSynServer;
    private long mLastLocationChangeTime;
    private long mLastUpdateLocResponseTime;
    private int mLastUpdateLocationStatus;
    private NavigationType mNavigationType;
    private int mOrderType;
    private OrderInfoProtocol mParentOrderInfo;
    private String mRouteID;
    private ShareLocationHandler mShareLocationHandler;
    private SyncShareImpl mShareManagerImpl;
    private final Set<String> mUnRegisterOrderSet;
    private TimerTask mUpdateInfoTask;
    private Timer mUpdateInfoTimer;
    private DataStatus mUploadStatus;

    /* JADX INFO: renamed from: com.baidu.datahub.ShareLocationManager$11 */
    public static /* synthetic */ class C360111 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$mapapi$CoordType;

        static {
            int[] iArr = new int[CoordType.values().length];
            $SwitchMap$com$baidu$mapapi$CoordType = iArr;
            try {
                iArr[CoordType.GCJ02.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$CoordType[CoordType.BD09LL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum DataStatus {
        ready,
        success,
        error,
        process
    }

    public class ShareLocationHandler extends Handler {
        public ShareLocationHandler() {
        }

        private boolean handleLocationChange(Message message) throws Throwable {
            if (message == null || message.obj == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]: msg is null");
                return false;
            }
            boolean z10 = ShareLocationManager.this.mIsStopSynServer;
            ShareLocationManager shareLocationManager = ShareLocationManager.this;
            if (z10) {
                shareLocationManager.mUpdateInfoTask.cancel();
                ShareLocationManager.this.mUpdateInfoTimer.cancel();
                return false;
            }
            if (!shareLocationManager.mFirstInitTimer) {
                ShareLocationManager.this.mUpdateInfoTimer.schedule(ShareLocationManager.this.mUpdateInfoTask, new Date(), ShareLocationManager.this.mInterval * 1000);
                ShareLocationManager.this.mFirstInitTimer = true;
            }
            if (ShareLocationManager.this.isParentOrderInfoEmpty()) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]: mParentOrderInfo is null");
                return false;
            }
            ShareLocationInfoProtocol shareLocationInfoProtocol = (ShareLocationInfoProtocol) message.obj;
            if (shareLocationInfoProtocol == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]: locationInfo is null");
                return false;
            }
            if (ShareLocationManager.this.mParentOrderInfo.orderType == 0) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]: BNOrderInfo.OrderType.NORMAL_ORDER == mParentOrderInfo.orderType");
                List<? extends OrderInfoProtocol> list = shareLocationInfoProtocol.orderInfos;
                if (list == null || list.size() <= 0) {
                    BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]:locationInfo.orderInfos is empty");
                    return false;
                }
                OrderInfoProtocol orderInfoProtocol = shareLocationInfoProtocol.orderInfos.get(0);
                if (orderInfoProtocol == null) {
                    BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]:orderInfo is null");
                    return false;
                }
                if (orderInfoProtocol.orderState != ShareLocationManager.this.mParentOrderInfo.orderState) {
                    BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]:orderState not match parent order");
                    return false;
                }
            }
            ShareLocationInfo shareLocationInfo = new ShareLocationInfo();
            if (Math.abs(shareLocationInfoProtocol.gpsLatitude) > 90.0d || Math.abs(shareLocationInfoProtocol.gpsLongitude) > 180.0d || Math.abs(shareLocationInfoProtocol.postLatitude) > 90.0d || Math.abs(shareLocationInfoProtocol.postLongitude) > 180.0d) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleLocationChange]: gps info invalid, gpsLatitude:" + shareLocationInfoProtocol.gpsLatitude + "gpsLongitude:" + shareLocationInfoProtocol.gpsLongitude + "postLatitude:" + shareLocationInfoProtocol.postLatitude + "postLongitude:" + shareLocationInfoProtocol.postLongitude);
                return false;
            }
            shareLocationInfo.setTimestamp(System.currentTimeMillis() / 1000);
            shareLocationInfo.setInfo(shareLocationInfoProtocol);
            ShareLocationManager.this.mCache.addLocationInfoToCache(shareLocationInfo);
            String str = ((int) (shareLocationInfoProtocol.postLongitude * 100000.0d)) + SystemInfoUtil.COMMA + ((int) (shareLocationInfoProtocol.postLatitude * 100000.0d));
            HashMap map = new HashMap();
            ShareLocationManager.this.generateRunAndRemainInfo(map);
            String str2 = map.containsKey("remain") ? (String) map.get("remain") : "";
            HashMap map2 = new HashMap();
            map2.put("w.1.7.5", str);
            map2.put("w.1.7.3", str2);
            if (ShareLocationManager.this.mLastLocationChangeTime == 0) {
                ShareLocationManager.this.mLastLocationChangeTime = System.currentTimeMillis();
                ShareLocationManager.this.addUserOp(shareLocationInfoProtocol.orderInfos, map2);
            } else if (System.currentTimeMillis() - ShareLocationManager.this.mLastLocationChangeTime >= 60000) {
                ShareLocationManager.this.mLastLocationChangeTime = System.currentTimeMillis();
                ShareLocationManager.this.addUserOp(shareLocationInfoProtocol.orderInfos, map2);
            }
            return true;
        }

        private void handleOrderUpdateImp(List<OrderInfoProtocol> list) {
            for (OrderInfoProtocol orderInfoProtocol : list) {
                if (orderInfoProtocol != null) {
                    ShareLocationManager.this.updateOrder(orderInfoProtocol);
                    if (ShareLocationManager.this.mShareManagerImpl != null) {
                        ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.2", orderInfoProtocol.getOrderId(), orderInfoProtocol.driverId, ShareLocationManager.this.mHashCode);
                    }
                }
            }
        }

        private boolean handleRegisterOrder(Message message) throws Throwable {
            Object obj;
            if (message != null && (obj = message.obj) != null) {
                return ShareLocationManager.this.registerOrder((List) obj);
            }
            BDLog.m15580e(ShareLocationManager.TAG, "[handleRegisterOrder]: msg is null");
            return false;
        }

        private boolean handleRougeChanged(Message message) throws Throwable {
            if (message == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleRougeChanged]: msg is null");
                return false;
            }
            ShareRouteInfoProtocol shareRouteInfoProtocol = (ShareRouteInfoProtocol) message.obj;
            if (shareRouteInfoProtocol == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleRougeChanged]: routeInfo is null");
                return false;
            }
            ShareLocationManager.this.loadOrderInfo();
            ShareLocationManager.this.updateRoute(shareRouteInfoProtocol);
            ShareLocationManager.this.updateLocationInfo(shareRouteInfoProtocol.curRouteMD5);
            ShareLocationManager.this.updateWayPointInfo();
            HashMap map = new HashMap();
            map.put("w.1.7.4", shareRouteInfoProtocol.curRouteMD5);
            ShareLocationManager.this.addUserOp(shareRouteInfoProtocol.orderInfos, map);
            return true;
        }

        private boolean handleTokenChanged(Message message) throws Throwable {
            Object obj = message.obj;
            if (obj == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleTokenChanged]: msg is null");
                return false;
            }
            TokenInfoProtocol tokenInfoProtocol = (TokenInfoProtocol) obj;
            if (TextUtils.isEmpty(tokenInfoProtocol.token)) {
                return false;
            }
            ShareLocationManager.this.mAuthToken = tokenInfoProtocol.token;
            BDLog.m15578d(ShareLocationManager.TAG, "orderId:" + tokenInfoProtocol.orderInfo.getOrderId() + "   orderState:" + tokenInfoProtocol.orderInfo.orderState);
            return true;
        }

        private boolean handleUpdateOrder(Message message) throws Throwable {
            Object obj;
            if (message == null || (obj = message.obj) == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleUpdateOrder]: msg is null");
                return false;
            }
            List<OrderInfoProtocol> list = (List) obj;
            if (list.size() <= 0) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleUpdateOrder]: orderInfos is null");
                return false;
            }
            updateParentOrderState(list.get(0));
            ShareLocationManager.this.loadOrderInfo();
            ShareLocationManager shareLocationManager = ShareLocationManager.this;
            shareLocationManager.loadRouteInfo(shareLocationManager.getParentOrderId());
            handleOrderUpdateImp(list);
            ShareLocationManager shareLocationManager2 = ShareLocationManager.this;
            shareLocationManager2.updateLocationInfo(shareLocationManager2.mRouteID);
            ShareLocationManager.this.updateWayPointInfo();
            return true;
        }

        private boolean handleUpdatePosUploadInterval(Message message) throws Throwable {
            if (message == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleUpdatePosUploadInterval]: msg is null");
                return false;
            }
            int i10 = message.arg1;
            if (i10 <= 0) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleUpdatePosUploadInterval]: msg.arg1 <= 0");
                return false;
            }
            ShareLocationManager.this.mInterval = i10;
            ShareLocationManager.this.mUpdateInfoTask.cancel();
            boolean z10 = ShareLocationManager.this.mIsStopSynServer;
            ShareLocationManager shareLocationManager = ShareLocationManager.this;
            if (z10) {
                shareLocationManager.mUpdateInfoTimer.cancel();
                BDLog.m15578d(ShareLocationManager.TAG, "[handleUpdatePosUploadInterval]: cancel mUpdateInfoTimer");
                return false;
            }
            shareLocationManager.mUpdateInfoTask = new TimerTask() { // from class: com.baidu.datahub.ShareLocationManager.ShareLocationHandler.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (DataStatus.process != ShareLocationManager.this.mUploadStatus) {
                        ShareLocationManager.this.loadOrderInfo();
                        ShareLocationManager.this.loadUpdateOrderInfo();
                        ShareLocationManager shareLocationManager2 = ShareLocationManager.this;
                        shareLocationManager2.loadRouteInfo(shareLocationManager2.getParentOrderId());
                        ShareLocationManager shareLocationManager3 = ShareLocationManager.this;
                        shareLocationManager3.updateLocationInfo(shareLocationManager3.mRouteID);
                        ShareLocationManager.this.updateWayPointInfo();
                    }
                }
            };
            ShareLocationManager.this.mUpdateInfoTimer.schedule(ShareLocationManager.this.mUpdateInfoTask, new Date(), ShareLocationManager.this.mInterval * 1000);
            ShareLocationManager.this.mFirstInitTimer = true;
            return true;
        }

        private boolean handlerWayPointStatusChanged(Message message) throws Throwable {
            Object obj = message.obj;
            if (obj == null) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handleTokenChanged]: msg is null");
                return false;
            }
            List list = (List) obj;
            if (list.size() <= 0) {
                BDLog.m15580e(ShareLocationManager.TAG, "[handlerDriverChanged]: wayPointInfos is null");
                return false;
            }
            String parentOrderId = !ShareLocationManager.this.isParentOrderInfoEmpty() ? ShareLocationManager.this.getParentOrderId() : "";
            String strGenerateWayPointsOrderSubSeq = ShareLocationManager.this.generateWayPointsOrderSubSeq(list, parentOrderId, true);
            if (TextUtils.isEmpty(strGenerateWayPointsOrderSubSeq)) {
                BDLog.m15580e(ShareLocationManager.TAG, "generateWayPointsOrderSubSeq empty");
                return false;
            }
            String strWhetherToEncodeParameter = ShareLocationManager.this.whetherToEncodeParameter(strGenerateWayPointsOrderSubSeq, true);
            if (TextUtils.isEmpty(strWhetherToEncodeParameter)) {
                BDLog.m15580e(ShareLocationManager.TAG, "subRowOrdersSeq is empty");
                return false;
            }
            String strGeneratePathPlanWayPointsOrderSubSeq = ShareLocationManager.this.generatePathPlanWayPointsOrderSubSeq(list, parentOrderId, true);
            if (TextUtils.isEmpty(strGeneratePathPlanWayPointsOrderSubSeq)) {
                BDLog.m15580e(ShareLocationManager.TAG, "generateNewWayPointsOrderSubSeq empty");
                return false;
            }
            String strWhetherToEncodeParameter2 = ShareLocationManager.this.whetherToEncodeParameter(strGeneratePathPlanWayPointsOrderSubSeq, true);
            if (!TextUtils.isEmpty(strWhetherToEncodeParameter)) {
                return ShareLocationManager.this.driverOrderChange(strWhetherToEncodeParameter, strWhetherToEncodeParameter2, list.size());
            }
            BDLog.m15580e(ShareLocationManager.TAG, "subNewWayPointOrdersSeq is empty");
            return false;
        }

        private void updateParentOrderState(OrderInfoProtocol orderInfoProtocol) throws Throwable {
            if (ShareLocationManager.this.mParentOrderInfo == null || ShareLocationManager.this.mParentOrderInfo.orderType != 0 || orderInfoProtocol == null) {
                return;
            }
            BDLog.m15580e(ShareLocationManager.TAG, " [updateParentOrderState]: mParentOrderInfo is null");
            if (TextUtils.isEmpty(orderInfoProtocol.preOrderId) || TextUtils.isEmpty(ShareLocationManager.this.mParentOrderInfo.getOrderId()) || ShareLocationManager.this.mParentOrderInfo.getOrderId().equals(orderInfoProtocol.getOrderId())) {
                BDLog.m15580e(ShareLocationManager.TAG, " [updateParentOrderState]: orderState is set");
                ShareLocationManager.this.mParentOrderInfo.orderState = orderInfoProtocol.orderState;
                ShareLocationManager shareLocationManager = ShareLocationManager.this;
                shareLocationManager.insertParentOrderInfoToDataBase(shareLocationManager.mParentOrderInfo);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            super.handleMessage(message);
            int i10 = message.what;
            if (i10 == 1) {
                BDLog.m15578d(ShareLocationManager.TAG, "MSG_SL_LOCATION_CHANGED");
                handleLocationChange(message);
                return;
            }
            if (i10 == 2) {
                BDLog.m15578d(ShareLocationManager.TAG, "MSG_SL_ROUTE_CHANGED");
                handleRougeChanged(message);
                return;
            }
            if (i10 == 3) {
                BDLog.m15578d(ShareLocationManager.TAG, "MSG_SL_SET_DRIVER_POSITION_UPLOAD_INTERVAL");
                handleUpdatePosUploadInterval(message);
                return;
            }
            if (i10 == 30) {
                BDLog.m15578d(ShareLocationManager.TAG, "MSG_SL_DRIVER_CHANGED");
                handlerWayPointStatusChanged(message);
                return;
            }
            switch (i10) {
                case 10:
                    BDLog.m15578d(ShareLocationManager.TAG, "MSG_SL_ORDER_REGISTER");
                    handleRegisterOrder(message);
                    break;
                case 11:
                    BDLog.m15578d(ShareLocationManager.TAG, "MSG_SL_ORDER_UPDATE");
                    handleUpdateOrder(message);
                    break;
                case 12:
                    BDLog.m15578d(ShareLocationManager.TAG, "MSG_SL_TOKEN_CHANGED");
                    handleTokenChanged(message);
                    break;
            }
        }
    }

    public ShareLocationManager(String str, String str2, int i10, SyncShareImpl syncShareImpl) throws Throwable {
        this.mShareLocationHandler = new ShareLocationHandler();
        this.mInterval = 2;
        this.mFirstInitTimer = false;
        this.mUploadStatus = DataStatus.ready;
        this.mBaseRequest = new BaseRequest();
        this.mCountRegisterNetError = 0;
        this.mCountRegisterPartFailed = 0;
        this.mCountRegisterServerError = 0;
        this.mCountUpdateNetError = 0;
        this.mCountUpdateServerError = 0;
        this.mCountUpdateRouteInfoError = 0;
        this.mCountUpdateDriverStatusError = 0;
        this.mLastLocationChangeTime = 0L;
        this.mLastUpdateLocResponseTime = 0L;
        this.mLastUpdateLocationStatus = -1000;
        this.mIsStopSynServer = false;
        this.mIsOrderRegisted = false;
        this.mHashCode = "";
        this.mRouteID = null;
        this.mParentOrderInfo = new OrderInfoProtocol();
        this.mUnRegisterOrderSet = Collections.synchronizedSet(new HashSet());
        this.mUpdateInfoTimer = new Timer();
        this.mUpdateInfoTask = new TimerTask() { // from class: com.baidu.datahub.ShareLocationManager.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (DataStatus.process != ShareLocationManager.this.mUploadStatus) {
                    ShareLocationManager.this.loadOrderInfo();
                    ShareLocationManager.this.loadUpdateOrderInfo();
                    ShareLocationManager shareLocationManager = ShareLocationManager.this;
                    shareLocationManager.loadRouteInfo(shareLocationManager.getParentOrderId());
                    ShareLocationManager shareLocationManager2 = ShareLocationManager.this;
                    shareLocationManager2.updateLocationInfo(shareLocationManager2.mRouteID);
                    ShareLocationManager.this.updateWayPointInfo();
                }
            }
        };
        NavigationType navigationType = NavigationType.DRIVER;
        this.mNavigationType = navigationType;
        initManager(str, str2, i10, syncShareImpl, navigationType);
    }

    public static /* synthetic */ int access$1308(ShareLocationManager shareLocationManager) {
        int i10 = shareLocationManager.mCountUpdateServerError;
        shareLocationManager.mCountUpdateServerError = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$2008(ShareLocationManager shareLocationManager) {
        int i10 = shareLocationManager.mCountUpdateRouteInfoError;
        shareLocationManager.mCountUpdateRouteInfoError = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$2308(ShareLocationManager shareLocationManager) {
        int i10 = shareLocationManager.mCountRegisterNetError;
        shareLocationManager.mCountRegisterNetError = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$2508(ShareLocationManager shareLocationManager) {
        int i10 = shareLocationManager.mCountRegisterServerError;
        shareLocationManager.mCountRegisterServerError = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$3108(ShareLocationManager shareLocationManager) {
        int i10 = shareLocationManager.mCountUpdateDriverStatusError;
        shareLocationManager.mCountUpdateDriverStatusError = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$908(ShareLocationManager shareLocationManager) {
        int i10 = shareLocationManager.mCountUpdateNetError;
        shareLocationManager.mCountUpdateNetError = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLocationUpdateResponseLog(int i10) {
        if (i10 != this.mLastUpdateLocationStatus) {
            SyncShareImpl syncShareImpl = this.mShareManagerImpl;
            if (syncShareImpl != null) {
                syncShareImpl.addUserOP("w.1.7.6", "dl", String.valueOf(i10), this.mHashCode);
            }
            this.mLastUpdateLocationStatus = i10;
            this.mLastUpdateLocResponseTime = System.currentTimeMillis();
            return;
        }
        if (System.currentTimeMillis() - this.mLastUpdateLocResponseTime >= 60000) {
            SyncShareImpl syncShareImpl2 = this.mShareManagerImpl;
            if (syncShareImpl2 != null) {
                syncShareImpl2.addUserOP("w.1.7.6", "dl", String.valueOf(i10), this.mHashCode);
            }
            this.mLastUpdateLocResponseTime = System.currentTimeMillis();
        }
    }

    private void addOrderToUnRegisterList(final String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            BDLog.m15580e(TAG, "[addOrderToUnRegisterList]: orderId is empty");
            return;
        }
        ShareLocationHandler shareLocationHandler = this.mShareLocationHandler;
        if (shareLocationHandler == null) {
            BDLog.m15580e(TAG, "[addOrderToUnRegisterList]: mHandler is null");
        } else {
            shareLocationHandler.post(new Runnable() { // from class: com.baidu.datahub.ShareLocationManager.9
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (ShareLocationManager.this.mUnRegisterOrderSet) {
                        ShareLocationManager.this.mUnRegisterOrderSet.add(str);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUserOp(List<? extends OrderInfoProtocol> list, Map<String, String> map) {
        if (list == null || list.size() <= 0 || map == null || map.size() <= 0) {
            return;
        }
        for (OrderInfoProtocol orderInfoProtocol : list) {
            if (orderInfoProtocol != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                        if (syncShareImpl != null) {
                            syncShareImpl.addUserOP(key, orderInfoProtocol.getOrderId(), value, this.mHashCode);
                        }
                    }
                }
            }
        }
    }

    private boolean appendOneSubSeq(StringBuilder sb2, String str, String str2, RoutePlanNodeProtocol routePlanNodeProtocol, String str3) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            BDLog.m15580e(TAG, "[appendOneSubSeq]:orderId is empty");
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            BDLog.m15580e(TAG, "[appendOneSubSeq]:type is empty");
            return false;
        }
        if (routePlanNodeProtocol == null) {
            BDLog.m15580e(TAG, "[appendOneSubSeq]:routePlanNode is null");
            return false;
        }
        if (TextUtils.isEmpty(str3)) {
            BDLog.m15580e(TAG, "[appendOneSubSeq]:companyServerId is null");
            return false;
        }
        String mD5String = MD5Util.getMD5String(str, str3);
        if (TextUtils.isEmpty(mD5String)) {
            BDLog.m15580e(TAG, "[appendOneSubSeq]:encryptOrderId is empty");
            return false;
        }
        sb2.append(mD5String);
        sb2.append('_');
        sb2.append(str2);
        sb2.append(';');
        sb2.append(routePlanNodeProtocol.getLongitude());
        sb2.append(',');
        sb2.append(routePlanNodeProtocol.getLatitude());
        sb2.append(';');
        sb2.append(whetherToEncodeParameter(routePlanNodeProtocol.getName(), true));
        sb2.append(';');
        sb2.append(routePlanNodeProtocol.getId());
        return true;
    }

    private synchronized void deleteFromDB(String str, ArrayList<String> arrayList) {
        for (String str2 : arrayList) {
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.mDatabase.delete(str, "orderId = ?", new String[]{str2});
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean driverOrderChange(String str, String str2, int i10) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (isParentOrderInfoEmpty()) {
                BDLog.m15580e(TAG, "mParentOrderInfo is null");
                return false;
            }
            HashMap map = new HashMap();
            String parentOrderId = getParentOrderId();
            map.put("order_id", parentOrderId);
            map.put("company", this.mParentOrderInfo.companyServerId);
            map.put("order_attr", this.mParentOrderInfo.driverId);
            map.put("status", Integer.valueOf(this.mParentOrderInfo.orderState));
            map.put("waypoints", str);
            map.put("pathplan_points", str2);
            map.put("trip_mode", getTripMode());
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.mDatabase.delete("driverStatus", "orderId = ?", new String[]{parentOrderId});
                this.mDatabase.execSQL("insert into driverStatus (orderId,companyServerId,driverId,orderState,waypoints,pathplan_points)values(?,?,?,?,?,?)", new String[]{parentOrderId, (String) map.get("company"), (String) map.get("order_attr"), String.valueOf(map.get("status")), str, str2});
            }
            String requestData = getRequestData(map, 0);
            BDLog.m15580e("ShareLocationManager driver data request", requestData);
            return requestUpdateDriverStatus(parentOrderId, requestData, i10);
        }
        BDLog.m15580e(TAG, "waypointsSeq is null");
        return false;
    }

    private OrderInfoProtocol findRegisterOrderInfo(List<OrderInfoProtocol> list, String str) {
        OrderInfoProtocol next;
        if (list == null || list.size() <= 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<OrderInfoProtocol> it = list.iterator();
        loop0: do {
            next = null;
            while (it.hasNext()) {
                next = it.next();
                if (next == null) {
                }
            }
            break loop0;
        } while (!str.equals(MD5Util.getMD5String(next.getOrderId(), next.companyServerId)));
        return next;
    }

    private boolean generateCarpoolOrderSubSeq(List<? extends WayPointInfoProtocol> list, String str, StringBuilder sb2) throws Throwable {
        if (list == null || list.size() <= 0) {
            BDLog.m15580e(TAG, "[generateCarpoolOrderSubSeq]:orderInfoList is empty");
            return false;
        }
        if (sb2 == null) {
            BDLog.m15580e(TAG, "[generateCarpoolOrderSubSeq]:subOrdersSeq is null");
            return false;
        }
        Iterator<? extends WayPointInfoProtocol> it = list.iterator();
        while (it.hasNext()) {
            WayPointInfoProtocol next = it.next();
            if (next != null) {
                String str2 = str;
                StringBuilder sb3 = sb2;
                if (appendOneSubSeq(sb3, next.getOrderId(), next.getType(), next.getNode(), str2)) {
                    if (it.hasNext()) {
                        sb3.append('|');
                    }
                    sb2 = sb3;
                    str = str2;
                }
            }
            return false;
        }
        return true;
    }

    private Map<String, Object> generateOneRegParam(OrderInfoProtocol orderInfoProtocol, String str) throws Throwable {
        String str2;
        String id2;
        String strWhetherToEncodeParameter;
        String str3;
        String id3;
        String strWhetherToEncodeParameter2;
        Object obj;
        String str4;
        HashMap map = null;
        if (orderInfoProtocol == null) {
            return null;
        }
        if (orderInfoProtocol.getOrderId() != null && orderInfoProtocol.companyServerId != null && orderInfoProtocol.driverId != null) {
            map = new HashMap();
            String str5 = "0,0";
            if (orderInfoProtocol.endNode != null) {
                str2 = orderInfoProtocol.endNode.getLongitude() + SystemInfoUtil.COMMA + orderInfoProtocol.endNode.getLatitude();
                id2 = orderInfoProtocol.endNode.getId();
                strWhetherToEncodeParameter = whetherToEncodeParameter(orderInfoProtocol.endNode.getName(), true);
            } else {
                str2 = "0,0";
                id2 = "";
                strWhetherToEncodeParameter = id2;
            }
            if (orderInfoProtocol.pickupNode != null) {
                str3 = orderInfoProtocol.pickupNode.getLongitude() + SystemInfoUtil.COMMA + orderInfoProtocol.pickupNode.getLatitude();
                id3 = orderInfoProtocol.pickupNode.getId();
                strWhetherToEncodeParameter2 = whetherToEncodeParameter(orderInfoProtocol.pickupNode.getName(), true);
            } else {
                str3 = "0,0";
                id3 = "";
                strWhetherToEncodeParameter2 = id3;
            }
            if (orderInfoProtocol.curLocationNode != null) {
                str5 = orderInfoProtocol.curLocationNode.getLongitude() + SystemInfoUtil.COMMA + orderInfoProtocol.curLocationNode.getLatitude();
            }
            map.put("order_id", MD5Util.getMD5String(orderInfoProtocol.getOrderId(), orderInfoProtocol.companyServerId));
            map.put("company", orderInfoProtocol.companyServerId);
            map.put("origin_oid", orderInfoProtocol.getOrderId());
            map.put("order_attr", orderInfoProtocol.driverId);
            map.put("status", Integer.valueOf(orderInfoProtocol.orderState));
            map.put("cur_point", str5);
            map.put("start_point", str3);
            map.put("start_poiid", id3);
            map.put("end_point", str2);
            map.put("end_poiid", id2);
            map.put("start_name", strWhetherToEncodeParameter2);
            map.put("end_name", strWhetherToEncodeParameter);
            map.put("cuid", this.mCuid);
            map.put("order_type", Integer.valueOf(orderInfoProtocol.orderType));
            map.put("coord_type", str);
            map.put("trip_mode", getTripMode());
            OrderInfoProtocol orderInfoProtocol2 = this.mParentOrderInfo;
            if (orderInfoProtocol2 == null || TextUtils.isEmpty(orderInfoProtocol2.getOrderId())) {
                obj = "end_name";
            } else {
                obj = "end_name";
                if (this.mParentOrderInfo.orderType == 1) {
                    map.put("parent_order_id", getParentOrderId());
                }
            }
            if (orderInfoProtocol.orderType != 0 || (str4 = orderInfoProtocol.preOrderId) == null) {
                map.put("previous_order_id", "");
            } else {
                map.put("previous_order_id", MD5Util.getMD5String(str4, orderInfoProtocol.companyServerId));
            }
            ArrayList<String> outOfRangeOrdersFromDataBase = getOutOfRangeOrdersFromDataBase("orderInfo");
            if (outOfRangeOrdersFromDataBase != null && !outOfRangeOrdersFromDataBase.isEmpty()) {
                deleteFromDB("orderInfo", outOfRangeOrdersFromDataBase);
            }
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.mDatabase.delete("orderInfo", "orderId = ? and remark = ?", new String[]{orderInfoProtocol.getOrderId(), "register_order"});
                this.mDatabase.execSQL("insert into orderInfo (orderId,companyServerId,driverId,orderState,cur_point,start_point,start_poiid,start_name,end_point,end_poiid,end_name,cuid,remark,order_type,parent_order_id,coord_type,previous_order_id)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)", new String[]{orderInfoProtocol.getOrderId(), (String) map.get("company"), (String) map.get("order_attr"), String.valueOf(map.get("status")), (String) map.get("cur_point"), (String) map.get("start_point"), (String) map.get("start_poiid"), (String) map.get("start_name"), (String) map.get("end_point"), (String) map.get("end_poiid"), (String) map.get(obj), (String) map.get("cuid"), "register_order", String.valueOf(map.get("order_type")), (String) map.get("parent_order_id"), (String) map.get("coord_type"), (String) map.get("previous_order_id")});
                return map;
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String generatePathPlanWayPointsOrderSubSeq(List<? extends WayPointInfoProtocol> list, String str, boolean z10) throws Throwable {
        WayPointInfoProtocol next;
        RoutePlanNodeProtocol node;
        if (list == null || list.size() <= 0) {
            BDLog.m15580e(TAG, "[generateWayPointsOrderSubSeq]:orderInfoList is empty");
            return "";
        }
        if (str == null) {
            str = "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<? extends WayPointInfoProtocol> it = list.iterator();
        while (it.hasNext() && (next = it.next()) != null && (node = next.getNode()) != null) {
            if (z10) {
                sb2.append(node.getLongitude());
                sb2.append(',');
                sb2.append(node.getLatitude());
                sb2.append(';');
                sb2.append(whetherToEncodeParameter(node.getName(), true));
                sb2.append(';');
                sb2.append(node.getId());
                sb2.append(';');
                sb2.append(next.isArrive() ? "1" : "0");
                sb2.append(';');
                sb2.append(str);
            } else {
                sb2.append(node.getLongitude());
                sb2.append(',');
                sb2.append(node.getLatitude());
                sb2.append(';');
                sb2.append(whetherToEncodeParameter(node.getName(), true));
                sb2.append(';');
                sb2.append(node.getId());
                sb2.append(';');
                sb2.append(next.getType());
                sb2.append(';');
                sb2.append(str);
            }
            if (it.hasNext()) {
                sb2.append('|');
            }
        }
        return (sb2.length() <= 0 || "null".equals(sb2.toString()) || "".equals(sb2.toString()) || "|".equals(sb2.toString())) ? "" : sb2.toString();
    }

    private String generateRegisterOrderSubUrl(JSONObject jSONObject) throws Throwable {
        String string = jSONObject.toString();
        String strWhetherToEncodeParameter = whetherToEncodeParameter(this.mAuthToken, true);
        String strWhetherToEncodeParameter2 = whetherToEncodeParameter(string, true);
        if (TextUtils.isEmpty(strWhetherToEncodeParameter) || TextUtils.isEmpty(strWhetherToEncodeParameter2)) {
            return "";
        }
        String str = "orders=" + strWhetherToEncodeParameter2 + "&token=" + strWhetherToEncodeParameter;
        SyncShareImpl syncShareImpl = this.mShareManagerImpl;
        String signMD5String = syncShareImpl != null ? syncShareImpl.getSignMD5String(str) : "";
        if (TextUtils.isEmpty(signMD5String)) {
            BDLog.m15580e(TAG, "[generateRegisterOrderSubUrl]: sign is null");
            return "";
        }
        String str2 = "orders=" + whetherToEncodeParameter(strWhetherToEncodeParameter2, true) + "&token=" + whetherToEncodeParameter(strWhetherToEncodeParameter, true) + "&sign=" + whetherToEncodeParameter(signMD5String, true);
        BDLog.m15578d(TAG, str2);
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateRunAndRemainInfo(Map<String, Object> map) throws Throwable {
        List<ShareETAInfoProtocol> eTAInfos = getETAInfos();
        if (eTAInfos == null || eTAInfos.size() <= 0) {
            BDLog.m15580e(TAG, "etaInfos is null");
            return;
        }
        if (isParentOrderInfoEmpty()) {
            BDLog.m15580e(TAG, "parent order info is empty");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.mParentOrderInfo.orderType;
        if (i10 == 1) {
            sb2.append("v2|");
        } else if (i10 == 0) {
            sb2.append("v3|");
        }
        Iterator<ShareETAInfoProtocol> it = eTAInfos.iterator();
        long j10 = 0;
        long j11 = 0;
        while (it.hasNext()) {
            ShareETAInfoProtocol next = it.next();
            if (next == null || TextUtils.isEmpty(next.orderId) || TextUtils.isEmpty(next.etaType)) {
                if (next != null) {
                    BDLog.m15580e(TAG, "etainfo is error" + next.toString());
                    return;
                }
                return;
            }
            sb2.append(next.leftDist);
            sb2.append(';');
            sb2.append(next.leftTime);
            sb2.append('#');
            sb2.append(MD5Util.getMD5String(next.orderId, this.mParentOrderInfo.companyServerId));
            sb2.append('#');
            sb2.append(next.etaType);
            if (it.hasNext()) {
                sb2.append('|');
            }
            j10 += next.pastDist;
            j11 += next.pastTime;
        }
        map.put("remain", sb2.toString());
        map.put("run", j10 + ";" + j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String generateWayPointsOrderSubSeq(List<? extends WayPointInfoProtocol> list, String str, boolean z10) throws Throwable {
        WayPointInfoProtocol next;
        RoutePlanNodeProtocol node;
        if (list == null || list.size() <= 0) {
            BDLog.m15580e(TAG, "[generateWayPointsOrderSubSeq]:orderInfoList is empty");
            return "";
        }
        if (str == null) {
            str = "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<? extends WayPointInfoProtocol> it = list.iterator();
        while (it.hasNext() && (next = it.next()) != null && (node = next.getNode()) != null) {
            if (z10) {
                sb2.append(node.getLongitude());
                sb2.append(',');
                sb2.append(node.getLatitude());
                sb2.append(';');
                sb2.append(whetherToEncodeParameter(node.getName(), true));
                sb2.append(';');
                sb2.append(node.getId());
                sb2.append(';');
                sb2.append(next.isArrive() ? "1" : "0");
                sb2.append(';');
                sb2.append(str);
            } else if (next.getType().equals("wp")) {
                sb2.append(node.getLongitude());
                sb2.append(',');
                sb2.append(node.getLatitude());
                sb2.append(';');
                sb2.append(whetherToEncodeParameter(node.getName(), true));
                sb2.append(';');
                sb2.append(node.getId());
                sb2.append(";0;");
                sb2.append(str);
            }
            if (it.hasNext()) {
                sb2.append('|');
            }
        }
        return (sb2.length() <= 0 || "null".equals(sb2.toString()) || "".equals(sb2.toString()) || "|".equals(sb2.toString())) ? "" : sb2.toString();
    }

    private String getCoordTypeStr() {
        CoordType coordType;
        SyncShareImpl syncShareImpl = this.mShareManagerImpl;
        if (syncShareImpl == null || (coordType = syncShareImpl.getCoordType()) == null) {
            return "";
        }
        int i10 = C360111.$SwitchMap$com$baidu$mapapi$CoordType[coordType.ordinal()];
        return (i10 == 1 || i10 != 2) ? "gcj02" : "bd09ll";
    }

    private synchronized ArrayList<String> getOutOfRangeOrdersFromDataBase(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return arrayList;
        }
        Cursor cursorQuery = null;
        try {
            try {
                Cursor cursorRawQuery = this.mDatabase.rawQuery("select count(*) from " + str, null);
                if (cursorRawQuery == null) {
                    BDLog.dforce(TAG, "getOutOfRangeOrdersFromDataBase cursor == null");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return arrayList;
                }
                if (this.mDatabase.isOpen() && cursorRawQuery.moveToFirst()) {
                    long j10 = this.mDatabase.isOpen() ? cursorRawQuery.getLong(0) : 0L;
                    if (j10 < MAX_ORDER) {
                        cursorRawQuery.close();
                        cursorRawQuery.close();
                        return arrayList;
                    }
                    long j11 = j10 - 49;
                    cursorQuery = this.mDatabase.query(str, null, null, null, null, null, null);
                    if (cursorQuery == null) {
                        BDLog.dforce(TAG, "getOutOfRangeOrdersFromDataBase query tableName cursor == null");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return arrayList;
                    }
                    if (this.mDatabase.isOpen() && cursorQuery.moveToFirst()) {
                        do {
                            arrayList.add(cursorQuery.getString(0));
                            j11--;
                            if (!this.mDatabase.isOpen() || !cursorQuery.moveToNext()) {
                                break;
                            }
                        } while (j11 > 0);
                    }
                    cursorQuery.close();
                    return arrayList;
                }
                cursorRawQuery.close();
                BDLog.dforce(TAG, "Database is close");
                cursorRawQuery.close();
                return arrayList;
            } catch (Exception e10) {
                BDLog.dforce(TAG, "getOutOfRangeOrdersFromDataBase exception: " + e10.toString());
                if (0 != 0) {
                    break;
                }
                return arrayList;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getParentOrderId() {
        OrderInfoProtocol orderInfoProtocol = this.mParentOrderInfo;
        if (orderInfoProtocol == null || TextUtils.isEmpty(orderInfoProtocol.getOrderId())) {
            return "";
        }
        OrderInfoProtocol orderInfoProtocol2 = this.mParentOrderInfo;
        return orderInfoProtocol2.orderType == 0 ? MD5Util.getMD5String(orderInfoProtocol2.getOrderId(), this.mParentOrderInfo.companyServerId) : orderInfoProtocol2.getOrderId();
    }

    private String getRequestData(Map<String, Object> map, int i10) throws Throwable {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() == null || i10 != 0) {
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append("=");
                    stringBuffer.append(entry.getValue());
                    stringBuffer.append("&");
                } else {
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append("=");
                    stringBuffer.append(whetherToEncodeParameter(String.valueOf(entry.getValue()), true));
                    stringBuffer.append("&");
                }
            }
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        } catch (Exception e10) {
            BDLog.dforce(TAG, "getRequestData exception happened.", e10);
        }
        return stringBuffer.toString();
    }

    private String[] getSelectArgs(String str, Set<String> set) {
        int size = set.size() + 1;
        String[] strArr = new String[size];
        strArr[0] = str;
        Iterator<String> it = set.iterator();
        for (int i10 = 1; it.hasNext() && i10 < size; i10++) {
            strArr[i10] = it.next();
        }
        return strArr;
    }

    private Map<String, Object> getURLEncodeRequestData(Map<String, Object> map) throws Throwable {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    map2.put(entry.getKey(), whetherToEncodeParameter(String.valueOf(entry.getValue()), true));
                }
            }
            return map2;
        } catch (Exception e10) {
            BDLog.dforce(TAG, "getURLEncodeRequestData exception happened.", e10);
            return map2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleEndPositionInfo(String str) {
        OrderInfoProtocol orderInfoProtocol = this.mParentOrderInfo;
        if (orderInfoProtocol != null && orderInfoProtocol.orderType == 0 && !TextUtils.isEmpty(orderInfoProtocol.getOrderId())) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("data")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                        parseResponseExtDestination(jSONObjectOptJSONObject);
                        parseResponseExtOrigin(jSONObjectOptJSONObject);
                        parseResponseExtWayPoints(jSONObjectOptJSONObject);
                        parseResponseExtNextDestination(jSONObjectOptJSONObject);
                        parseResponseExtNextOrigin(jSONObjectOptJSONObject);
                        parseResponseExtNextWayPoints(jSONObjectOptJSONObject);
                        parseResponseExtNextPassRoute(jSONObjectOptJSONObject);
                    }
                }
            } catch (JSONException e10) {
                BDLog.dforce(TAG, "Parse endPosition info happened exception", e10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0061 A[SYNTHETIC] */
    private void handleNotAllRegisterSuccessResult(JSONObject jSONObject, List<OrderInfoProtocol> list) throws Throwable {
        JSONArray jSONArrayOptJSONArray;
        OrderInfoProtocol orderInfoProtocolFindRegisterOrderInfo;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("order_detail")) == null) {
            return;
        }
        JSONObject jSONObject2 = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i10);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (jSONObject2 != null) {
                int iOptInt = jSONObject2.optInt("status");
                String strOptString = jSONObject2.optString("order");
                if (iOptInt == 0) {
                    this.mIsOrderRegisted = true;
                    orderInfoProtocolFindRegisterOrderInfo = findRegisterOrderInfo(list, strOptString);
                    if (orderInfoProtocolFindRegisterOrderInfo != null) {
                        removeUnregisterOrder(orderInfoProtocolFindRegisterOrderInfo.getOrderId());
                        if (!z10) {
                            setCommonInfo(jSONObject, orderInfoProtocolFindRegisterOrderInfo);
                            z10 = true;
                        }
                    }
                } else if (iOptInt == 1000) {
                    OrderInfoProtocol orderInfoProtocolFindRegisterOrderInfo2 = findRegisterOrderInfo(list, strOptString);
                    if (orderInfoProtocolFindRegisterOrderInfo2 != null) {
                        removeUnregisterOrder(orderInfoProtocolFindRegisterOrderInfo2.getOrderId());
                    }
                } else if (iOptInt == 1100) {
                    this.mIsOrderRegisted = true;
                    orderInfoProtocolFindRegisterOrderInfo = findRegisterOrderInfo(list, strOptString);
                    if (orderInfoProtocolFindRegisterOrderInfo != null) {
                        removeUnregisterOrder(orderInfoProtocolFindRegisterOrderInfo.getOrderId());
                        if (!z10) {
                            setCommonInfo(jSONObject, orderInfoProtocolFindRegisterOrderInfo);
                            z10 = true;
                        }
                    }
                }
            }
        }
        int i11 = this.mCountRegisterPartFailed;
        if (i11 < 1) {
            this.mCountRegisterPartFailed = i11 + 1;
            loadOrderInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleRegisterOrderResult(String str, List<OrderInfoProtocol> list) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            BDLog.m15580e(TAG, "[handleRegOrderResult]:result is empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status");
            if (HttpClient.HttpStateError.NO_ERROR.getValue() != iOptInt && HttpClient.HttpStateError.ORDER_EXIST.getValue() != iOptInt) {
                handleNotAllRegisterSuccessResult(jSONObject, list);
            } else {
                handleRegisterSuccessResult(jSONObject, list);
                this.mIsOrderRegisted = true;
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    private void handleRegisterSuccessResult(JSONObject jSONObject, List<OrderInfoProtocol> list) throws Throwable {
        if (list == null || list.size() <= 0) {
            BDLog.m15580e(TAG, "[handleSuccessResult]:orderIdList is empty");
            return;
        }
        setCommonInfo(jSONObject, list.get(0));
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            BDLog.m15580e(TAG, "datebase is not open");
            return;
        }
        for (OrderInfoProtocol orderInfoProtocol : list) {
            if (orderInfoProtocol != null) {
                removeUnregisterOrder(orderInfoProtocol.getOrderId());
            }
        }
    }

    private void initManager(String str, String str2, int i10, SyncShareImpl syncShareImpl, NavigationType navigationType) throws Throwable {
        if (syncShareImpl == null) {
            BDLog.m15580e(TAG, "ShareManagerInterface cannot be empty");
            return;
        }
        this.mAuthToken = str;
        this.mCuid = str2;
        this.mShareManagerImpl = syncShareImpl;
        this.mNavigationType = navigationType;
        this.mOrderType = i10;
        this.mCache = new BDCache(this.mParentOrderInfo);
        registerShareLocationHandler(this.mShareLocationHandler);
        Context appContext = this.mShareManagerImpl.getAppContext();
        ContextHelper.setContext(appContext);
        try {
            this.mDatabase = new DatabaseHelper(appContext, "drivier.db", null, 6).getWritableDatabase();
        } catch (Exception e10) {
            BDLog.dforce(TAG, "Get mDatabase failed, caught SQLiteException", e10);
        }
        LogFile.init(appContext);
        String strValueOf = String.valueOf(hashCode());
        this.mHashCode = strValueOf;
        int length = strValueOf.length();
        if (length > 4) {
            this.mHashCode = this.mHashCode.substring(length - 4);
        }
        removeLastParentOrderReleatedInfoFromDB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean insertParentOrderInfoToDataBase(OrderInfoProtocol orderInfoProtocol) throws Throwable {
        if (orderInfoProtocol == null || TextUtils.isEmpty(orderInfoProtocol.companyServerId) || TextUtils.isEmpty(orderInfoProtocol.driverId) || TextUtils.isEmpty(orderInfoProtocol.getOrderId()) || DEFAULT_PARENT_ORDER_ID.equals(orderInfoProtocol.getOrderId())) {
            BDLog.m15580e(TAG, "[insertParentOrderInfoToDataBase]:parent order info is empty");
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                this.mDatabase.delete("parentOrderInfo", "", null);
                this.mDatabase.execSQL("insert into parentOrderInfo (orderId,companyServerId,driverId,orderState,order_type) values(?,?,?,?,?)", new String[]{orderInfoProtocol.getOrderId(), orderInfoProtocol.companyServerId, orderInfoProtocol.driverId, String.valueOf(orderInfoProtocol.orderState), String.valueOf(orderInfoProtocol.orderType)});
                return true;
            } catch (Exception unused) {
                BDLog.m15580e(TAG, "[loadParentOrderInfo]:Database exception happened");
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    public boolean isParentOrderInfoEmpty() {
        OrderInfoProtocol orderInfoProtocolLoadParentOrderInfo;
        if (this.mParentOrderInfo == null) {
            this.mParentOrderInfo = new OrderInfoProtocol();
        }
        if (TextUtils.isEmpty(this.mParentOrderInfo.companyServerId) || TextUtils.isEmpty(this.mParentOrderInfo.driverId) || TextUtils.isEmpty(this.mParentOrderInfo.getOrderId())) {
            orderInfoProtocolLoadParentOrderInfo = loadParentOrderInfo();
            if (orderInfoProtocolLoadParentOrderInfo == null) {
                return true;
            }
            this.mParentOrderInfo = orderInfoProtocolLoadParentOrderInfo;
        } else {
            OrderInfoProtocol orderInfoProtocol = this.mParentOrderInfo;
            if (orderInfoProtocol.orderState == 0 || DEFAULT_PARENT_ORDER_ID.equals(orderInfoProtocol.getOrderId())) {
                orderInfoProtocolLoadParentOrderInfo = loadParentOrderInfo();
                if (orderInfoProtocolLoadParentOrderInfo == null) {
                    return true;
                }
                this.mParentOrderInfo = orderInfoProtocolLoadParentOrderInfo;
            }
        }
        OrderInfoProtocol orderInfoProtocol2 = this.mParentOrderInfo;
        if (orderInfoProtocol2 != null && !TextUtils.isEmpty(orderInfoProtocol2.companyServerId) && !TextUtils.isEmpty(this.mParentOrderInfo.driverId) && !TextUtils.isEmpty(this.mParentOrderInfo.getOrderId())) {
            OrderInfoProtocol orderInfoProtocol3 = this.mParentOrderInfo;
            if (orderInfoProtocol3.orderState != 0 && !DEFAULT_PARENT_ORDER_ID.equals(orderInfoProtocol3.getOrderId())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean loadOrderInfo() {
        String str;
        String[] selectArgs;
        synchronized (this.mUnRegisterOrderSet) {
            str = "remark = ? AND orderId IN (" + makeSqlPlacekHolder(this.mUnRegisterOrderSet.size()) + ")";
            selectArgs = getSelectArgs("register_order", this.mUnRegisterOrderSet);
        }
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            List<OrderInfoProtocol> arrayList = new ArrayList<>();
            JSONArray jSONArray = new JSONArray();
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorQuery = this.mDatabase.query("orderInfo", null, str, selectArgs, null, null, null);
                    if (cursorQuery == null) {
                        BDLog.m15580e(TAG, "[loadOrderInfo]: cursor is null");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                    if (this.mDatabase.isOpen() && cursorQuery.moveToFirst()) {
                        do {
                            OrderInfoProtocol orderInfoProtocol = new OrderInfoProtocol();
                            HashMap map = new HashMap();
                            orderInfoProtocol.setOrderId(cursorQuery.getString(0));
                            map.put("order_id", MD5Util.getMD5String(orderInfoProtocol.getOrderId(), cursorQuery.getString(1)));
                            String string = cursorQuery.getString(1);
                            orderInfoProtocol.companyServerId = string;
                            map.put("company", string);
                            String string2 = cursorQuery.getString(2);
                            orderInfoProtocol.driverId = string2;
                            map.put("order_attr", string2);
                            int i10 = cursorQuery.getInt(3);
                            orderInfoProtocol.orderState = i10;
                            map.put("status", Integer.valueOf(i10));
                            map.put("cur_point", cursorQuery.getString(4));
                            map.put("start_point", cursorQuery.getString(5));
                            map.put("start_poiid", cursorQuery.getString(6));
                            map.put("start_name", cursorQuery.getString(7));
                            map.put("end_point", cursorQuery.getString(8));
                            map.put("end_poiid", cursorQuery.getString(9));
                            map.put("end_name", cursorQuery.getString(10));
                            String string3 = cursorQuery.getString(11);
                            if (!TextUtils.isEmpty(this.mCuid)) {
                                string3 = this.mCuid;
                            }
                            map.put("cuid", string3);
                            int i11 = cursorQuery.getInt(13);
                            orderInfoProtocol.orderType = i11;
                            map.put("order_type", Integer.valueOf(i11));
                            String string4 = cursorQuery.getString(14);
                            if (TextUtils.isEmpty(string4)) {
                                string4 = getParentOrderId();
                            }
                            if (orderInfoProtocol.orderType == 1 && !TextUtils.isEmpty(string4)) {
                                map.put("parent_order_id", string4);
                            }
                            map.put("coord_type", cursorQuery.getString(15));
                            map.put("trip_mode", getTripMode());
                            try {
                                jSONArray.put(new JSONObject(map));
                            } catch (Exception e10) {
                                BDLog.dforce(TAG, "loadOrderInfo exception happened.", e10);
                            }
                            arrayList.add(orderInfoProtocol);
                        } while (cursorQuery.moveToNext());
                        cursorQuery.close();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("order_detail", jSONArray);
                        } catch (JSONException e11) {
                            BDLog.dforce(TAG, "param build error", e11);
                        }
                        if (!jSONObject.has("order_detail")) {
                            return false;
                        }
                        return sendRegisterOrder(generateRegisterOrderSubUrl(jSONObject), arrayList);
                    }
                    cursorQuery.close();
                    BDLog.m15580e(TAG, "[loadOrderInfo]:Database is close or cursor is empty when load order info");
                    cursorQuery.close();
                    return false;
                } catch (Throwable th2) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th2;
                }
            } catch (Exception unused) {
                BDLog.m15580e(TAG, "[loadOrderInfo]:Database exception happened");
                if (0 != 0) {
                    cursor.close();
                }
                return false;
            }
        }
        BDLog.dforce(TAG, "[loadOrderInfo]:Load order info error because database error");
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0035: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x0035 */
    private synchronized OrderInfoProtocol loadParentOrderInfo() {
        Cursor cursor;
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        Cursor cursor2 = null;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                OrderInfoProtocol orderInfoProtocol = new OrderInfoProtocol();
                try {
                    cursorQuery = this.mDatabase.query("parentOrderInfo", null, null, null, null, null, null);
                    try {
                        if (cursorQuery == null) {
                            BDLog.m15580e(TAG, "[loadParentOrderInfo]: cursor is null");
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                        if (this.mDatabase.isOpen() && cursorQuery.moveToFirst()) {
                            orderInfoProtocol.setOrderId(cursorQuery.getString(0));
                            orderInfoProtocol.companyServerId = cursorQuery.getString(1);
                            orderInfoProtocol.driverId = cursorQuery.getString(2);
                            orderInfoProtocol.orderState = cursorQuery.getInt(3);
                            orderInfoProtocol.orderType = cursorQuery.getInt(4);
                            cursorQuery.close();
                            return orderInfoProtocol;
                        }
                        cursorQuery.close();
                        BDLog.m15580e(TAG, "[loadParentOrderInfo]:Database is close or cursor is empty when load order info");
                        cursorQuery.close();
                        return null;
                    } catch (Exception unused) {
                        BDLog.m15580e(TAG, "[loadParentOrderInfo]:Database exception happened");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (Exception unused2) {
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursor;
            }
        }
        BDLog.dforce(TAG, "[loadParentOrderInfo]:Load order info error because database error");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean loadRouteInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            BDLog.m15580e(TAG, "[loadRouteInfo]: orderId is empty");
            return false;
        }
        String[] strArr = {str};
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            HashMap map = new HashMap();
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorQuery = this.mDatabase.query("routeInfo", null, "orderId = ?", strArr, null, null, null);
                    if (cursorQuery == null) {
                        BDLog.m15580e(TAG, "[loadRouteInfo]: cursor is null 0");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                    if (!this.mDatabase.isOpen()) {
                        cursorQuery.close();
                        BDLog.m15580e(TAG, "[loadRouteInfo]: database is close");
                        cursorQuery.close();
                        return false;
                    }
                    String str2 = "-+~$#empty_parent_id#$~+-_" + this.mHashCode;
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        cursorQuery = this.mDatabase.query("routeInfo", null, "orderId = ?", new String[]{str2}, null, null, null);
                        if (cursorQuery == null) {
                            BDLog.m15580e(TAG, "[loadRouteInfo]: cursor is null");
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return false;
                        }
                        if (!this.mDatabase.isOpen() || !cursorQuery.moveToFirst()) {
                            cursorQuery.close();
                            BDLog.m15580e(TAG, "[loadRouteInfo]: Datsbase is close or cursor is empty");
                            cursorQuery.close();
                            return false;
                        }
                    }
                    String string = cursorQuery.getString(0);
                    if (str2.equals(string)) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("orderId", str);
                        this.mDatabase.update("routeInfo", contentValues, "orderId = ?", new String[]{str2});
                    } else {
                        str = string;
                    }
                    map.put("order_id", str);
                    map.put("company", cursorQuery.getString(1));
                    map.put("order_attr", cursorQuery.getString(2));
                    map.put("status", Integer.valueOf(cursorQuery.getInt(3)));
                    map.put("session_id", cursorQuery.getString(4));
                    map.put("route_id", cursorQuery.getString(5));
                    map.put("modify_time", Integer.valueOf(cursorQuery.getInt(6)));
                    String string2 = cursorQuery.getString(7);
                    map.put("order_type", string2);
                    String string3 = cursorQuery.getString(8);
                    if ("1".equals(string2)) {
                        map.put("sub_orders_seq", string3);
                    }
                    String string4 = cursorQuery.getString(10);
                    String string5 = cursorQuery.getString(11);
                    String string6 = cursorQuery.getString(12);
                    String string7 = cursorQuery.getString(13);
                    String string8 = cursorQuery.getString(14);
                    if ("0".equals(string2)) {
                        map.put("end_name", string4);
                        map.put("end_point", string5);
                        map.put("end_poiid", string6);
                        map.put("waypoints", string7);
                        map.put("pathplan_points", string8);
                    }
                    map.put("trip_mode", getTripMode());
                    map.put("token", whetherToEncodeParameter(this.mAuthToken, true));
                    String requestData = getRequestData(map, 1);
                    SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                    if (syncShareImpl != null) {
                        map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
                    }
                    BDLog.m15580e("ShareLocationManagerparamSign", requestData);
                    String requestData2 = getRequestData(map, 0);
                    BDLog.m15578d(TAG, "*******load route data:" + requestData2);
                    cursorQuery.close();
                    return sendRouteInfo(str, requestData2, map);
                } catch (Throwable th2) {
                    if (0 == 0) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            } catch (Exception e10) {
                BDLog.dforce(TAG, "loadRouteInfo exception happened.", e10);
                if (0 != 0) {
                    cursor.close();
                }
                return false;
            }
        }
        BDLog.dforce(TAG, "Load route info error beacause database can't error");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean loadUpdateOrderInfo() {
        try {
            if (isParentOrderInfoEmpty()) {
                BDLog.m15580e(TAG, "[loadUpdateOrderInfo]:parent order id is empty ");
                return false;
            }
            String[] strArr = {"update_order", getParentOrderId()};
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                BDLog.dforce(TAG, "Database error, can't read");
                return false;
            }
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = this.mDatabase.query("orderInfo", null, "remark = ? AND parent_order_id = ?", strArr, null, null, null);
                    if (cursorQuery == null) {
                        BDLog.m15580e(TAG, "[loadUpdateOrderInfo]: cursor is null");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                    if (this.mDatabase.isOpen() && cursorQuery.moveToFirst()) {
                        do {
                            HashMap map = new HashMap();
                            String string = cursorQuery.getString(0);
                            map.put("order_id", MD5Util.getMD5String(string, cursorQuery.getString(1)));
                            map.put("company", cursorQuery.getString(1));
                            map.put("order_attr", cursorQuery.getString(2));
                            map.put("status", Integer.valueOf(cursorQuery.getInt(3)));
                            map.put("order_type", Integer.valueOf(cursorQuery.getInt(13)));
                            map.put("modify_time", Long.valueOf(System.currentTimeMillis() / 1000));
                            map.put("trip_mode", getTripMode());
                            try {
                                map.put("token", whetherToEncodeParameter(this.mAuthToken, true));
                                String requestData = getRequestData(map, 1);
                                SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                                if (syncShareImpl != null) {
                                    map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
                                }
                                BDLog.m15580e("ShareLocationManagerparamSign", requestData);
                                String requestData2 = getRequestData(map, 0);
                                BDLog.m15578d(TAG, "loadUpdateOrderInfo Data: " + requestData2);
                                sendUpdateOrder(string, requestData2);
                            } catch (Exception e10) {
                                BDLog.dforce(TAG, "loadUpdateOrderInfo exception happened", e10);
                            }
                        } while (cursorQuery.moveToNext());
                        cursorQuery.close();
                        return true;
                    }
                    cursorQuery.close();
                    cursorQuery.close();
                    return false;
                } catch (Exception e11) {
                    BDLog.dforce(TAG, "loadUpdateOrderInfo exception: " + e11.toString());
                    if (0 != 0) {
                    }
                    return true;
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    cursorQuery.close();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    private String makeSqlPlacekHolder(int i10) {
        if (i10 <= 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer("?");
        for (int i11 = 1; i11 < i10; i11++) {
            stringBuffer.append(",?");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBNListener(HttpClient.HttpStateError httpStateError, String str, IRequestListenerProtocol iRequestListenerProtocol) {
        String str2;
        if (httpStateError != HttpClient.HttpStateError.NETWORK_ERROR && httpStateError != HttpClient.HttpStateError.INNER_ERROR && httpStateError != HttpClient.HttpStateError.URL_ERROR) {
            iRequestListenerProtocol.onRequestResult(200, "请求成功", str);
            return;
        }
        if (httpStateError.getValue() >= 500) {
            str2 = HttpClient.HTTP_SERVER_ERROE;
        } else if (httpStateError.getValue() >= 400) {
            str2 = HttpClient.HTTP_CLIENT_ERROR;
        } else {
            str2 = httpStateError.getValue() == -2 ? HttpClient.HTTP_NETWORK_ERROR : HttpClient.HTTP_UNKONW_ERROR;
        }
        iRequestListenerProtocol.onRequestResult(httpStateError.getValue(), str2, str);
    }

    private void parseResponseExtDestination(JSONObject jSONObject) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        String[] strArrSplit;
        if (jSONObject.length() == 0 || !jSONObject.has("ext_destination") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_destination")) == null || jSONObjectOptJSONObject.length() == 0) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("name");
        String strOptString2 = jSONObjectOptJSONObject.optString("point");
        if (TextUtils.isEmpty(strOptString2) || (strArrSplit = strOptString2.split(SystemInfoUtil.COMMA)) == null || strArrSplit.length != 2) {
            return;
        }
        double dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
        double dDoubleValue2 = Double.valueOf(strArrSplit[1]).doubleValue();
        String strOptString3 = jSONObjectOptJSONObject.optString("poiid");
        String strOptString4 = jSONObjectOptJSONObject.optString("order_id");
        String strOptString5 = jSONObjectOptJSONObject.optString("coord_type");
        String strOptString6 = jSONObjectOptJSONObject.optString("modify_time_ms");
        long jLongValue = !TextUtils.isEmpty(strOptString6) ? Long.valueOf(strOptString6).longValue() : 0L;
        RoutePlanNodeProtocol routePlanNodeProtocolBuild = new RoutePlanNodeProtocol.Builder().m15589id(strOptString3).latitude(dDoubleValue2).longitude(dDoubleValue).name(strOptString).build();
        SyncShareImpl syncShareImpl = this.mShareManagerImpl;
        if (syncShareImpl == null) {
            BDLog.m15578d(TAG, "parseResponseExtDestinationmShareManagerImpl is empty");
        } else {
            syncShareImpl.updateOrderEndPosition(strOptString4, routePlanNodeProtocolBuild, jLongValue, strOptString5);
        }
    }

    private void parseResponseExtNextDestination(JSONObject jSONObject) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        String[] strArrSplit;
        try {
            if (jSONObject.length() != 0 && jSONObject.has("ext_next_order_destinnation") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_next_order_destinnation")) != null && jSONObjectOptJSONObject.length() != 0) {
                String strOptString = jSONObjectOptJSONObject.optString("name");
                String strOptString2 = jSONObjectOptJSONObject.optString("point");
                if (!TextUtils.isEmpty(strOptString2) && (strArrSplit = strOptString2.split(SystemInfoUtil.COMMA)) != null && strArrSplit.length == 2) {
                    double dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
                    double dDoubleValue2 = Double.valueOf(strArrSplit[1]).doubleValue();
                    String strOptString3 = jSONObjectOptJSONObject.optString("poiid");
                    String strOptString4 = jSONObjectOptJSONObject.optString("order_id");
                    String strOptString5 = jSONObjectOptJSONObject.optString("coord_type");
                    String strOptString6 = jSONObjectOptJSONObject.optString("modify_time_ms");
                    long jLongValue = !TextUtils.isEmpty(strOptString6) ? Long.valueOf(strOptString6).longValue() : 0L;
                    RoutePlanNodeProtocol routePlanNodeProtocolBuild = new RoutePlanNodeProtocol.Builder().m15589id(strOptString3).latitude(dDoubleValue2).longitude(dDoubleValue).name(strOptString).build();
                    SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                    if (syncShareImpl == null) {
                        BDLog.m15578d(TAG, "parseResponseExtNextDestinationmShareManagerImpl is empty");
                    } else {
                        syncShareImpl.updateOrderEndPosition(strOptString4, routePlanNodeProtocolBuild, jLongValue, strOptString5);
                    }
                }
            }
        } catch (Exception e10) {
            BDLog.m15578d(TAG, "parseResponseExtNextDestination" + e10.getMessage());
        }
    }

    private void parseResponseExtNextOrigin(JSONObject jSONObject) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        String[] strArrSplit;
        try {
            if (jSONObject.length() != 0 && jSONObject.has("ext_next_order_origin") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_next_order_origin")) != null && jSONObjectOptJSONObject.length() != 0) {
                String strOptString = jSONObjectOptJSONObject.optString("name");
                String strOptString2 = jSONObjectOptJSONObject.optString("point");
                if (!TextUtils.isEmpty(strOptString2) && (strArrSplit = strOptString2.split(SystemInfoUtil.COMMA)) != null && strArrSplit.length == 2) {
                    double dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
                    double dDoubleValue2 = Double.valueOf(strArrSplit[1]).doubleValue();
                    String strOptString3 = jSONObjectOptJSONObject.optString("poiid");
                    String strOptString4 = jSONObjectOptJSONObject.optString("order_id");
                    String strOptString5 = jSONObjectOptJSONObject.optString("coord_type");
                    String strOptString6 = jSONObjectOptJSONObject.optString("modify_time_ms");
                    long jLongValue = !TextUtils.isEmpty(strOptString6) ? Long.valueOf(strOptString6).longValue() : 0L;
                    RoutePlanNodeProtocol routePlanNodeProtocolBuild = new RoutePlanNodeProtocol.Builder().m15589id(strOptString3).latitude(dDoubleValue2).longitude(dDoubleValue).name(strOptString).build();
                    SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                    if (syncShareImpl == null) {
                        BDLog.m15578d(TAG, "parseResponseExtNextOriginmShareManagerImpl is empty");
                    } else {
                        syncShareImpl.updateOrderStartPosition(strOptString4, routePlanNodeProtocolBuild, jLongValue, strOptString5);
                    }
                }
            }
        } catch (Exception e10) {
            BDLog.m15578d(TAG, "parseResponseExtNextOrigin" + e10.getMessage());
        }
    }

    private void parseResponseExtNextPassRoute(JSONObject jSONObject) throws Throwable {
        if (jSONObject.length() == 0 || !jSONObject.has("ext_pass_setroute")) {
            return;
        }
        BDLog.m15578d(TAG, "parseResponseExtNextPassRoute" + jSONObject.toString());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_pass_setroute");
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
            return;
        }
        SyncShareImpl syncShareImpl = this.mShareManagerImpl;
        if (syncShareImpl == null) {
            BDLog.m15578d(TAG, "parseResponseExtNextPassRoutemShareManagerImpl is empty");
        } else {
            syncShareImpl.updateOrderPassRoute(jSONObjectOptJSONObject.toString());
        }
    }

    private void parseResponseExtNextWayPoints(JSONObject jSONObject) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        String[] strArrSplit;
        try {
            if (jSONObject.length() != 0 && jSONObject.has("ext_next_order_way_points") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_next_order_way_points")) != null && jSONObjectOptJSONObject.length() != 0 && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pts")) != null && jSONArrayOptJSONArray.length() != 0) {
                String strOptString = jSONObjectOptJSONObject.optString("modify_time_ms");
                long jLongValue = !TextUtils.isEmpty(strOptString) ? Long.valueOf(strOptString).longValue() : 0L;
                ArrayList arrayList = new ArrayList();
                String str = "";
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    if (jSONObject2 != null && jSONObject2.length() != 0) {
                        String strOptString2 = jSONObject2.optString("pt_type");
                        String strOptString3 = jSONObject2.optString("order_id");
                        if ("way".equals(strOptString2)) {
                            String strOptString4 = jSONObject2.optString("name");
                            String strOptString5 = jSONObject2.optString("point");
                            if (!TextUtils.isEmpty(strOptString5) && (strArrSplit = strOptString5.split(SystemInfoUtil.COMMA)) != null && strArrSplit.length == 2) {
                                double dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
                                double dDoubleValue2 = Double.valueOf(strArrSplit[1]).doubleValue();
                                String strOptString6 = jSONObject2.optString("poiid");
                                CoordType coordType = CoordType.GCJ02;
                                arrayList.add(new WayPointInfoProtocol(strOptString3, "wp", new RoutePlanNodeProtocol.Builder().m15589id(strOptString6).latitude(dDoubleValue2).longitude(dDoubleValue).name(strOptString4).build(), "bd09ll".equals(jSONObject2.optString("coord_type")) ? CoordType.BD09LL : CoordType.GCJ02));
                            }
                        }
                        str = strOptString3;
                    }
                }
                try {
                    SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                    if (syncShareImpl == null) {
                        BDLog.m15578d(TAG, "parseResponseExtNextWayPointsmShareManagerImpl is empty");
                    } else {
                        syncShareImpl.updateWayPoints(arrayList, jLongValue, str);
                    }
                } catch (JSONException e10) {
                    e = e10;
                    e.printStackTrace();
                    BDLog.m15578d(TAG, "parseResponseExtNextWayPoints" + e.getMessage());
                }
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    private void parseResponseExtOrigin(JSONObject jSONObject) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        String[] strArrSplit;
        try {
            if (jSONObject.length() != 0 && jSONObject.has("ext_origin") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_origin")) != null && jSONObjectOptJSONObject.length() != 0) {
                String strOptString = jSONObjectOptJSONObject.optString("name");
                String strOptString2 = jSONObjectOptJSONObject.optString("point");
                if (!TextUtils.isEmpty(strOptString2) && (strArrSplit = strOptString2.split(SystemInfoUtil.COMMA)) != null && strArrSplit.length == 2) {
                    double dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
                    double dDoubleValue2 = Double.valueOf(strArrSplit[1]).doubleValue();
                    String strOptString3 = jSONObjectOptJSONObject.optString("poiid");
                    String strOptString4 = jSONObjectOptJSONObject.optString("order_id");
                    String strOptString5 = jSONObjectOptJSONObject.optString("coord_type");
                    String strOptString6 = jSONObjectOptJSONObject.optString("modify_time_ms");
                    long jLongValue = !TextUtils.isEmpty(strOptString6) ? Long.valueOf(strOptString6).longValue() : 0L;
                    RoutePlanNodeProtocol routePlanNodeProtocolBuild = new RoutePlanNodeProtocol.Builder().m15589id(strOptString3).latitude(dDoubleValue2).longitude(dDoubleValue).name(strOptString).build();
                    SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                    if (syncShareImpl == null) {
                        BDLog.m15578d(TAG, "parseResponseExtOriginmShareManagerImpl is empty");
                    } else {
                        syncShareImpl.updateOrderStartPosition(strOptString4, routePlanNodeProtocolBuild, jLongValue, strOptString5);
                    }
                }
            }
        } catch (Exception e10) {
            BDLog.m15578d(TAG, "parseResponseExtOrigin" + e10.getMessage());
        }
    }

    private void parseResponseExtWayPoints(JSONObject jSONObject) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        String[] strArrSplit;
        try {
            if (jSONObject.length() != 0 && jSONObject.has("ext_way_points") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_way_points")) != null && jSONObjectOptJSONObject.length() != 0 && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pts")) != null && jSONArrayOptJSONArray.length() != 0) {
                String strOptString = jSONObjectOptJSONObject.optString("modify_time_ms");
                long jLongValue = !TextUtils.isEmpty(strOptString) ? Long.valueOf(strOptString).longValue() : 0L;
                ArrayList arrayList = new ArrayList();
                String str = "";
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    if (jSONObject2 != null && jSONObject2.length() != 0) {
                        String strOptString2 = jSONObject2.optString("pt_type");
                        String strOptString3 = jSONObject2.optString("order_id");
                        if ("way".equals(strOptString2)) {
                            String strOptString4 = jSONObject2.optString("name");
                            String strOptString5 = jSONObject2.optString("point");
                            if (!TextUtils.isEmpty(strOptString5) && (strArrSplit = strOptString5.split(SystemInfoUtil.COMMA)) != null && strArrSplit.length == 2) {
                                double dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
                                double dDoubleValue2 = Double.valueOf(strArrSplit[1]).doubleValue();
                                String strOptString6 = jSONObject2.optString("poiid");
                                CoordType coordType = CoordType.GCJ02;
                                arrayList.add(new WayPointInfoProtocol(strOptString3, "wp", new RoutePlanNodeProtocol.Builder().m15589id(strOptString6).latitude(dDoubleValue2).longitude(dDoubleValue).name(strOptString4).build(), "bd09ll".equals(jSONObject2.optString("coord_type")) ? CoordType.BD09LL : CoordType.GCJ02));
                            }
                        }
                        str = strOptString3;
                    }
                }
                try {
                    SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                    if (syncShareImpl == null) {
                        BDLog.m15578d(TAG, "parseResponseExtWayPointsmShareManagerImpl is empty");
                    } else {
                        syncShareImpl.updateWayPoints(arrayList, jLongValue, str);
                    }
                } catch (JSONException e10) {
                    e = e10;
                    e.printStackTrace();
                    BDLog.m15578d(TAG, "parseResponseExtWayPoints" + e.getMessage());
                }
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
    public void parseResponsePassengerPoint(String str) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        long jLongValue;
        double d10;
        boolean z10;
        RoutePlanNodeProtocol routePlanNodeProtocolBuild;
        SyncShareImpl syncShareImpl;
        String[] strArrSplit;
        OrderInfoProtocol orderInfoProtocol = this.mParentOrderInfo;
        if (orderInfoProtocol == null || orderInfoProtocol.orderType != 0 || TextUtils.isEmpty(orderInfoProtocol.getOrderId()) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("data") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null || jSONObjectOptJSONObject.length() == 0 || !jSONObjectOptJSONObject.has("pass_position") || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("pass_position")) == null || jSONObjectOptJSONObject2.length() == 0) {
                return;
            }
            String strOptString = jSONObjectOptJSONObject2.optString("coord_type");
            String strOptString2 = jSONObjectOptJSONObject2.optString("point");
            double dDoubleValue = 0.0d;
            if (!TextUtils.isEmpty(strOptString2) && (strArrSplit = strOptString2.split("\\|")) != null && strArrSplit.length >= 2) {
                jLongValue = Long.valueOf(strArrSplit[0]).longValue();
                String[] strArrSplit2 = String.valueOf(strArrSplit[1]).split(SystemInfoUtil.COMMA);
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    double dDoubleValue2 = Double.valueOf(strArrSplit2[0]).doubleValue();
                    dDoubleValue = Double.valueOf(strArrSplit2[1]).doubleValue();
                    d10 = dDoubleValue2;
                }
                z10 = jSONObjectOptJSONObject2.optInt(C11807bt.f67018aB) == 1;
                routePlanNodeProtocolBuild = new RoutePlanNodeProtocol.Builder().latitude(dDoubleValue).longitude(d10).build();
                syncShareImpl = this.mShareManagerImpl;
                if (syncShareImpl == null) {
                    BDLog.m15578d(TAG, "parseResponsePassengerPointmShareManagerImpl is empty");
                } else {
                    syncShareImpl.setUserLocation(routePlanNodeProtocolBuild, strOptString, jLongValue, z10);
                }
            }
            jLongValue = 0;
            d10 = 0.0d;
            if (jSONObjectOptJSONObject2.optInt(C11807bt.f67018aB) == 1) {
            }
            routePlanNodeProtocolBuild = new RoutePlanNodeProtocol.Builder().latitude(dDoubleValue).longitude(d10).build();
            syncShareImpl = this.mShareManagerImpl;
            if (syncShareImpl == null) {
                BDLog.m15578d(TAG, "parseResponsePassengerPointmShareManagerImpl is empty");
            } else {
                syncShareImpl.setUserLocation(routePlanNodeProtocolBuild, strOptString, jLongValue, z10);
            }
        } catch (JSONException e10) {
            BDLog.dforce(TAG, "Parse endPosition info happened exception", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int parseResponseStatus(String str) throws Throwable {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("status")) {
                return jSONObject.getInt("status");
            }
            return -1;
        } catch (JSONException e10) {
            BDLog.dforce(TAG, "ParseResponseStatus json happened exception", e10);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean registerOrder(List<OrderInfoProtocol> list) {
        Map<String, Object> mapGenerateOneRegParam;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    String coordTypeStr = getCoordTypeStr();
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        try {
                            OrderInfoProtocol orderInfoProtocol = list.get(i10);
                            if (orderInfoProtocol != null && (mapGenerateOneRegParam = generateOneRegParam(orderInfoProtocol, coordTypeStr)) != null) {
                                addOrderToUnRegisterList(orderInfoProtocol.getOrderId());
                                jSONArray.put(i10, new JSONObject(mapGenerateOneRegParam));
                                SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                                if (syncShareImpl != null) {
                                    syncShareImpl.addUserOP("w.1.7.1", orderInfoProtocol.getOrderId(), orderInfoProtocol.driverId, this.mHashCode);
                                }
                            }
                        } catch (JSONException e10) {
                            e10.printStackTrace();
                            return false;
                        }
                    }
                    BDLog.m15578d(TAG, "jsonArray : " + jSONArray.toString());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("order_detail", jSONArray);
                    return sendRegisterOrder(generateRegisterOrderSubUrl(jSONObject), list);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        BDLog.m15580e(TAG, "BNOrderInfo is null");
        return false;
    }

    private void registerShareLocationHandler(Handler handler) throws Throwable {
        SyncShareImpl syncShareImpl = this.mShareManagerImpl;
        if (syncShareImpl == null) {
            BDLog.m15580e(TAG, "registerShareLocationHandler ShareManagerInterface cannot be empty");
            return;
        }
        int i10 = this.mOrderType;
        if (i10 == 0) {
            syncShareImpl.registerNormalShareLocationHandler(handler);
        } else if (1 == i10) {
            syncShareImpl.registerCarPoolShareLocationHandler(handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllUnregisterOrder(List<OrderInfoProtocol> list) {
        SQLiteDatabase sQLiteDatabase;
        if (list == null || list.size() <= 0 || (sQLiteDatabase = this.mDatabase) == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        synchronized (this.mUnRegisterOrderSet) {
            this.mUnRegisterOrderSet.clear();
        }
        for (OrderInfoProtocol orderInfoProtocol : list) {
            if (orderInfoProtocol != null) {
                this.mDatabase.delete("orderInfo", "orderId = ? and remark = ?", new String[]{orderInfoProtocol.getOrderId(), "register_order"});
            }
        }
    }

    private void removeLastParentOrderReleatedInfoFromDB() throws Throwable {
        removeRouteInfoWithDefaultParentIDFromDB();
        OrderInfoProtocol orderInfoProtocolLoadParentOrderInfo = loadParentOrderInfo();
        if (orderInfoProtocolLoadParentOrderInfo == null) {
            BDLog.m15580e(TAG, "preOrderInfo is null");
            return;
        }
        if (orderInfoProtocolLoadParentOrderInfo.orderType == 0) {
            orderInfoProtocolLoadParentOrderInfo.setOrderId(MD5Util.getMD5String(orderInfoProtocolLoadParentOrderInfo.getOrderId(), orderInfoProtocolLoadParentOrderInfo.companyServerId));
        }
        removeParentOrderRelatedInfoFromDB(orderInfoProtocolLoadParentOrderInfo.getOrderId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNotUpdateOrder(String str) {
        SQLiteDatabase sQLiteDatabase;
        if (TextUtils.isEmpty(str) || (sQLiteDatabase = this.mDatabase) == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        this.mDatabase.delete("orderInfo", "orderId = ? and remark = ?", new String[]{str, "update_order"});
    }

    private void removeOrderFromUnRegisterList(final String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            BDLog.m15580e(TAG, "[addOrderToUnRegisterList]: orderId is empty");
            return;
        }
        ShareLocationHandler shareLocationHandler = this.mShareLocationHandler;
        if (shareLocationHandler == null) {
            BDLog.m15580e(TAG, "[removeOrderFromUnRegisterList]: mHandler is null");
        } else {
            shareLocationHandler.post(new Runnable() { // from class: com.baidu.datahub.ShareLocationManager.10
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (ShareLocationManager.this.mUnRegisterOrderSet) {
                        ShareLocationManager.this.mUnRegisterOrderSet.remove(str);
                    }
                }
            });
        }
    }

    private void removeOrderInfoFromDB(String str) throws Throwable {
        String[] strArr = {str};
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            this.mDatabase.delete("orderInfo", "parent_order_id = ?", strArr);
        } catch (Exception unused) {
            BDLog.m15580e(TAG, "[removeParentOrderInfoFromDataBase]:Database exception happened");
        }
    }

    private void removeParentOrderInfoFromDB() throws Throwable {
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            this.mDatabase.delete("parentOrderInfo", "", null);
        } catch (Exception unused) {
            BDLog.m15580e(TAG, "[removeParentOrderInfoFromDataBase]:Database exception happened");
        }
    }

    private void removeParentOrderRelatedInfoFromDB(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        removeOrderInfoFromDB(str);
        removeRouteInfoFromDB(str);
        removeParentOrderInfoFromDB();
    }

    private void removeRouteInfoFromDB(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            this.mDatabase.delete("routeInfo", "orderId = ?", new String[]{str});
        } catch (Exception unused) {
            BDLog.m15580e(TAG, "[removeParentOrderInfoFromDataBase]:Database exception happened");
        }
    }

    private void removeRouteInfoWithDefaultParentIDFromDB() throws Throwable {
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            this.mDatabase.delete("routeInfo", "orderId like ?", new String[]{"-+~$#empty_parent_id#$~+-_%"});
        } catch (Exception unused) {
            BDLog.m15580e(TAG, "[removeParentOrderInfoFromDataBase]:Database exception happened");
        }
    }

    private void removeUnregisterOrder(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.mDatabase.delete("orderInfo", "orderId = ? and remark = ?", new String[]{str, "register_order"});
        }
        removeOrderFromUnRegisterList(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean requestUpdateDriverStatus(final String str, final String str2, final int i10) {
        if (!this.mIsStopSynServer && this.mIsOrderRegisted) {
            if (str2 != null && !str2.isEmpty()) {
                this.mBaseRequest.sendRequest(7, "POST", str2, new HttpClient.ProtoResultCallBack() { // from class: com.baidu.datahub.ShareLocationManager.8
                    @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                    public void onFailed(HttpClient.HttpStateError httpStateError, String str3) throws Throwable {
                        BDLog.m15580e(ShareLocationManager.TAG, "update driver status failed,errCode:" + httpStateError + "result:" + str3);
                        if (HttpClient.HttpStateError.APP_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.APP_SERVER_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.USER_DELETED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.DAY_QUOTA_OVER_LIMIT == httpStateError) {
                            ShareLocationManager.this.mIsStopSynServer = true;
                        } else {
                            HttpClient.HttpStateError httpStateError2 = HttpClient.HttpStateError.NETWORK_ERROR;
                            ShareLocationManager shareLocationManager = ShareLocationManager.this;
                            if (httpStateError2 == httpStateError) {
                                int i11 = shareLocationManager.mCountUpdateDriverStatusError;
                                ShareLocationManager shareLocationManager2 = ShareLocationManager.this;
                                if (i11 < 2) {
                                    ShareLocationManager.access$3108(shareLocationManager2);
                                    ShareLocationManager.this.requestUpdateDriverStatus(str, str2, i10);
                                } else {
                                    shareLocationManager2.mCountUpdateDriverStatusError = 0;
                                }
                            } else {
                                shareLocationManager.mCountUpdateDriverStatusError = 0;
                            }
                        }
                        if (ShareLocationManager.this.mShareManagerImpl != null) {
                            ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.7", str, String.valueOf(i10), ShareLocationManager.this.mHashCode);
                        }
                    }

                    @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                    public void onSuccess(String str3) throws Throwable {
                        BDLog.m15578d(ShareLocationManager.TAG, "update driver status success");
                        ShareLocationManager.this.mCountUpdateDriverStatusError = 0;
                        ShareLocationManager.this.mDatabase.delete("driverStatus", "orderId = ?", new String[]{str});
                        if (ShareLocationManager.this.mShareManagerImpl != null) {
                            ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.7", str, String.valueOf(i10), ShareLocationManager.this.mHashCode);
                        }
                    }
                });
                return true;
            }
            return false;
        }
        BDLog.m15580e(TAG, "[requestUpdateDriverStatus]: User is deleted by admin or order register failed");
        return false;
    }

    private synchronized boolean sendLocationInfo(String str, final int i10) {
        if (!this.mIsStopSynServer && this.mIsOrderRegisted) {
            if (str != null && !str.isEmpty()) {
                this.mBaseRequest.sendRequest(4, "POST", str, new HttpClient.ProtoResultCallBack() { // from class: com.baidu.datahub.ShareLocationManager.3
                    @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                    public void onFailed(HttpClient.HttpStateError httpStateError, String str2) throws Throwable {
                        BDLog.m15580e(ShareLocationManager.TAG, "[sendLocationInfo],errCode:" + httpStateError + "result:" + str2);
                        ShareLocationManager.this.mUploadStatus = DataStatus.error;
                        if (HttpClient.HttpStateError.APP_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.APP_SERVER_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.USER_DELETED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.DAY_QUOTA_OVER_LIMIT == httpStateError) {
                            ShareLocationManager.this.mIsStopSynServer = true;
                        }
                        ShareLocationManager.this.addLocationUpdateResponseLog(httpStateError.getValue());
                    }

                    @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                    public void onSuccess(String str2) throws Throwable {
                        BDLog.m15580e(ShareLocationManager.TAG, "[sendLocationInfo] success, result:" + str2);
                        ShareLocationManager.this.mCache.remove(i10);
                        ShareLocationManager.this.mUploadStatus = DataStatus.success;
                        ShareLocationManager shareLocationManager = ShareLocationManager.this;
                        shareLocationManager.addLocationUpdateResponseLog(shareLocationManager.parseResponseStatus(str2));
                        ShareLocationManager.this.handleEndPositionInfo(str2);
                        ShareLocationManager.this.parseResponsePassengerPoint(str2);
                    }
                });
                return true;
            }
            this.mUploadStatus = DataStatus.ready;
            return false;
        }
        BDLog.m15580e(TAG, "[sendLocationInfo]: User is deleted by admin or order register failedor order error");
        this.mUploadStatus = DataStatus.ready;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean sendRegisterOrder(final String str, final List<OrderInfoProtocol> list) {
        if (this.mIsStopSynServer) {
            BDLog.m15580e(TAG, "[sendRegisterOrder]: User is deleted by admin");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.mBaseRequest.sendRequest(1, "POST", str, new HttpClient.ProtoResultCallBack() { // from class: com.baidu.datahub.ShareLocationManager.5
            @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
            public void onFailed(HttpClient.HttpStateError httpStateError, String str2) throws Throwable {
                BDLog.m15580e(ShareLocationManager.TAG, "register order failed,errCode:" + httpStateError + "result:" + str2);
                if (HttpClient.HttpStateError.SERVER_INNER == httpStateError) {
                    if (ShareLocationManager.this.mCountRegisterServerError < 1) {
                        ShareLocationManager.access$2508(ShareLocationManager.this);
                        ShareLocationManager.this.sendRegisterOrder(str, list);
                    }
                } else if (HttpClient.HttpStateError.APP_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.APP_SERVER_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.USER_DELETED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.DAY_QUOTA_OVER_LIMIT == httpStateError) {
                    ShareLocationManager.this.mIsStopSynServer = true;
                } else if (HttpClient.HttpStateError.NETWORK_ERROR == httpStateError) {
                    int i10 = ShareLocationManager.this.mCountRegisterNetError;
                    ShareLocationManager shareLocationManager = ShareLocationManager.this;
                    if (i10 < 2) {
                        ShareLocationManager.access$2308(shareLocationManager);
                        ShareLocationManager.this.sendRegisterOrder(str, list);
                    } else {
                        BDLog.m15580e(ShareLocationManager.TAG, "network error times:" + shareLocationManager.mCountRegisterNetError);
                    }
                } else if (HttpClient.HttpStateError.PART_ORDERS_REG_FAILED == httpStateError) {
                    ShareLocationManager.this.handleRegisterOrderResult(str2, list);
                } else if ((HttpClient.HttpStateError.PARAM_ERROR == httpStateError && !ShareLocationManager.this.isParentOrderInfoEmpty()) || HttpClient.HttpStateError.ORDER_ATTR_DISMATCH == httpStateError || HttpClient.HttpStateError.PARENT_ORDER_NOT_EXIST == httpStateError || HttpClient.HttpStateError.PARENT_ORDER_FINISH == httpStateError) {
                    ShareLocationManager.this.removeAllUnregisterOrder(list);
                }
                if (ShareLocationManager.this.mShareManagerImpl != null) {
                    ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.6", "dr", String.valueOf(httpStateError.getValue()), ShareLocationManager.this.mHashCode);
                }
            }

            @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
            public void onSuccess(String str2) throws Throwable {
                BDLog.m15578d(ShareLocationManager.TAG, "register order success");
                ShareLocationManager.this.mCountRegisterNetError = 0;
                ShareLocationManager.this.mCountRegisterPartFailed = 0;
                ShareLocationManager.this.mCountRegisterServerError = 0;
                ShareLocationManager.this.handleRegisterOrderResult(str2, list);
                if (ShareLocationManager.this.mShareManagerImpl != null) {
                    ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.6", "dr", String.valueOf(ShareLocationManager.this.parseResponseStatus(str2)), ShareLocationManager.this.mHashCode);
                }
            }
        }, HttpClient.ContentType.FORM_DATA);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean sendRouteInfo(final String str, final String str2, final Map<String, Object> map) {
        if (!this.mIsStopSynServer && this.mIsOrderRegisted) {
            if (map != null && str2 != null && !str2.isEmpty()) {
                this.mBaseRequest.sendRequest(3, "POST", str2, new HttpClient.ProtoResultCallBack() { // from class: com.baidu.datahub.ShareLocationManager.4
                    @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                    public void onFailed(HttpClient.HttpStateError httpStateError, String str3) throws Throwable {
                        BDLog.m15580e(ShareLocationManager.TAG, "update route failed,errCode:" + httpStateError + "result:" + str3);
                        if (HttpClient.HttpStateError.APP_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.APP_SERVER_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.USER_DELETED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.DAY_QUOTA_OVER_LIMIT == httpStateError) {
                            ShareLocationManager.this.mIsStopSynServer = true;
                        } else {
                            HttpClient.HttpStateError httpStateError2 = HttpClient.HttpStateError.NETWORK_ERROR;
                            ShareLocationManager shareLocationManager = ShareLocationManager.this;
                            if (httpStateError2 == httpStateError) {
                                int i10 = shareLocationManager.mCountUpdateRouteInfoError;
                                ShareLocationManager shareLocationManager2 = ShareLocationManager.this;
                                if (i10 < 2) {
                                    ShareLocationManager.access$2008(shareLocationManager2);
                                    ShareLocationManager.this.sendRouteInfo(str, str2, map);
                                } else {
                                    shareLocationManager2.mCountUpdateRouteInfoError = 0;
                                }
                            } else {
                                shareLocationManager.mCountUpdateRouteInfoError = 0;
                            }
                        }
                        if (ShareLocationManager.this.mShareManagerImpl != null) {
                            ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.6", "dp", String.valueOf(httpStateError.getValue()), ShareLocationManager.this.mHashCode);
                        }
                    }

                    @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                    public void onSuccess(String str3) throws Throwable {
                        BDLog.m15578d(ShareLocationManager.TAG, "update route success");
                        ShareLocationManager.this.mCountUpdateRouteInfoError = 0;
                        ShareLocationManager.this.mDatabase.delete("routeInfo", "orderId = ?", new String[]{str});
                        if (ShareLocationManager.this.mShareManagerImpl != null) {
                            ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.6", "dp", String.valueOf(ShareLocationManager.this.parseResponseStatus(str3)), ShareLocationManager.this.mHashCode);
                        }
                    }
                });
                return true;
            }
            return false;
        }
        BDLog.m15580e(TAG, "[sendRouteInfo]: User is deleted by admin or order register failed");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean sendUpdateOrder(final String str, final String str2) {
        if (this.mIsStopSynServer || !this.mIsOrderRegisted) {
            BDLog.m15580e(TAG, "[sendUpdateOrder]: User is deleted by admin or order register failedor order error");
            return false;
        }
        if (str2 == null) {
            return false;
        }
        this.mBaseRequest.sendRequest(2, "POST", str2, new HttpClient.ProtoResultCallBack() { // from class: com.baidu.datahub.ShareLocationManager.2
            @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
            public void onFailed(HttpClient.HttpStateError httpStateError, String str3) throws Throwable {
                BDLog.m15580e(ShareLocationManager.TAG, "update order failed,errCode:" + httpStateError + "result:" + str3);
                if (HttpClient.HttpStateError.SERVER_INNER == httpStateError) {
                    if (ShareLocationManager.this.mCountUpdateServerError < 1) {
                        ShareLocationManager.access$1308(ShareLocationManager.this);
                        ShareLocationManager.this.sendUpdateOrder(str, str2);
                    }
                } else if (HttpClient.HttpStateError.APP_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.APP_SERVER_DISABLED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.USER_DELETED_BY_ADMIN == httpStateError || HttpClient.HttpStateError.DAY_QUOTA_OVER_LIMIT == httpStateError) {
                    ShareLocationManager.this.mIsStopSynServer = true;
                } else {
                    HttpClient.HttpStateError httpStateError2 = HttpClient.HttpStateError.NETWORK_ERROR;
                    ShareLocationManager shareLocationManager = ShareLocationManager.this;
                    if (httpStateError2 == httpStateError) {
                        int i10 = shareLocationManager.mCountUpdateNetError;
                        ShareLocationManager shareLocationManager2 = ShareLocationManager.this;
                        if (i10 < 2) {
                            ShareLocationManager.access$908(shareLocationManager2);
                            ShareLocationManager.this.sendUpdateOrder(str, str2);
                        } else {
                            shareLocationManager2.mCountUpdateNetError = 0;
                        }
                    } else {
                        shareLocationManager.mCountUpdateNetError = 0;
                    }
                }
                if (ShareLocationManager.this.mShareManagerImpl != null) {
                    ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.6", "ds", String.valueOf(httpStateError.getValue()), ShareLocationManager.this.mHashCode);
                }
            }

            @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
            public void onSuccess(String str3) throws Throwable {
                BDLog.m15580e(ShareLocationManager.TAG, "update order success");
                ShareLocationManager.this.removeNotUpdateOrder(str);
                ShareLocationManager.this.mCountUpdateNetError = 0;
                if (ShareLocationManager.this.mShareManagerImpl != null) {
                    ShareLocationManager.this.mShareManagerImpl.addUserOP("w.1.7.6", "ds", String.valueOf(ShareLocationManager.this.parseResponseStatus(str3)), ShareLocationManager.this.mHashCode);
                }
            }
        });
        return true;
    }

    private void setCommonInfo(JSONObject jSONObject, OrderInfoProtocol orderInfoProtocol) throws Throwable {
        OrderInfoProtocol orderInfoProtocol2;
        if (orderInfoProtocol == null) {
            BDLog.m15580e(TAG, "[getParentOrderInfo]:orderIdList is null, getParentOrderInfo failed");
            return;
        }
        String str = orderInfoProtocol.preOrderId;
        if (orderInfoProtocol.orderType == 0 && !TextUtils.isEmpty(str) && (orderInfoProtocol2 = this.mParentOrderInfo) != null && !orderInfoProtocol2.getOrderId().equals(orderInfoProtocol.getOrderId())) {
            BDLog.m15580e(TAG, "[getParentOrderInfo]:previousOrderId is normal");
            return;
        }
        if (this.mParentOrderInfo == null) {
            this.mParentOrderInfo = new OrderInfoProtocol();
        }
        OrderInfoProtocol orderInfoProtocol3 = this.mParentOrderInfo;
        int i10 = orderInfoProtocol.orderType;
        orderInfoProtocol3.orderType = i10;
        orderInfoProtocol3.driverId = orderInfoProtocol.driverId;
        orderInfoProtocol3.companyServerId = orderInfoProtocol.companyServerId;
        if (1 == i10) {
            orderInfoProtocol3.orderState = 10;
            orderInfoProtocol3.setOrderId(jSONObject.optString("parent_order_id"));
        } else if (i10 == 0) {
            orderInfoProtocol3.setOrderId(orderInfoProtocol.getOrderId());
        }
        insertParentOrderInfoToDataBase(this.mParentOrderInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean updateLocationInfo(String str) {
        if (isParentOrderInfoEmpty()) {
            BDLog.m15580e(TAG, "[updateLocationInfo]:mParentOrderInfo is empty");
            return false;
        }
        this.mUploadStatus = DataStatus.process;
        int size = this.mCache.getSize();
        if (size == 0) {
            this.mUploadStatus = DataStatus.ready;
            return false;
        }
        List<ShareETAInfoProtocol> eTAInfos = getETAInfos();
        String str2 = "";
        if (eTAInfos != null && eTAInfos.size() > 0) {
            str2 = eTAInfos.get(0).routeID;
        }
        HashMap map = new HashMap();
        try {
            map.put("order_id", whetherToEncodeParameter(getParentOrderId(), true));
            map.put("company", whetherToEncodeParameter(this.mParentOrderInfo.companyServerId, true));
            map.put("order_attr", whetherToEncodeParameter(this.mParentOrderInfo.driverId, true));
            map.put("points", whetherToEncodeParameter(this.mCache.formatPointsData(size), true));
            map.put("modify_time", Long.valueOf(System.currentTimeMillis() / 1000));
            int i10 = this.mParentOrderInfo.orderType;
            if (i10 == 0) {
                if (!TextUtils.isEmpty(str)) {
                    map.put("route_id", whetherToEncodeParameter(str, true));
                } else if (!TextUtils.isEmpty(str2)) {
                    map.put("route_id", whetherToEncodeParameter(str2, true));
                }
                map.put("status", Integer.valueOf(this.mParentOrderInfo.orderState));
                generateRunAndRemainInfo(map);
            } else if (i10 == 1) {
                if (!TextUtils.isEmpty(str)) {
                    map.put("route_id", whetherToEncodeParameter(str, true));
                } else if (!TextUtils.isEmpty(str2)) {
                    map.put("route_id", whetherToEncodeParameter(str2, true));
                }
                map.put("status", "10");
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    generateRunAndRemainInfo(map);
                }
            }
            map.put("order_type", Integer.valueOf(this.mParentOrderInfo.orderType));
            map.put("trip_mode", getTripMode());
            map.put("token", whetherToEncodeParameter(this.mAuthToken, true));
            String requestData = getRequestData(map, 1);
            SyncShareImpl syncShareImpl = this.mShareManagerImpl;
            if (syncShareImpl != null) {
                map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
            }
            BDLog.m15580e("ShareLocationManagerparamSign", requestData);
            String requestData2 = getRequestData(map, 0);
            BDLog.m15578d(TAG, "*******update location data:" + requestData2);
            return sendLocationInfo(requestData2, size);
        } catch (Exception e10) {
            this.mUploadStatus = DataStatus.ready;
            BDLog.dforce(TAG, "updateLocationInfo exception happened.", e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean updateOrder(OrderInfoProtocol orderInfoProtocol) {
        if (orderInfoProtocol == null) {
            BDLog.m15580e(TAG, "BNOrderInfo is null");
            return false;
        }
        HashMap map = new HashMap();
        try {
            map.put("order_id", whetherToEncodeParameter(MD5Util.getMD5String(orderInfoProtocol.getOrderId(), orderInfoProtocol.companyServerId), true));
            map.put("company", whetherToEncodeParameter(orderInfoProtocol.companyServerId, true));
            map.put("order_attr", whetherToEncodeParameter(orderInfoProtocol.driverId, true));
            map.put("status", Integer.valueOf(orderInfoProtocol.orderState));
            map.put("modify_time", Long.valueOf(System.currentTimeMillis() / 1000));
            map.put("order_type", Integer.valueOf(orderInfoProtocol.orderType));
            map.put("trip_mode", getTripMode());
            map.put("token", whetherToEncodeParameter(this.mAuthToken, true));
            String requestData = getRequestData(map, 1);
            SyncShareImpl syncShareImpl = this.mShareManagerImpl;
            if (syncShareImpl != null) {
                map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
            }
            BDLog.m15580e("ShareLocationManagerparamSign", requestData);
            String requestData2 = getRequestData(map, 0);
            BDLog.m15578d(TAG, "updateOrder data:" + requestData2);
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.mDatabase.delete("orderInfo", "orderId = ? and remark = ?", new String[]{orderInfoProtocol.getOrderId(), "update_order"});
                this.mDatabase.execSQL("insert into orderInfo (orderId,companyServerId,driverId,orderState,cur_point,start_point,start_poiid,start_name,end_point,end_poiid,end_name,cuid,remark,order_type,parent_order_id) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)", new String[]{orderInfoProtocol.getOrderId(), orderInfoProtocol.companyServerId, orderInfoProtocol.driverId, String.valueOf(orderInfoProtocol.orderState), (String) map.get("cur_pos"), "", "", "", "", "", "", "", "update_order", String.valueOf(orderInfoProtocol.orderType), getParentOrderId()});
            }
            return sendUpdateOrder(orderInfoProtocol.getOrderId(), requestData2);
        } catch (Exception e10) {
            BDLog.dforce(TAG, "updateOrder exception happened", e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:114:0x026e  */
    /* JADX WARN: Code duplicated, block: B:130:0x032b A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0016, B:11:0x0022, B:13:0x0029, B:15:0x0034, B:18:0x003b, B:20:0x0043, B:23:0x004c, B:25:0x0052, B:27:0x0056, B:29:0x005a, B:32:0x005f, B:37:0x006a, B:39:0x0081, B:48:0x00ca, B:50:0x00df, B:52:0x00e8, B:54:0x00f1, B:56:0x00fa, B:58:0x0105, B:60:0x0110, B:62:0x0121, B:64:0x012a, B:66:0x0137, B:68:0x0144, B:73:0x0150, B:75:0x015e, B:78:0x0167, B:110:0x0254, B:112:0x025d, B:115:0x0270, B:116:0x0277, B:118:0x027d, B:120:0x029a, B:122:0x02a0, B:123:0x02a5, B:125:0x02a9, B:127:0x02af, B:128:0x0323, B:130:0x032b, B:134:0x0336, B:82:0x0172, B:84:0x0191, B:86:0x0197, B:89:0x01b5, B:91:0x01c2, B:93:0x01c8, B:96:0x01e7, B:99:0x01ed, B:101:0x01fa, B:103:0x0223, B:104:0x0231, B:95:0x01df, B:88:0x01ad, B:137:0x033c, B:38:0x0079, B:35:0x0066, B:41:0x0097, B:44:0x00a0, B:47:0x00a9), top: B:143:0x0014, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0336 A[Catch: all -> 0x001f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0016, B:11:0x0022, B:13:0x0029, B:15:0x0034, B:18:0x003b, B:20:0x0043, B:23:0x004c, B:25:0x0052, B:27:0x0056, B:29:0x005a, B:32:0x005f, B:37:0x006a, B:39:0x0081, B:48:0x00ca, B:50:0x00df, B:52:0x00e8, B:54:0x00f1, B:56:0x00fa, B:58:0x0105, B:60:0x0110, B:62:0x0121, B:64:0x012a, B:66:0x0137, B:68:0x0144, B:73:0x0150, B:75:0x015e, B:78:0x0167, B:110:0x0254, B:112:0x025d, B:115:0x0270, B:116:0x0277, B:118:0x027d, B:120:0x029a, B:122:0x02a0, B:123:0x02a5, B:125:0x02a9, B:127:0x02af, B:128:0x0323, B:130:0x032b, B:134:0x0336, B:82:0x0172, B:84:0x0191, B:86:0x0197, B:89:0x01b5, B:91:0x01c2, B:93:0x01c8, B:96:0x01e7, B:99:0x01ed, B:101:0x01fa, B:103:0x0223, B:104:0x0231, B:95:0x01df, B:88:0x01ad, B:137:0x033c, B:38:0x0079, B:35:0x0066, B:41:0x0097, B:44:0x00a0, B:47:0x00a9), top: B:143:0x0014, inners: #0 }] */
    public synchronized boolean updateRoute(ShareRouteInfoProtocol shareRouteInfoProtocol) {
        String str;
        String str2;
        int i10;
        String parentOrderId;
        int i11;
        String strWhetherToEncodeParameter;
        String str3;
        String str4;
        String str5;
        String requestData;
        SyncShareImpl syncShareImpl;
        String requestData2;
        ArrayList<String> outOfRangeOrdersFromDataBase;
        SQLiteDatabase sQLiteDatabase;
        if (shareRouteInfoProtocol == null) {
            BDLog.m15580e(TAG, "[updateRoute]:BNShareRouteInfo is null");
            return false;
        }
        if (isParentOrderInfoEmpty()) {
            BDLog.m15580e(TAG, "[updateRoute]:mParentOrderInfo is null");
            List<? extends OrderInfoProtocol> list = shareRouteInfoProtocol.orderInfos;
            if (list != null && list.size() > 0) {
                OrderInfoProtocol orderInfoProtocol = list.get(0);
                if (orderInfoProtocol == null) {
                    BDLog.m15580e(TAG, "[updateRoute]:orderInfo is null");
                    return false;
                }
                if (orderInfoProtocol.getOrderId() != null && (str = orderInfoProtocol.companyServerId) != null && (str2 = orderInfoProtocol.driverId) != null && shareRouteInfoProtocol.sessionId != null) {
                    int i12 = orderInfoProtocol.orderType;
                    i10 = 1 == i12 ? 10 : orderInfoProtocol.orderState;
                    if (1 == i12) {
                        parentOrderId = "-+~$#empty_parent_id#$~+-_" + this.mHashCode;
                    } else {
                        parentOrderId = MD5Util.getMD5String(orderInfoProtocol.getOrderId(), str);
                    }
                    i11 = orderInfoProtocol.orderType;
                    BDLog.m15580e(TAG, "[updateRoute]:mParentOrderInfo update route set data" + parentOrderId);
                }
                BDLog.m15580e(TAG, "[updateRoute]:must parameter is null");
                return false;
            }
            BDLog.m15580e(TAG, "[updateRoute]:orderInfos is empty");
            return false;
        }
        OrderInfoProtocol orderInfoProtocol2 = this.mParentOrderInfo;
        str = orderInfoProtocol2.companyServerId;
        str2 = orderInfoProtocol2.driverId;
        i10 = orderInfoProtocol2.orderState;
        int i13 = orderInfoProtocol2.orderType;
        parentOrderId = getParentOrderId();
        BDLog.m15580e(TAG, "[updateRoute]:mParentOrderInfo update route get cache" + parentOrderId);
        i11 = i13;
        String str6 = str2;
        String str7 = parentOrderId;
        this.mRouteID = shareRouteInfoProtocol.curRouteMD5;
        Map<String, Object> map = new HashMap<>();
        String str8 = "";
        String str9 = "";
        try {
            map.put("order_id", whetherToEncodeParameter(str7, true));
            map.put("company", whetherToEncodeParameter(str, true));
            map.put("order_attr", whetherToEncodeParameter(str6, true));
            map.put("session_id", whetherToEncodeParameter(shareRouteInfoProtocol.sessionId, true));
            map.put("route_id", whetherToEncodeParameter(this.mRouteID, true));
            map.put("modify_time", Long.valueOf(System.currentTimeMillis() / 1000));
            map.put("status", Integer.valueOf(i10));
            map.put("order_type", Integer.valueOf(this.mParentOrderInfo.orderType));
            if (1 != i11) {
                if (i11 == 0) {
                    BDLog.m15580e(TAG, " [updateRoute] wayPointInfos ： " + shareRouteInfoProtocol.wayPointInfos);
                    String strGenerateWayPointsOrderSubSeq = generateWayPointsOrderSubSeq(shareRouteInfoProtocol.wayPointInfos, str7, false);
                    if (TextUtils.isEmpty(strGenerateWayPointsOrderSubSeq)) {
                        map.put("waypoints", "");
                    } else {
                        strGenerateWayPointsOrderSubSeq = whetherToEncodeParameter(strGenerateWayPointsOrderSubSeq, true);
                        BDLog.m15580e(TAG, " [updateRoute] subOrdersSeq ： " + strGenerateWayPointsOrderSubSeq);
                        map.put("waypoints", strGenerateWayPointsOrderSubSeq);
                    }
                    str8 = strGenerateWayPointsOrderSubSeq;
                    String strGeneratePathPlanWayPointsOrderSubSeq = generatePathPlanWayPointsOrderSubSeq(shareRouteInfoProtocol.wayPointInfos, str7, false);
                    if (TextUtils.isEmpty(strGeneratePathPlanWayPointsOrderSubSeq)) {
                        map.put("pathplan_points", "");
                    } else {
                        strGeneratePathPlanWayPointsOrderSubSeq = whetherToEncodeParameter(strGeneratePathPlanWayPointsOrderSubSeq, true);
                        BDLog.m15580e(TAG, " [updateRoute] subNewRowOrdersSeq ： " + strGeneratePathPlanWayPointsOrderSubSeq);
                        map.put("pathplan_points", strGeneratePathPlanWayPointsOrderSubSeq);
                    }
                    str9 = strGeneratePathPlanWayPointsOrderSubSeq;
                    RoutePlanNodeProtocol routePlanNodeProtocol = shareRouteInfoProtocol.endNodeInfo;
                    if (routePlanNodeProtocol != null) {
                        map.put("end_name", whetherToEncodeParameter(routePlanNodeProtocol.getName(), true));
                        map.put("end_point", whetherToEncodeParameter(shareRouteInfoProtocol.endNodeInfo.getLongitude() + SystemInfoUtil.COMMA + shareRouteInfoProtocol.endNodeInfo.getLatitude(), true));
                        map.put("end_poiid", whetherToEncodeParameter(shareRouteInfoProtocol.endNodeInfo.getId(), true));
                    } else {
                        map.put("end_name", "");
                        map.put("end_point", "");
                        map.put("end_poiid", "");
                    }
                    str3 = "";
                } else {
                    strWhetherToEncodeParameter = "";
                }
                str4 = str8;
                str5 = str9;
                map.put("trip_mode", getTripMode());
                map.put("token", whetherToEncodeParameter(this.mAuthToken, true));
                requestData = getRequestData(map, 1);
                syncShareImpl = this.mShareManagerImpl;
                if (syncShareImpl != null) {
                    map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
                }
                BDLog.m15580e("ShareLocationManager paramSign", requestData);
                requestData2 = getRequestData(map, 0);
                BDLog.m15578d(TAG, "*********update route data:" + requestData2);
                outOfRangeOrdersFromDataBase = getOutOfRangeOrdersFromDataBase("routeInfo");
                if (outOfRangeOrdersFromDataBase != null && !outOfRangeOrdersFromDataBase.isEmpty()) {
                    deleteFromDB("routeInfo", outOfRangeOrdersFromDataBase);
                }
                sQLiteDatabase = this.mDatabase;
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    this.mDatabase.delete("routeInfo", "orderId = ?", new String[]{str7});
                    this.mDatabase.execSQL("insert into routeInfo(orderId,companyServerId,driverId,orderState,sessionId,curRouteMD5,modify_time,sub_orders_seq,order_type,end_name,end_point,end_poiid,waypoints,pathplan_points) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)", new String[]{str7, (String) map.get("company"), (String) map.get("order_attr"), String.valueOf(map.get("status")), (String) map.get("session_id"), (String) map.get("route_id"), String.valueOf(map.get("modify_time")), str3, String.valueOf(i11), String.valueOf(map.get("end_name")), String.valueOf(map.get("end_point")), String.valueOf(map.get("end_poiid")), str4, str5});
                }
                if (DEFAULT_PARENT_ORDER_ID.equals(str7)) {
                    return sendRouteInfo(str7, requestData2, map);
                }
                BDLog.m15580e(TAG, "[updateRoute]: parentOrderId is empty");
                return false;
            }
            StringBuilder sb2 = new StringBuilder();
            if (!generateCarpoolOrderSubSeq(shareRouteInfoProtocol.wayPointInfos, str, sb2)) {
                BDLog.m15580e(TAG, "generateWayPointsOrderSubSeq failed");
                return false;
            }
            strWhetherToEncodeParameter = whetherToEncodeParameter(sb2.toString(), true);
            if (TextUtils.isEmpty(strWhetherToEncodeParameter)) {
                BDLog.m15580e(TAG, "subOrdersSeq is empty");
                return false;
            }
            map.put("sub_orders_seq", strWhetherToEncodeParameter);
            str3 = strWhetherToEncodeParameter;
            str4 = str8;
            str5 = str9;
            map.put("trip_mode", getTripMode());
            map.put("token", whetherToEncodeParameter(this.mAuthToken, true));
            requestData = getRequestData(map, 1);
            syncShareImpl = this.mShareManagerImpl;
            if (syncShareImpl != null) {
                map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
            }
            BDLog.m15580e("ShareLocationManager paramSign", requestData);
            requestData2 = getRequestData(map, 0);
            BDLog.m15578d(TAG, "*********update route data:" + requestData2);
            outOfRangeOrdersFromDataBase = getOutOfRangeOrdersFromDataBase("routeInfo");
            if (outOfRangeOrdersFromDataBase != null) {
                deleteFromDB("routeInfo", outOfRangeOrdersFromDataBase);
            }
            sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null) {
                this.mDatabase.delete("routeInfo", "orderId = ?", new String[]{str7});
                this.mDatabase.execSQL("insert into routeInfo(orderId,companyServerId,driverId,orderState,sessionId,curRouteMD5,modify_time,sub_orders_seq,order_type,end_name,end_point,end_poiid,waypoints,pathplan_points) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)", new String[]{str7, (String) map.get("company"), (String) map.get("order_attr"), String.valueOf(map.get("status")), (String) map.get("session_id"), (String) map.get("route_id"), String.valueOf(map.get("modify_time")), str3, String.valueOf(i11), String.valueOf(map.get("end_name")), String.valueOf(map.get("end_point")), String.valueOf(map.get("end_poiid")), str4, str5});
            }
            if (DEFAULT_PARENT_ORDER_ID.equals(str7)) {
                return sendRouteInfo(str7, requestData2, map);
            }
            BDLog.m15580e(TAG, "[updateRoute]: parentOrderId is empty");
            return false;
        } catch (Exception e10) {
            BDLog.dforce(TAG, "updateRoute exception happened.", e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:98:0x0199  */
    public synchronized boolean updateWayPointInfo() {
        int length;
        String parentOrderId = getParentOrderId();
        int i10 = 0;
        if (TextUtils.isEmpty(parentOrderId)) {
            BDLog.m15580e(TAG, "[updateWayPointInfo]: orderId is empty");
            return false;
        }
        String[] strArr = {parentOrderId};
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            String string = "";
            String requestData = "";
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorQuery = this.mDatabase.query("driverStatus", null, "orderId = ?", strArr, null, null, null);
                    if (cursorQuery == null) {
                        BDLog.m15580e(TAG, "[loadWayPoint]: cursor is null 0");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                    if (!this.mDatabase.isOpen()) {
                        cursorQuery.close();
                        BDLog.m15580e(TAG, "[loadWayPoint]: database is close");
                        cursorQuery.close();
                        return false;
                    }
                    String str = "-+~$#empty_parent_id#$~+-_" + this.mHashCode;
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        cursorQuery = this.mDatabase.query("driverStatus", null, "orderId = ?", new String[]{str}, null, null, null);
                        if (cursorQuery == null) {
                            BDLog.m15580e(TAG, "[loadWayPoint]: cursor is null");
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return false;
                        }
                        if (this.mDatabase.isOpen()) {
                            if (!cursorQuery.moveToFirst()) {
                            }
                        }
                        cursorQuery.close();
                        BDLog.m15580e(TAG, "[loadWayPoint]: Datsbase is close or cursor is empty");
                        cursorQuery.close();
                        return false;
                    }
                    Cursor cursor2 = cursorQuery;
                    try {
                        try {
                            Map<String, Object> map = new HashMap<>();
                            string = cursor2.getString(0);
                            if (str.equals(string)) {
                                try {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("orderId", parentOrderId);
                                    this.mDatabase.update("driverStatus", contentValues, "orderId = ?", new String[]{str});
                                } catch (Exception e10) {
                                    e = e10;
                                    cursor = cursor2;
                                    BDLog.dforce(TAG, "updateWayPointInfo exception: " + e.toString());
                                    if (cursor != null) {
                                        length = i10;
                                        cursor2 = cursor;
                                        cursor2.close();
                                        i10 = length;
                                    }
                                    return requestUpdateDriverStatus(parentOrderId, requestData, i10);
                                }
                            } else {
                                parentOrderId = string;
                            }
                            map.put("order_id", parentOrderId);
                            map.put("company", cursor2.getString(1));
                            map.put("order_attr", cursor2.getString(2));
                            map.put("status", Integer.valueOf(cursor2.getInt(3)));
                            String string2 = cursor2.getString(4);
                            map.put("waypoints", string2);
                            String[] strArrSplit = string2.split("\\|");
                            length = strArrSplit.length > 0 ? strArrSplit.length : 0;
                            try {
                                map.put("trip_mode", getTripMode());
                                map.put("token", whetherToEncodeParameter(this.mAuthToken, true));
                                String requestData2 = getRequestData(map, 1);
                                SyncShareImpl syncShareImpl = this.mShareManagerImpl;
                                if (syncShareImpl != null) {
                                    map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData2));
                                }
                                BDLog.m15580e("ShareLocationManager paramDriver", requestData2);
                                requestData = getRequestData(map, 0);
                                BDLog.m15578d(TAG, " load waypoint driver data:" + requestData);
                            } catch (Exception e11) {
                                e = e11;
                                i10 = length;
                                cursor = cursor2;
                                BDLog.dforce(TAG, "updateWayPointInfo exception: " + e.toString());
                                if (cursor != null) {
                                    length = i10;
                                    cursor2 = cursor;
                                }
                                return requestUpdateDriverStatus(parentOrderId, requestData, i10);
                            }
                        } catch (Exception e12) {
                            e = e12;
                            parentOrderId = string;
                        }
                        cursor2.close();
                        i10 = length;
                        return requestUpdateDriverStatus(parentOrderId, requestData, i10);
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursor2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Exception e13) {
                    e = e13;
                    parentOrderId = "";
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        BDLog.dforce(TAG, "Load way point info error beacause database can't error");
        return false;
    }

    public List<ShareETAInfoProtocol> getETAInfos() throws Throwable {
        if (this.mShareManagerImpl == null) {
            BDLog.m15580e(TAG, "getETAInfos ShareManagerInterface cannot be empty");
            return null;
        }
        int i10 = this.mOrderType;
        if (1 == i10) {
            BDLog.m15580e(TAG, "getETAInfos CAR_POOL_ORDER");
            return this.mShareManagerImpl.getCarPoolETAInfos();
        }
        if (i10 != 0) {
            return null;
        }
        BDLog.m15580e(TAG, "getETAInfos NORMAL_ORDER");
        return this.mShareManagerImpl.getNormalETAInfos();
    }

    public String getTripMode() {
        NavigationType navigationType = this.mNavigationType;
        if (navigationType == NavigationType.DRIVER) {
            return "driving";
        }
        return navigationType == NavigationType.WALK ? "walking" : "riding";
    }

    public boolean isHttpsEnable() {
        return HttpClient.isHttpsEnable;
    }

    public synchronized void onDestory() {
        try {
            unregisterShareLocationHandler(this.mShareLocationHandler);
            TimerTask timerTask = this.mUpdateInfoTask;
            if (timerTask != null) {
                timerTask.cancel();
                this.mUpdateInfoTask = null;
            }
            Timer timer = this.mUpdateInfoTimer;
            if (timer != null) {
                timer.cancel();
                this.mUpdateInfoTimer = null;
            }
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.isOpen()) {
                    this.mDatabase.close();
                }
                this.mDatabase = null;
            }
            ContextHelper.setContext(null);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onFinish(List<? extends OrderInfoProtocol> list) {
        try {
            loadOrderInfo();
            loadRouteInfo(getParentOrderId());
            if (list != null) {
                for (OrderInfoProtocol orderInfoProtocol : list) {
                    if (orderInfoProtocol != null) {
                        updateOrder(orderInfoProtocol);
                    }
                }
            }
            updateLocationInfo(this.mRouteID);
            updateWayPointInfo();
            removeRouteInfoWithDefaultParentIDFromDB();
            if (isParentOrderInfoEmpty()) {
                return;
            }
            removeParentOrderRelatedInfoFromDB(getParentOrderId());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void requestRouteInfo(OrderInfoProtocol orderInfoProtocol, final IRequestListenerProtocol iRequestListenerProtocol) throws Throwable {
        if (orderInfoProtocol == null || iRequestListenerProtocol == null) {
            BDLog.dforce(TAG, "BNOrderInfo or listener is null");
            return;
        }
        HashMap map = new HashMap();
        map.put("order_id", MD5Util.getMD5String(orderInfoProtocol.getOrderId(), orderInfoProtocol.companyServerId));
        map.put("company", orderInfoProtocol.companyServerId);
        map.put("order_attr", orderInfoProtocol.driverId);
        map.put("status", Integer.valueOf(orderInfoProtocol.orderState));
        map.put("trip_mode", getTripMode());
        try {
            map.put("token", this.mAuthToken);
            String requestData = getRequestData(map, 0);
            SyncShareImpl syncShareImpl = this.mShareManagerImpl;
            if (syncShareImpl != null) {
                map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
            }
            BDLog.m15580e("ShareLocationManagerparamSign", requestData);
        } catch (Exception e10) {
            BDLog.dforce(TAG, "requestRouteInfo exception happened.", e10);
        }
        String requestData2 = getRequestData(map, 0);
        BDLog.m15580e("ShareLocationManagerrequestRoute data = ", requestData2);
        if (TextUtils.isEmpty(requestData2)) {
            BDLog.dforce(TAG, "requestRoute data isEmpty");
        } else {
            this.mBaseRequest.sendRequest(6, "GET", requestData2, new HttpClient.ProtoResultCallBack() { // from class: com.baidu.datahub.ShareLocationManager.7
                @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                public void onFailed(HttpClient.HttpStateError httpStateError, String str) {
                    ShareLocationManager.this.notifyBNListener(httpStateError, str, iRequestListenerProtocol);
                }

                @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                public void onSuccess(String str) {
                    iRequestListenerProtocol.onRequestResult(200, "请求成功", str);
                }
            });
        }
    }

    public void retryRegisterShareLocationHandler() throws Throwable {
        if (this.mShareLocationHandler == null) {
            this.mShareLocationHandler = new ShareLocationHandler();
        }
        registerShareLocationHandler(this.mShareLocationHandler);
    }

    public void setHttpsEnable(boolean z10) {
        HttpClient.isHttpsEnable = z10;
    }

    public void setLogEnable(boolean z10) {
        BDLog.setLogEnable(z10);
    }

    public void unregisterShareLocationHandler(Handler handler) throws Throwable {
        SyncShareImpl syncShareImpl = this.mShareManagerImpl;
        if (syncShareImpl == null) {
            BDLog.m15580e(TAG, "unregisterShareLocationHandler ShareManagerInterface cannot be empty");
            return;
        }
        int i10 = this.mOrderType;
        if (i10 == 0) {
            syncShareImpl.unregisterNormalShareLocationHandler(handler);
        } else if (1 == i10) {
            syncShareImpl.unregisterCarPoolShareLocationHandler(handler);
        }
    }

    public boolean uploadRouteInfo(ShareRouteInfoProtocol shareRouteInfoProtocol, final IRequestListenerProtocol iRequestListenerProtocol) throws Throwable {
        if (shareRouteInfoProtocol == null || iRequestListenerProtocol == null) {
            BDLog.dforce(TAG, "BNShareRouteInfo or listener is null");
            return false;
        }
        List<? extends OrderInfoProtocol> list = shareRouteInfoProtocol.orderInfos;
        if (list == null || list.size() < 1) {
            BDLog.dforce(TAG, "orderInfos is null");
            return false;
        }
        OrderInfoProtocol orderInfoProtocol = list.get(0);
        if (orderInfoProtocol == null) {
            BDLog.dforce(TAG, "bnOrderInfo is null");
            return false;
        }
        HashMap map = new HashMap();
        map.put("order_id", MD5Util.getMD5String(orderInfoProtocol.getOrderId(), orderInfoProtocol.companyServerId));
        map.put("company", orderInfoProtocol.companyServerId);
        map.put("order_attr", orderInfoProtocol.driverId);
        map.put("status", Integer.valueOf(orderInfoProtocol.orderState));
        map.put("session_id", shareRouteInfoProtocol.sessionId);
        map.put("mrsl", shareRouteInfoProtocol.mrsl);
        map.put("route_id", shareRouteInfoProtocol.curRouteMD5);
        map.put("start_point", shareRouteInfoProtocol.startNode);
        map.put("end_point", shareRouteInfoProtocol.endNode);
        map.put("preference", Integer.valueOf(shareRouteInfoProtocol.preference));
        map.put("coord_type", "gcj02");
        map.put("trip_mode", getTripMode());
        try {
            map.put("token", this.mAuthToken);
            String requestData = getRequestData(map, 0);
            SyncShareImpl syncShareImpl = this.mShareManagerImpl;
            if (syncShareImpl != null) {
                map.put(HttpConstants.SIGN, syncShareImpl.getSignMD5String(requestData));
            }
            BDLog.m15580e("ShareLocationManagerparamSign", requestData);
            String requestData2 = getRequestData(getURLEncodeRequestData(map), 0);
            BDLog.m15580e("ShareLocationManageruploadRoute data = ", requestData2);
            if (requestData2.isEmpty()) {
                BDLog.dforce(TAG, "uploadRoute data isEmpty");
                return false;
            }
            this.mBaseRequest.sendRequest(5, "POST", requestData2, new HttpClient.ProtoResultCallBack() { // from class: com.baidu.datahub.ShareLocationManager.6
                @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                public void onFailed(HttpClient.HttpStateError httpStateError, String str) {
                    ShareLocationManager.this.notifyBNListener(httpStateError, str, iRequestListenerProtocol);
                }

                @Override // com.baidu.datahub.HttpClient.ProtoResultCallBack
                public void onSuccess(String str) {
                    iRequestListenerProtocol.onRequestResult(200, "请求成功", str);
                }
            });
            return true;
        } catch (Exception e10) {
            BDLog.dforce(TAG, "uploadRouteInfo exception happened.", e10);
            return false;
        }
    }

    public String whetherToEncodeParameter(String str, boolean z10) throws Throwable {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return z10 ? URLEncoder.encode(str, DataUtil.UTF8) : str;
        } catch (UnsupportedEncodingException e10) {
            BDLog.m15580e(TAG, "encode encodeStr failed:" + e10.toString());
            return "";
        }
    }

    public ShareLocationManager(String str, String str2, int i10, SyncShareImpl syncShareImpl, NavigationType navigationType) throws Throwable {
        this.mShareLocationHandler = new ShareLocationHandler();
        this.mInterval = 2;
        this.mFirstInitTimer = false;
        this.mUploadStatus = DataStatus.ready;
        this.mBaseRequest = new BaseRequest();
        this.mCountRegisterNetError = 0;
        this.mCountRegisterPartFailed = 0;
        this.mCountRegisterServerError = 0;
        this.mCountUpdateNetError = 0;
        this.mCountUpdateServerError = 0;
        this.mCountUpdateRouteInfoError = 0;
        this.mCountUpdateDriverStatusError = 0;
        this.mLastLocationChangeTime = 0L;
        this.mLastUpdateLocResponseTime = 0L;
        this.mLastUpdateLocationStatus = -1000;
        this.mIsStopSynServer = false;
        this.mIsOrderRegisted = false;
        this.mHashCode = "";
        this.mRouteID = null;
        this.mParentOrderInfo = new OrderInfoProtocol();
        this.mUnRegisterOrderSet = Collections.synchronizedSet(new HashSet());
        this.mUpdateInfoTimer = new Timer();
        this.mUpdateInfoTask = new TimerTask() { // from class: com.baidu.datahub.ShareLocationManager.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (DataStatus.process != ShareLocationManager.this.mUploadStatus) {
                    ShareLocationManager.this.loadOrderInfo();
                    ShareLocationManager.this.loadUpdateOrderInfo();
                    ShareLocationManager shareLocationManager = ShareLocationManager.this;
                    shareLocationManager.loadRouteInfo(shareLocationManager.getParentOrderId());
                    ShareLocationManager shareLocationManager2 = ShareLocationManager.this;
                    shareLocationManager2.updateLocationInfo(shareLocationManager2.mRouteID);
                    ShareLocationManager.this.updateWayPointInfo();
                }
            }
        };
        this.mNavigationType = NavigationType.DRIVER;
        initManager(str, str2, i10, syncShareImpl, navigationType);
    }
}
