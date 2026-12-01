package com.baidu.navisdk.poisearch;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.poisearch.view.interfaces.InterfaceC5418a;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.poisearch.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5411b {
    /* JADX INFO: renamed from: a */
    public static boolean m26011a(Context context, ArrayList<String> arrayList, ArrayList<String> arrayList2, int i10, Handler handler, int i11) {
        C4919y c4919y;
        C5415a.m26041k().m26053d(i11);
        if (arrayList == null || arrayList.size() == 0 || TextUtils.isEmpty(arrayList.get(0))) {
            LogUtil.m37974e("BNPoiSearchProxy", "asyncRouteSearchPoiByType: Error --> Illegal Params");
            return false;
        }
        String[] strArr = {arrayList.get(0)};
        if (!C7259d0.m38034b(context)) {
            LogUtil.m37974e("BNPoiSearchProxy", "asyncRouteSearchPoiByType: Error --> Network Error");
            return false;
        }
        if (m26013b()) {
            LogUtil.m37974e("BNPoiSearchProxy", "asyncRouteSearchPoiByType: Error --> Offline poi search");
            return false;
        }
        C5415a.m26041k().f26410c = true;
        C5415a.m26041k().m26045a(arrayList.get(0));
        ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22473d().clear();
        if (TextUtils.equals(arrayList.get(0), "其它")) {
            String str = arrayList.get(0);
            if (arrayList2 != null) {
                str = arrayList2.get(0);
            }
            String str2 = str;
            C5415a.m26041k().m26049b((String) null);
            LogUtil.m37974e("BNPoiSearchProxy", "asyncRouteSearchPoiByType: --> type: " + str2);
            c4919y = new C4919y(str2, null, 1, 1000, i10, 1);
        } else if (arrayList2 == null || arrayList2.size() == 0 || TextUtils.isEmpty(arrayList2.get(0))) {
            C5415a.m26041k().m26049b((String) null);
            LogUtil.m37974e("BNPoiSearchProxy", "asyncRouteSearchPoiByType: --> type: " + strArr[0] + ", subType: null, poiCount: " + i10 + ", handler: " + handler);
            c4919y = new C4919y(strArr[0], null, 0, 1000, i10, 1);
        } else {
            LogUtil.m37974e("BNPoiSearchProxy", "subkey = " + arrayList2.get(0));
            C5415a.m26041k().m26049b(arrayList2.get(0));
            String[] strArr2 = {arrayList2.get(0)};
            LogUtil.m37974e("BNPoiSearchProxy", "asyncRouteSearchPoiByType: --> type: " + strArr[0] + ", subType: " + strArr2[0] + ", poiCount: " + i10 + ", handler: " + handler);
            c4919y = new C4919y(strArr[0], strArr2[0], 0, 1000, i10, 1);
        }
        return C5412c.m26020a(c4919y, 30000, handler);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m26013b() {
        return BNRoutePlaner.getInstance().m20332B();
    }

    /* JADX INFO: renamed from: c */
    public static void m26014c() {
        LogUtil.m37974e("BNPoiSearchProxy", "resetRouteSearchFromNavi");
        try {
            m26006a();
            C5416b.m26061p().m26079e(false);
            C5416b.m26061p().m26073b(false);
            C5415a.m26041k().f26410c = false;
            C5415a.m26041k().f26417j = null;
            C5415a.m26041k().m26044a((InterfaceC5418a) null);
            C5415a.m26041k().m26045a("");
            C5415a.m26041k().m26049b("");
            C5415a.m26041k().m26046a(false);
            C5415a.m26041k().m26055e(-1);
            C5412c.m26027b();
            C5412c.m26019a();
            BNMapController.getInstance().updateLayer(4);
            BNMapController.getInstance().clearLayer(4);
            BNMapController.getInstance().showLayer(4, false);
            BNMapController.getInstance().setRouteSearchStatus(false);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNPoiSearchProxy", "resetRouteSearch --> e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26010a(List<C4918x> list, int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNPoiSearchProxy", "updatePoiBkgLayer --> type = " + i10 + ", source = " + i11);
            enumC7268i.m38106a("BNPoiSearchProxy", "updatePoiBkgLayer", "searchPois", list);
        }
        BNMapController.getInstance().updateLayer(3);
        if (list == null) {
            LogUtil.m37974e("BNPoiSearchProxy", "updatePoiBkgLayer: --> Params Error");
            return;
        }
        C5412c.m26019a();
        C5412c.m26024a(list, i10, i11, -1);
        BNMapController.getInstance().updateLayer(4);
        BNMapController.getInstance().showLayer(4, true);
    }

    /* JADX INFO: renamed from: a */
    public static Rect m26005a(List<C4918x> list) {
        GeoPoint geoPoint;
        LogUtil.m37974e("BNPoiSearchProxy", "updateMapView searchPois size :" + list.size());
        int longitudeE6 = Integer.MAX_VALUE;
        int latitudeE6 = 0;
        int longitudeE7 = 0;
        int latitudeE7 = Integer.MAX_VALUE;
        for (C4918x c4918x : list) {
            if (c4918x != null && (geoPoint = c4918x.f23491k) != null && !m26012a(geoPoint)) {
                if (longitudeE6 > c4918x.f23491k.getLongitudeE6()) {
                    longitudeE6 = c4918x.f23491k.getLongitudeE6();
                }
                if (longitudeE7 < c4918x.f23491k.getLongitudeE6()) {
                    longitudeE7 = c4918x.f23491k.getLongitudeE6();
                }
                if (latitudeE6 < c4918x.f23491k.getLatitudeE6()) {
                    latitudeE6 = c4918x.f23491k.getLatitudeE6();
                }
                if (latitudeE7 > c4918x.f23491k.getLatitudeE6()) {
                    latitudeE7 = c4918x.f23491k.getLatitudeE6();
                }
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNPoiSearchProxy", "updateMapView --> left = " + longitudeE6 + ", top = " + latitudeE6 + ", right = " + longitudeE7 + ", bottom = " + latitudeE7);
        }
        Bundle bundleM38262c = C7286r.m38262c(longitudeE7, latitudeE7);
        Bundle bundleM38262c2 = C7286r.m38262c(longitudeE6, latitudeE6);
        return new Rect(bundleM38262c2.getInt("MCx"), bundleM38262c2.getInt("MCy"), bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy"));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m26012a(GeoPoint geoPoint) {
        if (geoPoint.isValid()) {
            return geoPoint.getLongitudeE6() == 0 && geoPoint.getLatitudeE6() == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m26009a(String str, List<C4918x> list) {
        if (LogUtil.LOGGABLE) {
            if (list == null) {
                LogUtil.m37974e("BNPoiSearchProxy", str + " --> searchPoiList is null!!!");
                return;
            }
            StringBuilder sb2 = new StringBuilder(str + " --> searchPoiList is ");
            for (C4918x c4918x : list) {
                sb2.append("\n        ");
                sb2.append(c4918x);
            }
            LogUtil.m37974e("BNPoiSearchProxy", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26007a(MapItem mapItem, InterfaceC5413d interfaceC5413d) {
        String str;
        if (mapItem != null && (str = mapItem.mUid) != null && interfaceC5413d != null) {
            m26008a(str, mapItem.mBundleParams, interfaceC5413d);
            return;
        }
        LogUtil.m37974e("BNPoiSearchProxy", "handleBkgClick: Error --> mapItem: " + mapItem + ", poiClickListener: " + interfaceC5413d);
    }

    /* JADX INFO: renamed from: a */
    public static void m26008a(String str, Bundle bundle, InterfaceC5413d interfaceC5413d) {
        C4919y c4919y;
        ArrayList<C4918x> arrayListM22436g;
        C4918x c4918x;
        GeoPoint geoPoint;
        if (str != null && interfaceC5413d != null) {
            int iM26015a = C5412c.m26015a(str);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNPoiSearchProxy", "handleBkgClick --> click poiIndex = " + iM26015a + ", last poiIndex = " + C5415a.m26041k().m26054e());
            }
            if (iM26015a >= 0) {
                boolean z10 = false;
                if (C5415a.m26041k().m26054e() > -1) {
                    if (C5415a.m26041k().m26054e() == iM26015a) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("BNPoiSearchProxy", "handleBkgClick --> click same index poi, return!!!");
                            return;
                        }
                        return;
                    } else {
                        BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
                        BNMapController.getInstance().updateLayer(4);
                        C5415a.m26041k().m26060j();
                    }
                }
                List<C4919y> listM22473d = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22473d();
                if (listM22473d == null || listM22473d.size() < 1 || (c4919y = listM22473d.get(0)) == null || (arrayListM22436g = c4919y.m22436g()) == null || iM26015a < 0 || iM26015a >= arrayListM22436g.size() || (geoPoint = (c4918x = arrayListM22436g.get(iM26015a)).f23491k) == null || !geoPoint.isValid()) {
                    return;
                }
                if (TextUtils.isEmpty(c4918x.f23487g)) {
                    LogUtil.m37974e("BNPoiSearchProxy", "handleBkgClick: return --> searchPoi mAddress is null");
                    return;
                }
                c4918x.f23502v = (bundle == null || !bundle.containsKey(MapParams.PoiSearchKey.KEY_BKG_CLICK_TYPE)) ? 0 : bundle.getInt(MapParams.PoiSearchKey.KEY_BKG_CLICK_TYPE);
                if (bundle != null && bundle.containsKey(MapParams.PoiSearchKey.KEY_BKG_ROUTE_VIA_FAST_LABEL)) {
                    z10 = bundle.getBoolean(MapParams.PoiSearchKey.KEY_BKG_ROUTE_VIA_FAST_LABEL);
                }
                c4918x.f23503w = z10;
                BNMapController.getInstance().focusItem(4, iM26015a, true);
                C5415a.m26041k().m26051c(iM26015a);
                interfaceC5413d.mo18808a(iM26015a, c4918x, true);
                return;
            }
            return;
        }
        LogUtil.m37974e("BNPoiSearchProxy", "handleBkgClick: Error --> uid: " + str + ", extraData: " + bundle + ", poiClickListener: " + interfaceC5413d);
    }

    /* JADX INFO: renamed from: a */
    public static void m26006a() {
        LogUtil.m37974e("BNPoiSearchProxy", "clearBkgFocusState: getLastBkgItemId --> " + C5415a.m26041k().m26054e());
        if (C5415a.m26041k().m26054e() > -1) {
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            BNMapController.getInstance().updateLayer(4);
            C5415a.m26041k().m26060j();
        }
    }
}
