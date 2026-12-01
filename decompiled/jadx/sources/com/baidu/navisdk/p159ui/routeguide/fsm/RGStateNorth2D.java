package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5434b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.C7549n;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateNorth2D extends RGGlassState {
    private static final String TAG = "RGStateNorth2D";

    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    public static C20232n<Integer, Integer> getXYOffset(boolean z10, C5978b c5978b) {
        int iM31099d;
        int i10;
        InterfaceC5434b interfaceC5434bM37587b = C7050b.m37587b();
        C20232n<Integer, Integer> c20232nMo26229a = null;
        InterfaceC5433a interfaceC5433aMo26226a = interfaceC5434bM37587b != null ? interfaceC5434bM37587b.mo26226a() : null;
        if (interfaceC5433aMo26226a != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "strategy setXYOffset: " + interfaceC5433aMo26226a.mo26228a());
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("isEnlargeShow", z10);
            c20232nMo26229a = interfaceC5433aMo26226a.mo26229a(C5255k.f25691a, 2, c5978b, bundle);
        }
        if (c20232nMo26229a != null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(TAG, "strategy setXYOffset: " + c20232nMo26229a);
            }
            return c20232nMo26229a;
        }
        int i11 = C5255k.f25691a;
        if (1 == i11) {
            i10 = -(z10 ? C6378a.f29433a.m31099d() / 5 : ScreenUtil.getInstance().dip2px(20));
            iM31099d = 0;
        } else if (2 != i11) {
            iM31099d = 0;
            i10 = 0;
        } else {
            iM31099d = z10 ? C6378a.f29433a.m31099d() / 4 : C6828x.m34987a().m35362x() / 2;
            if (C4627a.m20760i().m20769d()) {
                iM31099d = 0;
                i10 = 0;
            } else {
                i10 = 0;
            }
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo19986b(false) != null && interfaceC4704lM21161k.mo19986b(false).length == 2) {
            long[] jArrMo19986b = interfaceC4704lM21161k.mo19986b(false);
            int i12 = (int) jArrMo19986b[0];
            i10 = (int) jArrMo19986b[1];
            iM31099d = i12;
        }
        return new C20232n<>(Integer.valueOf(iM31099d), Integer.valueOf(i10));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter() {
        super.enter();
        C5255k.f25692b = C6936g.m36525g().m36530a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute(Bundle bundle) {
        super.excute(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "excute by reflection - enterParams = " + bundle.toString());
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        super.exit();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
        if (!C6936g.m36525g().m36534d()) {
            BNRouteGuider.getInstance().setFullViewState(false);
            C4751a.m21395a().m21396d(new C7549n(false));
        }
        if (C6784b.m34169g0().m34181K()) {
            BNMapController.getDynamicOverlay().showAll(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
            BNRoutePlaner.getInstance().m20364o(3);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        C6936g.m36525g().m36532b(false);
        C6936g.m36525g().m36536f();
        C5978b uiContext = getUiContext();
        if (C5256l.m25012f().f25701d) {
            C5256l.m25012f().f25701d = false;
            BNRouteGuider.getInstance().setFullViewState(false);
        }
        GeoPoint geoPointM38715a = C7366h.m38715a();
        if (geoPointM38715a == null || (!geoPointM38715a.isValid() && C7365g.m38703j().m38711f())) {
            geoPointM38715a = C7365g.m38703j().m38708c();
        }
        Bundle bundle = this.enterParams;
        C7504b c7504bM34422b = (bundle == null || !bundle.getBoolean("not_set_mapstate", false)) ? C6803d.m34416j().m34422b() : null;
        if (c7504bM34422b == null || geoPointM38715a == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "st = " + c7504bM34422b + ", carPt = " + geoPointM38715a);
            }
        } else {
            c7504bM34422b.f36057b = 1.0f;
            c7504bM34422b.f36058c = 0;
            C20232n<Integer, Integer> xYOffset = getXYOffset(RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState()) && C6938i.m36542u().m36568l(), getUiContext());
            c7504bM34422b.f36064i = xYOffset.m95608c().intValue();
            c7504bM34422b.f36065j = xYOffset.m95609d().intValue();
            Bundle bundleM38260b = C7286r.m38260b(((double) geoPointM38715a.getLongitudeE6()) / 100000.0d, ((double) geoPointM38715a.getLatitudeE6()) / 100000.0d);
            c7504bM34422b.f36059d = bundleM38260b.getInt("MCx");
            c7504bM34422b.f36060e = bundleM38260b.getInt("MCy");
            c7504bM34422b.f36056a = -1.0f;
            C7504b.b bVar = c7504bM34422b.f36062g;
            bVar.f36080a = 0;
            bVar.f36082c = 0;
            bVar.f36083d = 0;
            bVar.f36081b = 0;
            BNMapController.getInstance().setCarLogoOffsetXY(xYOffset.m95608c().intValue(), xYOffset.m95609d().intValue(), true);
            BNMapController.getInstance().setMapStatus(c7504bM34422b, ViewOnKeyListenerC7547l.b.eAnimationArc, 1000, true);
        }
        BNRouteGuider.getInstance().setBrowseStatus(false);
        if (uiContext != null) {
            uiContext.m20786j().m19141e("RGParkingLotListComponent").m19123a(6).m19126a();
        }
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        if (c5758aM34233j != null) {
            c5758aM34233j.m20786j().m19141e("RGMultiMapStateService").m19123a(524291).m19124a((Object) "fullView").m19126a();
            c5758aM34233j.m20786j().m19141e("RGMultiMapStateService").m19123a(524292).m19124a(Boolean.FALSE).m19126a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        BNRouteGuider.getInstance().setRotateMode(1);
        C6818n.m34704f().m34713b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGGlassState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        ProNaviStatItem.m38884L().m38897F();
        if (!C5256l.m25012f().f25699b) {
            C6828x.m34987a().m35282e(false);
            BNMapController.getInstance().recoveryHighLightRoute();
        }
        C6936g.m36525g().m36526a(2);
        C6936g.m36525g().m36532b(false);
        C6828x.m34987a().m35248b();
        C6828x.m34987a().m35281e(RGFSMTable.FsmState.North2D);
        C6949t.m36781t().m36800f();
        InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
        if (interfaceC4706aM21159i != null) {
            interfaceC4706aM21159i.m21241j();
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo20029s0();
        }
    }

    public static C20232n<Integer, Integer> getXYOffset(boolean z10) {
        return getXYOffset(z10, null);
    }
}
