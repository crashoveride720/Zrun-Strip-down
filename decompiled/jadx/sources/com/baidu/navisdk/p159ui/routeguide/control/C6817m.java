package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.destrec.C4888d;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.C6775a;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.AbstractC7079a;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.m */
/* JADX INFO: loaded from: classes3.dex */
public class C6817m implements InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private AbstractC7079a f32343a;

    /* JADX INFO: renamed from: b */
    private int f32344b;

    /* JADX INFO: renamed from: c */
    private int f32345c = 30000;

    /* JADX INFO: renamed from: d */
    private boolean f32346d = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.m$a */
    public class a extends AbstractC7079a {
        public a(C6817m c6817m, long j10) {
            super(j10);
        }

        @Override // com.baidu.navisdk.p159ui.util.AbstractC7079a
        public void onFinish() {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m34681d() {
        C4893i c4893iM26076d = C5416b.m26061p().m26076d();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "onConfigurationChangedWhenDestRecParkPointShow --> destRecPoi = " + c4893iM26076d);
        }
        if (c4893iM26076d == null) {
            return;
        }
        C5416b.m26061p().m26064a(c4893iM26076d);
        C6828x.m34987a().m35226a(this.f32344b, false);
        BNMapController.getDynamicOverlay().zoomBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER, 3, new String[]{c4893iM26076d.m22329o()}, new int[]{1, 4});
        BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER, c4893iM26076d.m22329o());
        BNMapController.getInstance().resetRouteDetailIndex();
    }

    /* JADX INFO: renamed from: e */
    private void m34683e() {
        C4878b c4878bM26074c = C5416b.m26061p().m26074c();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "onConfigurationChangedWhenNePointShow --> info = " + c4878bM26074c);
        }
        if (c4878bM26074c == null || TextUtils.isEmpty(c4878bM26074c.m22098l()) || c4878bM26074c.m22094h() == null) {
            return;
        }
        BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, c4878bM26074c.m22104r());
        BNMapController.getDynamicOverlay().zoomBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, 3, new String[]{c4878bM26074c.m22104r()}, new int[]{1});
        BNMapController.getInstance().resetRouteDetailIndex();
    }

    /* JADX INFO: renamed from: f */
    private void m34686f(Bundle bundle) {
        C5416b.m26061p().m26064a((C4893i) null);
        C6828x.m34987a().m35183N();
        BNMapController.getDynamicOverlay().cancelZoom(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        BNMapController.getInstance().resetRouteDetailIndex();
    }

    /* JADX INFO: renamed from: g */
    private void m34687g(Bundle bundle) {
        C5416b.m26061p().m26068a((GeoPoint) null);
        C5416b.m26061p().m26063a((C4878b) null);
        C6828x.m34987a().m35171J();
        BNMapController.getDynamicOverlay().cancelZoom(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
    }

    /* JADX INFO: renamed from: h */
    private void m34688h(Bundle bundle) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGParkingLotListComponent").m19123a(2).m19124a(bundle).m19126a();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m34689i(Bundle bundle) {
        Serializable serializable = bundle.getSerializable("service_area_info");
        if (serializable instanceof C5249e) {
            C5249e c5249e = (C5249e) serializable;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicLayerStateController", "ROUTE_AROUND_NE_CS_BUBBLE --> info = " + c5249e);
            }
            if (TextUtils.isEmpty(c5249e.m24880j()) || c5249e.m24882l() == null) {
                return;
            }
            C5119a c5119a = new C5119a();
            c5119a.mName = c5249e.m24880j();
            c5119a.mGeoPoint = c5249e.m24882l();
            c5119a.mUID = c5249e.m24881k();
            if (EnumC5120b.INSTANCE.m23678d(c5119a)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDynamicLayerStateController", "handleBkgClick return isViaPoint");
                    return;
                }
                return;
            }
            C5416b.m26061p().m26068a(c5119a.mGeoPoint);
            C5416b.m26061p().m26067a(c5249e);
            GeoPoint geoPointM24882l = c5249e.m24882l();
            Bundle bundleM38262c = C7286r.m38262c(geoPointM24882l.getLongitudeE6(), geoPointM24882l.getLatitudeE6());
            C4873b c4873bM22037a = new C4873b().m22042b(1528).m22037a(new C7505c(bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy")));
            c4873bM22037a.m22038a(c5249e.m24881k());
            ArrayList arrayList = new ArrayList();
            arrayList.add(c4873bM22037a);
            C6828x.m34987a().m35250b(this.f32344b, false);
            BNMapController.getDynamicOverlay().setDataSet(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA, (List<C4873b>) arrayList);
            BNMapController.getDynamicOverlay().showAll(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA);
            BNMapController.getDynamicOverlay().zoomBySid(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA, 1, new String[]{c5249e.m24881k()}, new int[]{1});
            BNMapController.getInstance().resetRouteDetailIndex();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m34690j(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "showChargeStationListView: " + bundle);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGChargeStationListComponent").m19123a(1).m19124a(bundle).m19126a();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m34691k(Bundle bundle) {
        C4893i next;
        C5476q c5476q;
        C5863a value;
        C4888d c4888dM28557a;
        String string = bundle.getString("dest_rec_park_uid");
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null && (c5476q = (C5476q) c5978bM34245v.m25968b(C5476q.class)) != null && (value = c5476q.m26581g().getValue()) != null && (c4888dM28557a = value.m28557a()) != null) {
            Iterator<C4893i> it = c4888dM28557a.m22278b().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!TextUtils.equals(string, next.m22329o()));
        } else {
            next = null;
            break;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "showDestRecParkPointView --> destRecPoi = " + next);
        }
        if (next == null) {
            return;
        }
        C5416b.m26061p().m26064a(next);
        C6828x.m34987a().m35263c(this.f32344b, false);
        BNMapController.getDynamicOverlay().zoomBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER, 3, new String[]{next.m22329o()}, new int[]{4});
        BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER, next.m22329o());
        BNMapController.getInstance().resetRouteDetailIndex();
    }

    /* JADX INFO: renamed from: l */
    private void m34692l(Bundle bundle) {
        Serializable serializable = bundle.getSerializable("charge_station_info");
        if (serializable instanceof C4878b) {
            C4878b c4878b = (C4878b) serializable;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicLayerStateController", "ROUTE_AROUND_NE_CS_BUBBLE --> info = " + c4878b);
            }
            if (TextUtils.isEmpty(c4878b.m22098l()) || c4878b.m22094h() == null) {
                return;
            }
            C5119a c5119a = new C5119a();
            c5119a.mName = c4878b.m22098l();
            c5119a.mGeoPoint = c4878b.m22094h();
            c5119a.mUID = c4878b.m22104r();
            if (EnumC5120b.INSTANCE.m23678d(c5119a)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDynamicLayerStateController", "handleBkgClick return isViaPoint");
                }
            } else {
                C5416b.m26061p().m26068a(c5119a.mGeoPoint);
                C5416b.m26061p().m26063a(c4878b);
                C6828x.m34987a().m35226a(this.f32344b, false);
                BNMapController.getDynamicOverlay().zoomBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, 3, new String[]{c4878b.m22104r()}, new int[]{1});
                BNMapController.getInstance().resetRouteDetailIndex();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m34693m(Bundle bundle) {
        C6822r.m34746h().m34751a(bundle.getInt("id"), bundle.getBoolean("isOtherResult"));
        if (C4820j.m21710e()) {
            C6823s.m34780f0().m34823T();
        } else {
            C6823s.m34780f0().m34824U();
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10004).m19126a();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m34694n(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "showParkRecListView: " + bundle);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGParkingLotListComponent").m19123a(1).m19124a(bundle).m19126a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX INFO: renamed from: a */
    public void m34699a(String str, int i10) {
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "handlerClickParkingRecBubble: uid = " + str + ", clickTag = " + i10);
        }
        if (C6815k.m34664g().m34672c(ARPMessageType.MSG_TYPE_MUSIC_RESET_RES)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicLayerStateController", "handlerClickParkingRecBubble: is show dest recommend card, return!");
                return;
            }
            return;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null) {
            z10 = false;
        } else {
            C4330h c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGParkingLotListComponent").m19123a(8).m19132b("uid", str).m19126a();
            boolean z11 = c4330hM19126a != null && c4330hM19126a.m19165b("ret");
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicLayerStateController", "handlerClickParkingRecBubble: isPoiInParkingList = " + z11);
            }
            if (!z11) {
                return;
            }
            if (i10 == 1) {
                c5978bM34245v.m20786j().m19141e("RGParkingLotListComponent").m19123a(10).m19124a((Object) str).m19131b((Object) null).m19126a();
                C7411b.m39083r().mo21702a("38.0.21.1465", "1");
                return;
            } else {
                C4330h c4330hM19126a2 = c5978bM34245v.m20786j().m19141e("RGParkingLotListComponent").m19123a(3).m19126a();
                if (c4330hM19126a2 == null || !c4330hM19126a2.m19165b("resultA")) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "handlerClickParkingRecBubble: isShowList = " + z10);
        }
        Bundle bundle = new Bundle();
        bundle.putString("uid", str);
        bundle.putBoolean("show_by_click", true);
        bundle.putInt("key_type_show_views", 9);
        if (z10) {
            m34703c(bundle);
        } else {
            boolean zM37582a = C7050b.m37582a("parkingRec", false);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicLayerStateController", "handleOnClick : exitHDNavi:" + zM37582a);
            }
            if (!zM37582a && C6938i.m36542u().m36568l()) {
                C6784b.m34169g0().m34249z();
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            }
            if (RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.BrowseMap)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
        }
        C7411b.m39083r().mo21702a("38.0.21.1465", "0");
    }

    /* JADX INFO: renamed from: b */
    public void m34702b(Bundle bundle) {
        int i10 = this.f32344b;
        if (i10 == 3 || i10 == 4) {
            m34683e();
        } else {
            if (i10 != 10) {
                return;
            }
            m34681d();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34703c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.f32345c = bundle.getInt("key_auto_exit_time", 30000);
        this.f32344b = bundle.getInt("key_type_show_views", 0);
        boolean z10 = bundle.getBoolean("key_type_need_auto_exit", false);
        this.f32346d = z10;
        if (z10) {
            m34685f();
        } else {
            m34679b();
        }
        switch (this.f32344b) {
            case 3:
            case 4:
                m34685f();
                m34692l(bundle);
                break;
            case 5:
                m34685f();
                m34689i(bundle);
                break;
            case 6:
                m34690j(bundle);
                break;
            case 7:
                C6775a.m34123c().m34126a(bundle);
                break;
            case 8:
                m34685f();
                m34693m(bundle);
                break;
            case 9:
                m34679b();
                m34694n(bundle);
                break;
            case 10:
                m34685f();
                m34691k(bundle);
                break;
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        this.f32344b = 0;
    }

    /* JADX INFO: renamed from: b */
    private void m34679b() {
        AbstractC7079a abstractC7079a = this.f32343a;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
            this.f32343a = null;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m34685f() {
        AbstractC7079a abstractC7079a = this.f32343a;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
            this.f32343a = null;
        }
        a aVar = new a(this, this.f32345c);
        this.f32343a = aVar;
        aVar.start();
    }

    /* JADX INFO: renamed from: c */
    private void m34680c() {
        C6822r.m34746h().m34760f();
    }

    /* JADX INFO: renamed from: e */
    private void m34684e(Bundle bundle) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGChargeStationListComponent").m19123a(2).m19124a(bundle).m19126a();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m34682d(Bundle bundle) {
        C5416b.m26061p().m26068a((GeoPoint) null);
        C5416b.m26061p().m26067a((C5249e) null);
        C6828x.m34987a().m35174K();
        BNMapController.getDynamicOverlay().cancelZoom(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA);
        BNMapController.getDynamicOverlay().clear(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA);
    }

    /* JADX INFO: renamed from: a */
    public void m34696a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "singleTabMap --> type = " + i10 + ", event = " + i11);
        }
        int i12 = this.f32344b;
        if (i12 == 3 || i12 == 4 || i12 == 5) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m34701a(int i10, int i11, String str, MapItem mapItem) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "singleTabMap --> key = " + i10 + ", id = " + i11 + ", sid = " + str + ", mapItem = " + mapItem);
        }
        int i12 = this.f32344b;
        if (i12 != 3 && i12 != 4 && i12 != 5) {
            return false;
        }
        m34685f();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m34695a() {
        if (this.f32346d) {
            m34685f();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34698a(C4878b c4878b) {
        boolean zM29100V;
        boolean z10;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            C4330h c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGChargeStationListComponent").m19123a(3).m19126a();
            z10 = c4330hM19126a != null && c4330hM19126a.m19165b("resultA");
            zM29100V = c5978bM34245v.m29100V();
        } else {
            zM29100V = false;
            z10 = false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicLayerStateController", "handlerClickNeAroundChargeStationBubble: " + c4878b + ", isShowList:" + z10);
        }
        Bundle bundle = new Bundle();
        bundle.putString("uid", c4878b.m22104r());
        bundle.putInt("key_type_show_views", 6);
        bundle.putBoolean("key_type_is_talos", zM29100V);
        bundle.putInt("src", 1);
        if (z10) {
            m34703c(bundle);
        } else {
            boolean zM37582a = C7050b.m37582a("chargeStation", false);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicLayerStateController", "handleOnClick : exitHDNavi:" + zM37582a);
            }
            if (!zM37582a && C6938i.m36542u().m36568l()) {
                C6784b.m34169g0().m34249z();
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            }
            if (RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.BrowseMap)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
        }
        C7411b.m39083r().m39087a("11.11.9", "1", "1", "0");
    }

    /* JADX INFO: renamed from: a */
    public void m34697a(Bundle bundle) {
        m34679b();
        this.f32346d = false;
        int i10 = this.f32344b;
        if (bundle != null) {
            i10 = bundle.getInt("key_type_show_views", i10);
        }
        this.f32344b = i10;
        switch (i10) {
            case 3:
            case 4:
                m34687g(bundle);
                break;
            case 5:
                m34682d(bundle);
                break;
            case 6:
                m34684e(bundle);
                break;
            case 8:
                m34680c();
                break;
            case 9:
                m34688h(bundle);
                break;
            case 10:
                m34686f(bundle);
                break;
        }
        this.f32344b = 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34700a(int i10) {
        return this.f32344b == i10;
    }
}
