package com.baidu.navisdk.adapter.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.adapter.BNRoutePlanNode;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.adapter.IBNRoutePlanManager;
import com.baidu.navisdk.adapter.impl.base.BNaviAuthManager;
import com.baidu.navisdk.adapter.struct.BNRoutePlanInfos;
import com.baidu.navisdk.adapter.struct.VehicleConstant;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.datastruct.RoutePlanTime;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7273k0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.statistic.C7400m;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comjni.tools.JNITools;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p630t1.C18590d;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4290d implements IBNRoutePlanManager {

    /* JADX INFO: renamed from: i */
    private static final String f21111i = "d";

    /* JADX INFO: renamed from: j */
    private static C4290d f21112j;

    /* JADX INFO: renamed from: b */
    private IBNRoutePlanManager.RouteLinkDataListener f21114b;

    /* JADX INFO: renamed from: c */
    private IBNRoutePlanManager.SelectRouteListener f21115c;

    /* JADX INFO: renamed from: a */
    private boolean f21113a = false;

    /* JADX INFO: renamed from: d */
    private int f21116d = 0;

    /* JADX INFO: renamed from: e */
    private boolean f21117e = true;

    /* JADX INFO: renamed from: f */
    private boolean f21118f = false;

    /* JADX INFO: renamed from: g */
    private final AbstractHandlerC7427b f21119g = new a("LNM");

    /* JADX INFO: renamed from: h */
    private final AbstractC4584a f21120h = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.d$a */
    public class a extends AbstractHandlerC7427b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4115);
            observe(4525);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (LogUtil.LOGGABLE) {
                String str = C4290d.f21111i;
                StringBuilder sb2 = new StringBuilder("msg.what =");
                sb2.append(message.what);
                sb2.append("-->");
                sb2.append(message.what - 4096);
                sb2.append("，msg.arg1 = ");
                sb2.append(message.arg1);
                sb2.append("，msg.arg2 = ");
                sb2.append(message.arg2);
                LogUtil.m37974e(str, sb2.toString());
            }
            int i10 = message.what;
            if (i10 != 4115) {
                if (i10 == 4525 && C4290d.this.f21114b != null) {
                    ArrayList<Bundle> arrayList = new ArrayList<>();
                    JNIGuidanceControl.getInstance().getRouteLinkData(arrayList);
                    C4290d.this.f21114b.onDataChange(arrayList);
                    return;
                }
                return;
            }
            if (message.arg1 == 3) {
                if (C4290d.this.f21115c != null) {
                    C4290d.this.f21115c.onSelectComplete();
                    C4290d.this.f21115c = null;
                }
                C7439b.m39159b(C4290d.this.f21119g);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.d$b */
    public class b extends Handler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Handler f21122a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Looper looper, Handler handler) {
            super(looper);
            this.f21122a = handler;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1000) {
                C7411b.m39083r().m39086a("4.0.25.1745", "0", String.valueOf(C4290d.this.m18935b()));
                if (this.f21122a != null) {
                    Message message2 = new Message();
                    message2.what = 1000;
                    this.f21122a.sendMessage(message2);
                    return;
                }
                return;
            }
            if (i10 != 1002) {
                if (i10 == 1003) {
                    LogUtil.out(C4290d.f21111i, "百度导航算路失败， ec=" + message.arg1);
                    C7411b.m39083r().m39087a("4.0.25.1745", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(C4290d.this.m18935b()), String.valueOf(message.arg1));
                    Handler handler = this.f21122a;
                    if (handler != null) {
                        Message messageObtainMessage = handler.obtainMessage(1003);
                        messageObtainMessage.arg1 = message.arg1;
                        messageObtainMessage.arg2 = message.arg2;
                        messageObtainMessage.obj = message.obj;
                        this.f21122a.sendMessage(messageObtainMessage);
                    }
                    C4290d.this.removeRequestByHandler(this);
                    return;
                }
                return;
            }
            C7411b.m39083r().m39086a("4.0.25.1745", "1", String.valueOf(C4290d.this.m18935b()));
            LogUtil.out(C4290d.f21111i, "百度导航算路成功");
            C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
            ArrayList<RoutePlanNode> arrayListM22519k = c4927f.m22519k();
            C7400m.m39004b().m39005a(c4927f.m22525q(), c4927f.m22524p());
            if (arrayListM22519k == null || arrayListM22519k.size() < 2) {
                Handler handler2 = this.f21122a;
                if (handler2 != null) {
                    Message messageObtainMessage2 = handler2.obtainMessage(1003);
                    messageObtainMessage2.arg1 = 5000;
                    this.f21122a.sendMessage(messageObtainMessage2);
                    return;
                }
                return;
            }
            if (this.f21122a != null) {
                Message message3 = new Message();
                message3.what = 1002;
                message3.obj = C4290d.this.m18930e();
                this.f21122a.sendMessage(message3);
            }
            C4289c.m18889f().m18902a(false, this.f21122a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.d$c */
    public class c extends AbstractC4584a {
        public c() {
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "AD-RP-Single";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            int i12;
            Handler handler;
            LogUtil.out(C4290d.f21111i, "onRoutePlan resultType=" + i10 + ", subType=" + i11);
            Message messageObtainMessage = null;
            if (c4587d == null || c4587d.m20449e() == null) {
                i12 = 0;
                handler = null;
            } else {
                int i13 = c4587d.m20449e().f21873f;
                i12 = c4587d.m20449e().f21875h;
                handler = c4587d.m20449e().f21884q != null ? c4587d.m20449e().f21884q : null;
                LogUtil.out(C4290d.f21111i, "ad.listener entry=" + i13 + ", outH=" + c4587d.m20449e().f21884q);
            }
            if (handler != null && c4587d != null) {
                messageObtainMessage = handler.obtainMessage();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("key_rp_request_id", c4587d.m20451g());
                messageObtainMessage.obj = bundle2;
            }
            if (i10 != 97) {
                if (i10 != 98) {
                    if (i10 == 1) {
                        if (i12 == 2 || messageObtainMessage == null) {
                            return;
                        }
                        messageObtainMessage.what = 1000;
                        messageObtainMessage.sendToTarget();
                        return;
                    }
                    if (i10 != 2) {
                        if (i10 != 3 && i10 != 4) {
                            return;
                        }
                    }
                }
                Bundle bundle3 = new Bundle();
                BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle3);
                if (i11 < 0 || messageObtainMessage == null) {
                    return;
                }
                messageObtainMessage.what = 1003;
                messageObtainMessage.arg1 = i11;
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("isCalcRouteByMrsl", c4587d != null ? C4290d.this.m18921a(c4587d.m20449e().f21885r) : false);
                messageObtainMessage.obj = bundle4;
                if (bundle3.containsKey("nErrorCode")) {
                    messageObtainMessage.arg2 = bundle3.getInt("nErrorCode");
                }
                if (bundle3.containsKey("usErrorMsg")) {
                    messageObtainMessage.obj = bundle3.getString("usErrorMsg");
                }
                messageObtainMessage.sendToTarget();
                return;
            }
            Bundle bundle5 = new Bundle();
            BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle5);
            if (bundle5.containsKey("enNaviType") && bundle5.getInt("enNaviType") == 2 && messageObtainMessage != null) {
                messageObtainMessage.what = 1003;
                messageObtainMessage.arg1 = 5400;
                messageObtainMessage.sendToTarget();
            } else if (messageObtainMessage != null) {
                messageObtainMessage.what = 1002;
                messageObtainMessage.sendToTarget();
            }
        }
    }

    private C4290d() {
    }

    /* JADX INFO: renamed from: d */
    public static C4290d m18929d() {
        if (f21112j == null) {
            synchronized (C4290d.class) {
                f21112j = new C4290d();
            }
        }
        return f21112j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public Bundle m18930e() {
        if (!C5098a.m23421a()) {
            LogUtil.out(f21111i, "initRouteInfo --> init is failed.");
            return null;
        }
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        JNIGuidanceControl.getInstance().getLocalRouteInfo(bundle2);
        if (bundle2.getInt("type") == 1) {
            String string = bundle2.getString("info");
            if (string != null && string.contains(">")) {
                int iIndexOf = string.indexOf(">");
                string = string.substring(iIndexOf + 1, string.indexOf("<", iIndexOf));
            }
            bundle.putString(BNaviCommonParams.BNRouteInfoKey.TRAFFIC_LIMIT_INFO, string);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public boolean m18934a(List<BNRoutePlanNode> list, int i10, Bundle bundle, Handler handler) {
        if (BNSettingManager.isTestEnvironment()) {
            if (BNSettingManager.grtTestEnvironmentUrl() != null) {
                try {
                    JNIGuidanceControl.getInstance().loadUrlAddrConfigParams("routeplan", BNSettingManager.grtTestEnvironmentUrl());
                    LogUtil.out(f21111i, "loadUrlAddrConfigParams 设置算路环境url：" + BNSettingManager.grtTestEnvironmentUrl());
                } catch (UnsatisfiedLinkError e10) {
                    EnumC7268i.OPEN_SDK.m38126f(f21111i, e10.getMessage());
                }
            } else {
                JNIGuidanceControl.getInstance().resetUrlAddrConfigParams("routeplan");
                LogUtil.out(f21111i, "loadUrlAddrConfigParams 未设置算路环境url");
            }
        }
        String str = f21111i;
        LogUtil.out(str, "routePlan() authSuccess=" + BNaviAuthManager.getInstance().isAuthSuccess());
        if (!BNaviAuthManager.getInstance().isAuthSuccess()) {
            return false;
        }
        C4585b c4585b = new C4585b();
        if (bundle == null || !bundle.containsKey(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE)) {
            c4585b.f21887t.putInt(VehicleConstant.PlateBundleKey.POWER_TYPE, BNSettingManager.getPowerTypeFromLocal());
        } else {
            int i11 = bundle.getInt(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE);
            if (i11 == 2) {
                if (!BNaviAuthManager.getInstance().hasMotorPermission()) {
                    LogUtil.out(str, "无摩托车使用权限，请先开通权限再使用摩托车算路功能");
                    if (handler != null) {
                        Message message = new Message();
                        message.what = 1003;
                        message.obj = "无摩托车使用权限，请先开通权限再使用摩托车算路功能";
                        handler.sendMessage(message);
                    }
                    return false;
                }
            } else if (i11 != 3) {
                c4585b.f21887t.putInt(VehicleConstant.PlateBundleKey.POWER_TYPE, BNSettingManager.getPowerTypeFromLocal());
            } else {
                if (!BNaviAuthManager.getInstance().hasTruckPermission()) {
                    LogUtil.out(str, "无货车使用权限，请先开通权限再使用货车算路功能");
                    if (handler != null) {
                        Message message2 = new Message();
                        message2.what = 1003;
                        message2.obj = "无货车使用权限，请先开通权限再使用货车算路功能";
                        handler.sendMessage(message2);
                    }
                    return false;
                }
                if (C5350b.m25536f().mo25531b().f26168q.equals("17") && !BNaviAuthManager.getInstance().hasRiskTruckPermission()) {
                    LogUtil.out(str, "无危化货车的高级使用权限，请先开通权限再使用危化货车算路功能");
                    if (handler != null) {
                        Message message3 = new Message();
                        message3.what = 1003;
                        message3.obj = "无危化货车的高级使用权限，请先开通权限再使用危化货车算路功能";
                        handler.sendMessage(message3);
                    }
                    return false;
                }
                c4585b.f21887t.putInt(VehicleConstant.PlateBundleKey.POWER_TYPE, C5350b.m25536f().mo25533c());
            }
        }
        if (bundle != null && bundle.containsKey(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE) && bundle.getInt(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE) == 1) {
            bundle.putInt("calc_route_sub_vehicle_type", 1);
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (bundle != null && bundle.containsKey(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE) && bundle.getInt(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE) == 1 && interfaceC4704lM21161k != null && !interfaceC4704lM21161k.mo19961U()) {
            bundle.putInt("calc_route_sub_vehicle_type", 0);
            bundle.putInt(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE, 0);
            LogUtil.out(str, "routePlan() --> 无新能源算路权限，已设为普通车辆");
        }
        if (list == null) {
            LogUtil.out(str, "routePlan() return for the origin nodes is null.");
            return false;
        }
        if (this.f21113a) {
            LogUtil.out(str, "Cruiser is running, please close it!");
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size() && list.get(i12) != null; i12++) {
            arrayList.add(m18936b(list.get(i12)));
        }
        if (arrayList.size() < 2) {
            LogUtil.out(f21111i, "routeplan() return for the nodes size < 2 or >5, size=" + arrayList.size());
            return false;
        }
        c4585b.f21868a = (RoutePlanNode) arrayList.get(0);
        if (arrayList.size() > 2) {
            c4585b.f21870c = new ArrayList();
            for (int i13 = 1; i13 < arrayList.size() - 1; i13++) {
                c4585b.f21870c.add((RoutePlanNode) arrayList.get(i13));
            }
        }
        c4585b.f21869b = (RoutePlanNode) arrayList.get(arrayList.size() - 1);
        c4585b.f21871d = i10;
        c4585b.f21873f = 103;
        m18920a(bundle, c4585b);
        if (bundle != null && bundle.containsKey(BNaviCommonParams.RoutePlanKey.ASSIGN_ROUTE)) {
            c4585b.f21873f = 60;
        } else if (m18921a(bundle)) {
            c4585b.f21873f = 105;
        } else if (bundle != null && bundle.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_IS_FUTURE) && bundle.getBoolean(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_IS_FUTURE)) {
            c4585b.f21873f = 43;
            bundle.putInt("future_trip_cal_type_tx", 0);
            bundle.putBoolean("is_new_future_trip_calc", true);
            BNMapController.getInstance().showLayer(35, false);
        }
        if (BNRouteGuider.getInstance().isNavigating() && !m18921a(bundle)) {
            c4585b.f21873f = 2;
        }
        if (!BNavigatorLogic.f33983z0 && bundle != null && bundle.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_IS_PART_ROUTE_PLAN) && bundle.getBoolean(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_IS_PART_ROUTE_PLAN)) {
            c4585b.f21874g = 1;
        } else {
            c4585b.f21874g = 0;
        }
        c4585b.f21875h = 0;
        c4585b.f21883p = this.f21120h;
        c4585b.f21884q = handler;
        c4585b.f21885r = bundle;
        if (bundle == null) {
            c4585b.f21885r = new Bundle();
        }
        c4585b.f21885r.putBoolean("extra_key_enter_routeguide", false);
        if (BNaviAuthManager.getInstance().hasDataInterventionPermission()) {
            String dataInterventionStrategyLabelByAk = BNCommSettingManager.getInstance().getDataInterventionStrategyLabelByAk(BNaviAuthManager.getInstance().getAk());
            if (!TextUtils.isEmpty(dataInterventionStrategyLabelByAk)) {
                c4585b.f21885r.putString("strategy_label", dataInterventionStrategyLabelByAk);
            }
        }
        LogUtil.out(f21111i, "calcRoute Param = " + c4585b.m20437o());
        C7411b.m39083r().m39086a("4.0.4.2", C7261e0.m38058g(), c4585b.m20437o());
        BNRoutePlaner.getInstance().m20484a(c4585b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public RoutePlanNode m18936b(BNRoutePlanNode bNRoutePlanNode) {
        if (bNRoutePlanNode == null) {
            return null;
        }
        RoutePlanNode routePlanNode = new RoutePlanNode(m18931a(bNRoutePlanNode), bNRoutePlanNode.getFrom(), bNRoutePlanNode.getName(), bNRoutePlanNode.getDescription(), bNRoutePlanNode.getNodePrefer());
        if (!TextUtils.isEmpty(bNRoutePlanNode.getId())) {
            routePlanNode.setUID(bNRoutePlanNode.getId());
            routePlanNode.setFrom(8);
            routePlanNode.setNodeType(0);
        }
        if (bNRoutePlanNode.getFrom() == 3) {
            routePlanNode.setNodeType(3);
        }
        routePlanNode.setBuildingID(bNRoutePlanNode.getBuildingId());
        routePlanNode.setFloorId(bNRoutePlanNode.getFloorId());
        return routePlanNode;
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public BNRoutePlanInfos getRoutePlanInfo() {
        C4815i.m21698b().m21701a("getRoutePlanInfo");
        return C4291e.m18943a(new BNRoutePlanInfos(), 0);
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public int getSelectRouteId() {
        C4815i.m21698b().m21701a("getSelectRouteId");
        if (!C5098a.m23421a()) {
            LogUtil.out(f21111i, "getSelectRouteId --> init is failed.");
            return -1;
        }
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        LogUtil.out(f21111i, "getSelectRouteId:" + selectRouteIdx);
        return selectRouteIdx;
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public void removeRequestByHandler(Handler handler) {
        BNRoutePlaner.getInstance().m20483a(handler);
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public boolean routePlan(List<BNRoutePlanNode> list, int i10, Bundle bundle, Handler handler) {
        C4815i.m21698b().m21701a("routePlan");
        m18932a();
        return m18934a(list, i10, bundle, new b(Looper.getMainLooper(), handler));
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public void selectRoute(int i10, IBNRoutePlanManager.SelectRouteListener selectRouteListener) {
        C4815i.m21698b().m21701a("selectRoute");
        this.f21115c = selectRouteListener;
        C7439b.m39156a(this.f21119g);
        String str = f21111i;
        LogUtil.out(str, "selectRoute:" + i10);
        LogUtil.out(str, "selectRoute:" + BNRoutePlaner.getInstance().m20362n(i10));
        BNMapController.getInstance().updateLayer(10);
        BNMapController.getInstance().clearLayer(23);
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public void setAvoidBlockedRoad(boolean z10) {
        C4815i.m21698b().m21701a("setAvoidBlockedRoad");
        BNRoutePlaner.getInstance().m20354b("dest_bind_strategy=" + (z10 ? 1 : 0));
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public void setRouteLinkDataListener(IBNRoutePlanManager.RouteLinkDataListener routeLinkDataListener) {
        C4815i.m21698b().m21701a("setRouteLinkDataListener");
        this.f21114b = routeLinkDataListener;
        AbstractHandlerC7427b abstractHandlerC7427b = this.f21119g;
        if (routeLinkDataListener != null) {
            C7439b.m39156a(abstractHandlerC7427b);
        } else {
            C7439b.m39159b(abstractHandlerC7427b);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public void setRoutePlanTime(Date date) {
        RoutePlanTime routePlanTime = new RoutePlanTime();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        routePlanTime.setYear(calendar.get(1));
        routePlanTime.setMonth(calendar.get(2) + 1);
        routePlanTime.setDay(calendar.get(5));
        routePlanTime.setHour(calendar.get(11));
        routePlanTime.setMinute(calendar.get(12));
        routePlanTime.setValid(true);
        RoutePlanTime routePlanTime2 = new RoutePlanTime();
        routePlanTime2.setValid(true);
        C7273k0.m38157g().m38159a(routePlanTime, new C18590d<>(routePlanTime, routePlanTime2));
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public void setViaPreferRoutePlanEnable(boolean z10) {
        C4815i.m21698b().m21701a("setViaPreferRoutePlanEnable");
        BNSettingManager.setViaPreferRoutePlanEnable(z10);
    }

    @Override // com.baidu.navisdk.adapter.IBNRoutePlanManager
    public BNRoutePlanInfos getRoutePlanInfo(int i10) {
        C4815i.m21698b().m21701a("getRoutePlanInfo");
        return C4291e.m18943a(new BNRoutePlanInfos(), i10);
    }

    /* JADX INFO: renamed from: b */
    private boolean m18925b(Bundle bundle) {
        return (bundle == null || !bundle.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID) || TextUtils.isEmpty(bundle.getString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID)) || !bundle.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_TYPE) || TextUtils.isEmpty(bundle.getString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_TYPE))) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public int m18935b() {
        if (BNRouteGuider.getInstance().hasTriggerStartLocationData()) {
            this.f21116d += 2;
        }
        return this.f21116d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.d$d */
    public class d extends AbstractC7333g {
        public d() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            C4290d.this.f21118f = false;
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("errno");
                if (iOptInt != 0) {
                    C7411b.m39083r().m39086a("4.0.20.1926", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(iOptInt));
                    return;
                }
                C7411b.m39083r().m39086a("4.0.20.1926", "1", "");
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                if (jSONObject2.has("strategy_label")) {
                    BNCommSettingManager.getInstance().saveDataInterventionStrategyLabelByAk(BNaviAuthManager.getInstance().getAk(), jSONObject2.optString("strategy_label"));
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C4290d.this.f21118f = false;
            C7411b.m39083r().m39086a("4.0.20.1926", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public GeoPoint m18931a(BNRoutePlanNode bNRoutePlanNode) {
        if (!C5098a.m23421a()) {
            LogUtil.out(f21111i, "getRoutePlanGeoPoint --> init is failed.");
            return null;
        }
        if (bNRoutePlanNode == null) {
            return null;
        }
        GeoPoint geoPoint = new GeoPoint();
        if (SDKInitializer.getCoordType().equals(CoordType.BD09LL)) {
            Bundle bundleBd09llToGcj02 = JNITools.Bd09llToGcj02(bNRoutePlanNode.getLongitude(), bNRoutePlanNode.getLatitude());
            int i10 = (int) (bundleBd09llToGcj02.getDouble("LLx") * 100000.0d);
            geoPoint.setLatitudeE6((int) (bundleBd09llToGcj02.getDouble("LLy") * 100000.0d));
            geoPoint.setLongitudeE6(i10);
            return geoPoint;
        }
        if (SDKInitializer.getCoordType().equals(CoordType.GCJ02)) {
            geoPoint.setLatitudeE6((int) (bNRoutePlanNode.getLatitude() * 100000.0d));
            geoPoint.setLongitudeE6((int) (bNRoutePlanNode.getLongitude() * 100000.0d));
        }
        return geoPoint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m18921a(Bundle bundle) {
        return (bundle == null || !bundle.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_MRSL) || TextUtils.isEmpty(bundle.getString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_MRSL)) || !bundle.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_SESSION_ID) || TextUtils.isEmpty(bundle.getString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_SESSION_ID))) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private void m18920a(Bundle bundle, C4585b c4585b) {
        this.f21116d = 0;
        if (m18925b(bundle)) {
            this.f21116d = 8;
        }
        if (!TextUtils.isEmpty(c4585b.f21869b.mUID)) {
            this.f21116d++;
        }
        if (bundle != null && bundle.containsKey(BNaviCommonParams.RoutePlanKey.ASSIGN_ROUTE)) {
            this.f21116d += 4;
        }
        BNRouteGuider.getInstance().resetTriggerStartLocationData();
    }

    /* JADX INFO: renamed from: a */
    public void m18933a(boolean z10) {
        this.f21113a = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m18932a() {
        String token = BNaviAuthManager.getInstance().getToken();
        String ak2 = BNaviAuthManager.getInstance().getAk();
        if (TextUtils.isEmpty(token) || TextUtils.isEmpty(ak2) || this.f21118f || !BNaviAuthManager.getInstance().hasDataInterventionPermission()) {
            return;
        }
        String dataInterventionStrategyLabelByAk = BNCommSettingManager.getInstance().getDataInterventionStrategyLabelByAk(ak2);
        if (this.f21117e || TextUtils.isEmpty(dataInterventionStrategyLabelByAk)) {
            this.f21117e = false;
            String strM38534b = C7326b.m38528d().m38534b("dataIntervention");
            HashMap<String, String> map = new HashMap<>();
            map.put("token", token);
            map.put(C11807bt.f67116x, AnalyticsConstants.SDK_TYPE);
            map.put("cuid", C7261e0.m38054e());
            map.put("sv", C7261e0.m38065k());
            this.f21118f = true;
            C7411b.m39083r().m39086a("4.0.20.1926", "0", "");
            C7328b.m38537a().mo18694b(strM38534b, map, new d(), null);
        }
    }
}
