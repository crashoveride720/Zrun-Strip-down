package com.baidu.baidunavis.maplayer;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.OverlayItem;
import com.baidu.platform.comapi.map.PoiDynamicMapOverlay;
import com.baidu.platform.comapi.map.TruckDynamicOverlay;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.baidunavis.maplayer.e */
/* JADX INFO: loaded from: classes.dex */
public class C3588e {

    /* JADX INFO: renamed from: a */
    private C3584a f16464a;

    /* JADX INFO: renamed from: b */
    private BMItemizedOverlay f16465b;

    /* JADX INFO: renamed from: c */
    private BMItemizedOverlay f16466c;

    /* JADX INFO: renamed from: d */
    private BMItemizedOverlay f16467d;

    /* JADX INFO: renamed from: e */
    private BMItemizedOverlay f16468e;

    /* JADX INFO: renamed from: f */
    private final c f16469f;

    /* JADX INFO: renamed from: com.baidu.baidunavis.maplayer.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C3588e f16470a = new C3588e();
    }

    /* JADX INFO: renamed from: com.baidu.baidunavis.maplayer.e$c */
    public class c extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        boolean f16471a;

        /* JADX INFO: renamed from: b */
        String f16472b;

        public c(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C3588e.this.m15556a(this.f16471a, this.f16472b);
        }
    }

    private C3588e() {
        this.f16469f = new c("lpofr");
        m15546l();
    }

    /* JADX INFO: renamed from: k */
    public static C3588e m15545k() {
        return b.f16470a;
    }

    /* JADX INFO: renamed from: l */
    private void m15546l() {
        this.f16464a = C3584a.m15515h();
        if (ScreenUtil.getInstance().getWidthPixels() > 10) {
            ScreenUtil.getInstance().getWidthPixels();
        }
        if (ScreenUtil.getInstance().getHeightPixels() > 10) {
            ScreenUtil.getInstance().getHeightPixels();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public synchronized void m15551a(Drawable drawable, ArrayList<C3587d> arrayList, InterfaceC3592i interfaceC3592i, boolean z10) {
        OverlayItem next;
        C3587d next2;
        try {
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("showRouteNearbySearchOverlay --> items.size = ");
                sb2.append(arrayList == null ? "null" : Integer.valueOf(arrayList.size()));
                sb2.append(", isFromGeo = ");
                sb2.append(z10);
                LogUtil.m37974e("DrawRouteUtil", sb2.toString());
                LogUtil.printList("BNMapLayerUtils", "showRouteNearbySearchOverlay", "items", arrayList);
            }
            if (this.f16466c == null) {
                this.f16466c = new BMItemizedOverlay(drawable);
            }
            if (!this.f16464a.m15526c().contains(this.f16466c)) {
                this.f16464a.m15523a(this.f16466c);
            }
            this.f16466c.setOnTapListener(interfaceC3592i);
            ArrayList<OverlayItem> allItem = this.f16466c.getAllItem();
            ArrayList arrayList2 = new ArrayList(allItem);
            if (allItem != null && !allItem.isEmpty()) {
                Iterator<OverlayItem> it = allItem.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (!TextUtils.isEmpty(next.getTitle()) && !TextUtils.equals(next.getTitle(), "poiPt") && !TextUtils.equals(next.getTitle(), "throughNode")) {
                        if (!LogUtil.LOGGABLE) {
                            break;
                        }
                        LogUtil.m37974e("DrawRouteUtil", "showRouteNearbySearchOverlay --> oldItem.title = " + next.getTitle() + ", oldItem.point = " + next.getPoint());
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
            ArrayList arrayList3 = new ArrayList();
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<C3587d> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C3587d next3 = it2.next();
                    if (next3 != null && TextUtils.equals(next3.m15540b(), "throughNode")) {
                        arrayList3.add(next3);
                        it2.remove();
                    }
                }
                Iterator<C3587d> it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    if (!TextUtils.isEmpty(next2.getTitle()) && !TextUtils.equals(next2.getTitle(), "poiPt")) {
                        LogUtil.m37974e("DrawRouteUtil", "showRouteNearbySearchOverlay --> newItem.title = " + next2.getTitle() + ", newItem.point = " + next2.getPoint());
                        break;
                    }
                }
            } else {
                next2 = null;
                break;
            }
            if (!arrayList3.isEmpty()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printList("BNMapLayerUtils", "showRouteNearbySearchOverlay", "throughNodeItems", arrayList3);
                }
                this.f16466c.addItem(arrayList3);
            }
            if (next == null) {
                LogUtil.m37974e("DrawRouteUtil", "showRouteNearbySearchOverlay --> 以前没有popup, 直接添加");
                m15542a(arrayList, 300);
                this.f16466c.addItem(arrayList);
            } else {
                if (next2 == null || (C7286r.m38254a(next.getPoint().getLongitude(), next.getPoint().getLatitude(), next2.getPoint().getLongitude(), next2.getPoint().getLatitude()) >= 50.0d && !z10)) {
                    LogUtil.m37974e("DrawRouteUtil", "showRouteNearbySearchOverlay --> 以前有popup，坐标不一样，那么老的缩小消失，新的长出来");
                    if (next2 != null) {
                        LogUtil.m37974e("DrawRouteUtil", "showRouteNearbySearchOverlay --> getDistanceByMc = " + C7286r.m38254a(next.getPoint().getLongitude(), next.getPoint().getLatitude(), next2.getPoint().getLongitude(), next2.getPoint().getLatitude()));
                    }
                    m15543a((ArrayList<C3587d>) allItem, 300, 300);
                    m15542a(arrayList, 300);
                    this.f16466c.updateItem(allItem);
                    this.f16466c.addItem(arrayList);
                    this.f16464a.m15525b(this.f16466c);
                    if (!arrayList2.isEmpty()) {
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            allItem.remove((OverlayItem) it4.next());
                        }
                    }
                    return;
                }
                LogUtil.m37974e("DrawRouteUtil", "showRouteNearbySearchOverlay --> 以前有popup，坐标是一样的，那么更新老的内容");
                LogUtil.m37974e("DrawRouteUtil", "showRouteNearbySearchOverlay --> getDistanceByMc = " + C7286r.m38254a(next.getPoint().getLongitude(), next.getPoint().getLatitude(), next2.getPoint().getLongitude(), next2.getPoint().getLatitude()));
                if (!allItem.isEmpty()) {
                    for (OverlayItem overlayItem : allItem) {
                        overlayItem.setAnimate(null);
                        overlayItem.setDelay(null);
                    }
                    next.setMarker(next2.getMarker());
                    next.setTitle(next2.getTitle());
                    next.setClickRect(next2.getClickRect());
                }
                this.f16466c.updateItem(allItem);
            }
            this.f16464a.m15525b(this.f16466c);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m15558b() {
        C3584a c3584a = this.f16464a;
        if (c3584a == null || c3584a.m15517a() == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapLayerUtils", "getIndoorId null" + this.f16464a + ", return!");
            }
            return null;
        }
        if (this.f16464a.m15517a().getFocusedBaseIndoorMapInfo() == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapLayerUtils", "getIndoorId getFocusedBaseIndoorMapInfo is null");
            }
            return null;
        }
        String buildingId = this.f16464a.m15517a().getFocusedBaseIndoorMapInfo().getBuildingId();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapLayerUtils", "getIndoorId from Engine=" + buildingId);
        }
        return buildingId;
    }

    /* JADX INFO: renamed from: c */
    public int m15561c() {
        C3584a c3584a = this.f16464a;
        if (c3584a == null) {
            return 0;
        }
        return (int) c3584a.m15530f();
    }

    /* JADX INFO: renamed from: d */
    public double m15562d() {
        if (this.f16464a != null) {
            return MapController.getScaleDis(m15561c());
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: e */
    public void m15563e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapLayerUtils", "hideDestPanoramaBubbleOverlay: ");
        }
        if (!m15566h()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapLayerUtils", "hideDestPanoramaBubbleOverlay not showing");
                return;
            }
            return;
        }
        BMItemizedOverlay bMItemizedOverlay = this.f16468e;
        if (bMItemizedOverlay != null) {
            bMItemizedOverlay.setOnTapListener(null);
            this.f16468e.hide();
            this.f16468e.removeAll();
            this.f16464a.m15527c(this.f16468e);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m15564f() {
        BMItemizedOverlay bMItemizedOverlay;
        boolean zM15567i = m15567i();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapLayerUtils", "hideLongDistanceOverlay --> isLongDistanceOverlayShowing = " + zM15567i);
        }
        if (zM15567i && (bMItemizedOverlay = this.f16465b) != null) {
            bMItemizedOverlay.setOnTapListener(null);
            this.f16465b.hide();
            this.f16465b.removeAll();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m15565g() {
        BMItemizedOverlay bMItemizedOverlay = this.f16466c;
        if (bMItemizedOverlay != null) {
            bMItemizedOverlay.hide();
            this.f16466c.removeAll();
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m15566h() {
        BMItemizedOverlay bMItemizedOverlay = this.f16468e;
        if (bMItemizedOverlay != null) {
            return bMItemizedOverlay.isShowing();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public boolean m15567i() {
        BMItemizedOverlay bMItemizedOverlay = this.f16465b;
        if (bMItemizedOverlay != null) {
            return bMItemizedOverlay.isShowing();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public void m15568j() {
        PoiDynamicMapOverlay overlay = C3584a.m15515h().m15524b().getOverlay(PoiDynamicMapOverlay.class);
        if (overlay != null) {
            overlay.setFocus(0, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m15559b(C3587d c3587d, InterfaceC3592i interfaceC3592i) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapLayerUtils", "showRoutePanoramaOverlay=" + c3587d);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3587d);
        if (this.f16467d == null) {
            this.f16467d = new BMItemizedOverlay();
        }
        this.f16467d.setOnTapListener(interfaceC3592i);
        if (!this.f16464a.m15526c().contains(this.f16467d)) {
            this.f16464a.m15523a(this.f16467d);
        }
        this.f16467d.removeAll();
        this.f16467d.addItem(arrayList);
        this.f16464a.m15525b(this.f16467d);
    }

    /* JADX INFO: renamed from: b */
    public void m15560b(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapLayerUtils", "showOpgridLayer show = " + z10);
        }
        C3584a c3584a = this.f16464a;
        if (c3584a != null && c3584a.m15517a() != null) {
            this.f16464a.m15517a().getBaseMap().ShowLayers(this.f16464a.m15517a().getBaseMap().getLayerIDByTag("opgrid"), z10);
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapLayerUtils", "showOpgridLayer null" + this.f16464a + ", return!");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c A[Catch: Exception -> 0x0045, TRY_LEAVE, TryCatch #0 {Exception -> 0x0045, blocks: (B:12:0x0036, B:19:0x0048, B:21:0x004c), top: B:29:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x004c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m15554a(ArrayList<C3590g> arrayList, InterfaceC3592i interfaceC3592i, boolean z10) {
        boolean z11;
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("BNMapLayerUtils", "showLongDistanceOverlay", "itemList", arrayList);
        }
        if (this.f16465b == null) {
            this.f16465b = new C3589f();
        }
        this.f16465b.setOnTapListener(interfaceC3592i);
        if (!this.f16464a.m15526c().contains(this.f16465b)) {
            this.f16464a.m15523a(this.f16465b);
        }
        if (!z10) {
            try {
                z11 = m15544a((ArrayList<C3590g>) this.f16465b.getAllItem(), arrayList);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNMapLayerUtils", "showLongDistanceOverlay --> isDataChanged = " + z11);
                }
                if (!z11) {
                    return;
                }
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNMapLayerUtils", "showLongDistanceOverlay --> e = " + e10);
                }
            }
        } else {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapLayerUtils", "showLongDistanceOverlay --> isDataChanged = " + z11);
            }
            if (!z11) {
                return;
            }
        }
        this.f16465b.removeAll();
        this.f16465b.addItem(arrayList);
        this.f16464a.m15525b(this.f16465b);
    }

    /* JADX INFO: renamed from: a */
    private boolean m15544a(ArrayList<C3590g> arrayList, ArrayList<C3590g> arrayList2) {
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("BNMapLayerUtils", "isDataChanged", "oldItemList", arrayList);
            LogUtil.printList("BNMapLayerUtils", "isDataChanged", "newItemList", arrayList2);
        }
        if (arrayList == null && arrayList2 == null) {
            return false;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() != arrayList2.size()) {
            return true;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C3590g c3590g = arrayList.get(i10);
            C3590g c3590g2 = arrayList2.get(i10);
            if ((c3590g != null && c3590g2 == null) || (c3590g == null && c3590g2 != null)) {
                return true;
            }
            if (c3590g != null) {
                if (c3590g.m15573d() != c3590g2.m15573d()) {
                    return true;
                }
                if (c3590g.m15572c() != null) {
                    if (!c3590g.m15572c().equals(c3590g2.m15572c())) {
                        return true;
                    }
                } else if (c3590g2.m15572c() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C3587d m15547a(int i10) {
        BMItemizedOverlay bMItemizedOverlay = this.f16465b;
        if (bMItemizedOverlay == null) {
            return null;
        }
        return (C3587d) bMItemizedOverlay.getItem(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m15553a(ArrayList<C3590g> arrayList, InterfaceC3592i interfaceC3592i) {
        m15554a(arrayList, interfaceC3592i, true);
    }

    /* JADX INFO: renamed from: a */
    private void m15542a(ArrayList<C3587d> arrayList, int i10) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        LogUtil.m37974e("DrawRouteUtil", "setGrowthAnimForItem --> execute growth animate");
        for (C3587d c3587d : arrayList) {
            c3587d.setAnimateEffect(OverlayItem.AnimEffect.GROWTH_FADE_IN);
            c3587d.setAnimateStartSize(0, 0);
            c3587d.setAnimateDuration(i10);
            c3587d.setDelay(null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15543a(ArrayList<C3587d> arrayList, int i10, int i11) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        LogUtil.m37974e("DrawRouteUtil", "setShrinkAnimForItem --> execute shrink animate");
        for (C3587d c3587d : arrayList) {
            c3587d.setAnimateEffect(OverlayItem.AnimEffect.SHRINK_FADE_OUT);
            c3587d.setAnimateEndSize(0, 0);
            c3587d.setAnimateDuration(i10);
            if (i11 > 0) {
                Bundle bundle = new Bundle();
                bundle.putInt("delay_type", 2);
                bundle.putInt("delay_time", i11);
                c3587d.setDelay(bundle);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C7505c m15548a(int i10, int i11) {
        AppBaseMap baseMap;
        String strScrPtToGeoPoint;
        C3584a c3584a = this.f16464a;
        if (c3584a != null && c3584a.m15517a() != null && (baseMap = this.f16464a.m15517a().getBaseMap()) != null && (strScrPtToGeoPoint = baseMap.ScrPtToGeoPoint(i10, i11)) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strScrPtToGeoPoint);
                return new C7505c(jSONObject.getDouble("geox"), jSONObject.getDouble("geoy"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C7505c m15549a(C7505c c7505c) {
        AppBaseMap baseMap;
        String strGeoPtToScrPoint;
        C7505c c7505c2 = new C7505c(0.0d, 0.0d);
        C3584a c3584a = this.f16464a;
        if (c3584a != null && c3584a.m15517a() != null && (baseMap = this.f16464a.m15517a().getBaseMap()) != null && (strGeoPtToScrPoint = baseMap.GeoPtToScrPoint(c7505c.m39801c(), c7505c.m39802d())) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strGeoPtToScrPoint);
                c7505c2.m39796a(jSONObject.getInt("scrx"));
                c7505c2.m39800b(jSONObject.getInt("scry"));
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNMapLayerUtils", "toPixels,mcPoint:" + c7505c + ",pixelPoint:" + c7505c2);
                    return c7505c2;
                }
            } catch (JSONException e10) {
                LogUtil.m37974e("metersToEquatorPixels", "e = " + e10);
            }
        }
        return c7505c2;
    }

    /* JADX INFO: renamed from: a */
    public void m15556a(boolean z10, String str) {
        C7424a.m39130a(this.f16469f);
        TruckDynamicOverlay overlay = C3584a.m15515h().m15524b().getOverlay(TruckDynamicOverlay.class);
        if (overlay != null) {
            overlay.setFocus(0, z10, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15550a() {
        BMItemizedOverlay bMItemizedOverlay = this.f16467d;
        if (bMItemizedOverlay == null || !bMItemizedOverlay.isShowing()) {
            return;
        }
        this.f16467d.hide();
        this.f16467d.removeAll();
    }

    /* JADX INFO: renamed from: a */
    public void m15552a(C3587d c3587d, InterfaceC3592i interfaceC3592i) {
        ArrayList<OverlayItem> allItem;
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNMapLayerUtils", "showDestPanoramaBubbleOverlay --> item = " + c3587d);
        }
        if (this.f16468e == null) {
            this.f16468e = new BMItemizedOverlay();
        }
        this.f16468e.setOnTapListener(interfaceC3592i);
        if (!this.f16464a.m15526c().contains(this.f16468e)) {
            this.f16464a.m15523a(this.f16468e);
        }
        if (m15566h() && (allItem = this.f16468e.getAllItem()) != null && allItem.size() == 1) {
            OverlayItem overlayItem = allItem.get(0);
            if (overlayItem instanceof C3587d) {
                Object objM15534a = ((C3587d) overlayItem).m15534a("panorama_info");
                Object objM15534a2 = c3587d.m15534a("panorama_info");
                if (objM15534a != null && objM15534a.equals(objM15534a2)) {
                    return;
                }
            }
        }
        this.f16468e.removeAll();
        this.f16468e.addItem(c3587d);
        this.f16464a.m15525b(this.f16468e);
    }

    /* JADX INFO: renamed from: a */
    public void m15555a(boolean z10) {
        C3584a c3584a = this.f16464a;
        if (c3584a == null || c3584a.m15517a() == null) {
            return;
        }
        this.f16464a.m15517a().showBaseIndoorMap(z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m15557a(String str, String str2) {
        C3584a c3584a = this.f16464a;
        if (c3584a != null && c3584a.m15517a() != null) {
            boolean zSwitchBaseIndoorMapFloor = this.f16464a.m15517a().switchBaseIndoorMapFloor(str, str2);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapLayerUtils", "switchIndoorMapFloor->result=" + zSwitchBaseIndoorMapFloor);
            }
            return zSwitchBaseIndoorMapFloor;
        }
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e("BNMapLayerUtils", "switchIndoorMapFloor->mMapView=" + this.f16464a + ", return!");
        return false;
    }
}
