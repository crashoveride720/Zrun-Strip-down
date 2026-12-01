package com.baidu.navisdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.adapter.IBNMiniMapViewManager;
import com.baidu.navisdk.adapter.impl.C4295i;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.MapItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.r */
/* JADX INFO: loaded from: classes2.dex */
public class C6410r {

    /* JADX INFO: renamed from: b */
    private static volatile C6410r f29550b;

    /* JADX INFO: renamed from: a */
    private final List<C4295i> f29551a = new ArrayList();

    private C6410r() {
    }

    /* JADX INFO: renamed from: a */
    private MapItem m31237a(String str) {
        double d10;
        double d11;
        LogUtil.m37974e("MiniMapControl", "convert2MapItem: jsonStr --> " + str);
        if (str == null) {
            return null;
        }
        MapItem mapItem = new MapItem();
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                if (jSONObject.has("dataset")) {
                    return m31238a(jSONObject);
                }
                if (!(jSONObject.has(MapItem.KEY_IS_MAP_ITEM) ? jSONObject.getBoolean(MapItem.KEY_IS_MAP_ITEM) : false)) {
                    return null;
                }
                if (jSONObject.has("in")) {
                    mapItem.mItemID = jSONObject.getInt("in");
                }
                if (jSONObject.has(MapItem.KEY_ITEM_SID)) {
                    mapItem.mItemSID = jSONObject.getString(MapItem.KEY_ITEM_SID);
                }
                if (jSONObject.has("ty")) {
                    mapItem.mItemType = jSONObject.getInt("ty");
                }
                if (jSONObject.has("ud")) {
                    mapItem.mUid = jSONObject.getString("ud");
                }
                if (jSONObject.has("tx")) {
                    mapItem.mTitle = jSONObject.getString("tx");
                }
                if (jSONObject.has(MapItem.KEY_BZID)) {
                    mapItem.mBzid = jSONObject.getInt(MapItem.KEY_BZID);
                }
                if (jSONObject.has(MapItem.KEY_CLICK_TAG)) {
                    mapItem.mClickTag = jSONObject.getInt(MapItem.KEY_CLICK_TAG);
                }
                if (jSONObject.has(MapItem.KEY_LONGITUDE) && jSONObject.has(MapItem.KEY_LATITUDE)) {
                    d10 = jSONObject.getDouble(MapItem.KEY_LONGITUDE);
                    d11 = jSONObject.getDouble(MapItem.KEY_LATITUDE);
                } else {
                    d10 = Double.MIN_VALUE;
                    d11 = Double.MIN_VALUE;
                }
                if (d11 != Double.MIN_VALUE && d10 != Double.MIN_VALUE) {
                    mapItem.mLatitudeMc = d11;
                    mapItem.mLongitudeMc = d10;
                    Bundle bundleM38261b = C7286r.m38261b((int) d10, (int) d11);
                    mapItem.mLatitude = bundleM38261b.getInt("LLy");
                    mapItem.mLongitude = bundleM38261b.getInt("LLx");
                }
                if (jSONObject.has(MapItem.KEY_CUR_ROUTE_INDEX)) {
                    mapItem.mCurRouteIdx = jSONObject.getInt(MapItem.KEY_CUR_ROUTE_INDEX);
                }
                if (jSONObject.has(MapItem.KEY_CLICK_TYPE)) {
                    mapItem.mClickType = jSONObject.getInt(MapItem.KEY_CLICK_TYPE);
                }
                if (jSONObject.has(MapItem.KEY_IS_EXPAND)) {
                    mapItem.mIsExpand = jSONObject.getBoolean(MapItem.KEY_IS_EXPAND);
                }
                if (jSONObject.has(MapItem.KEY_LABEL_CLICK_TYPE)) {
                    mapItem.mLabelClickType = jSONObject.getInt(MapItem.KEY_LABEL_CLICK_TYPE);
                }
                if (jSONObject.has(MapItem.KEY_JAM_INDEX)) {
                    mapItem.mJamIndex = jSONObject.getInt(MapItem.KEY_JAM_INDEX);
                }
                if (jSONObject.has(MapItem.KEY_CHAT_ID)) {
                    mapItem.chatId = jSONObject.getString(MapItem.KEY_CHAT_ID);
                }
                if (jSONObject.has(MapItem.KEY_CLICK_INFO)) {
                    mapItem.clickInfo = jSONObject.getJSONObject(MapItem.KEY_CLICK_INFO);
                }
                LogUtil.m37974e("MiniMapControl", "convert2MapItem: mapItem --> " + mapItem);
                return mapItem;
            } catch (JSONException e10) {
                e = e10;
                e.printStackTrace();
                return mapItem;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C6410r m31239c() {
        if (f29550b == null) {
            synchronized (C6410r.class) {
                try {
                    if (f29550b == null) {
                        f29550b = new C6410r();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f29550b;
    }

    /* JADX INFO: renamed from: b */
    public void m31243b() {
        Iterator<C4295i> it = this.f29551a.iterator();
        while (it.hasNext()) {
            it.next().m19034c();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m31244b(C4295i c4295i) {
        if (c4295i != null) {
            this.f29551a.remove(c4295i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31240a() {
        Iterator<C4295i> it = this.f29551a.iterator();
        while (it.hasNext()) {
            it.next().m19033b();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m31242a(String str, int i10, int i11, IBNMiniMapViewManager.IRouteClickedListener iRouteClickedListener) {
        int i12;
        MapItem mapItemM31237a = m31237a(str);
        if (mapItemM31237a == null) {
            return false;
        }
        int i13 = mapItemM31237a.mItemType;
        if (i13 != 10 && i13 != 13) {
            return false;
        }
        int iM31236a = m31236a(str, mapItemM31237a.mClickType);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MiniMapControl", "onMapItemClick: --> MAP_LAYER_TYPE_ROUTE_SPEC jsonStr: " + str + ", clickSource: " + iM31236a);
        }
        if (iM31236a != 3 || (i12 = mapItemM31237a.mItemID) < 0 || i12 > 3) {
            return true;
        }
        BNRoutePlaner.getInstance().m20362n(i12);
        if (iRouteClickedListener == null) {
            return true;
        }
        iRouteClickedListener.routeClicked(i12);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m31241a(C4295i c4295i) {
        if (c4295i != null) {
            this.f29551a.add(c4295i);
        }
    }

    /* JADX INFO: renamed from: a */
    private MapItem m31238a(JSONObject jSONObject) {
        Bundle bundleM21020b;
        MapItem mapItem = new MapItem();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONArray("dataset").getJSONObject(0);
            if (jSONObject2.has("ty")) {
                mapItem.mItemType = jSONObject2.getInt("ty");
            }
            if (jSONObject2.has("ud")) {
                mapItem.mUid = jSONObject2.getString("ud");
            }
            if (jSONObject2.has("tx")) {
                mapItem.mTitle = jSONObject2.getString("tx");
            }
            if (jSONObject2.has("geo") && (bundleM21020b = C4666b.m21020b(jSONObject2.getString("geo"))) != null) {
                mapItem.mLatitudeMc = bundleM21020b.getDouble("y");
                mapItem.mLongitudeMc = bundleM21020b.getDouble("x");
            }
            if (jSONObject2.has("indoorpoi")) {
                mapItem.mIsIndoorpoi = jSONObject2.getBoolean("indoorpoi");
            }
            if (jSONObject2.has("onlineType")) {
                mapItem.mOnlineType = jSONObject2.getInt("onlineType");
            }
            LogUtil.m37974e("MiniMapControl", "convert2MapItem: mapItem --> " + mapItem);
            return mapItem;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return mapItem;
        }
    }

    /* JADX INFO: renamed from: a */
    private int m31236a(String str, int i10) {
        int iOptInt;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MiniMapControl", "getRouteClickType: " + str + ", clickType: " + i10);
        }
        int i11 = i10 == 2 ? 5 : 3;
        if (!TextUtils.isEmpty(str)) {
            int iOptInt2 = 1;
            if (i10 == 1) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    iOptInt = jSONObject.has("routeClickType") ? jSONObject.optInt("routeClickType", 1) : 1;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                if (iOptInt == 2) {
                    return 1;
                }
                return i11;
            }
            if (i10 == 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    if (jSONObject2.has(MapItem.KEY_LABEL_CLICK_TYPE)) {
                        iOptInt2 = jSONObject2.optInt(MapItem.KEY_LABEL_CLICK_TYPE, 1);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (iOptInt2 == 2) {
                    return 2;
                }
                if (iOptInt2 == 3) {
                    return 6;
                }
                if (iOptInt2 == 4) {
                    return 7;
                }
                return i11;
            }
            if (i10 == 2) {
                return 5;
            }
        }
        return i11;
    }
}
