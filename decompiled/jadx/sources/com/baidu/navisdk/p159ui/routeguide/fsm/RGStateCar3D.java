package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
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
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5434b;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.C7549n;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.zijun.voicelib.llm.LlmConfig;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateCar3D extends RGGlassState {
    private static final String TAG = "RGStateCar3D";

    public static C20232n<Integer, Integer> getXYOffset(C5978b c5978b) {
        C20232n<Integer, Integer> c20232nMo26229a;
        int iM31090a;
        int iM37570c;
        C5568o c5568o;
        InterfaceC4704l interfaceC4704lM21161k;
        if (c5978b == null) {
            c5978b = C6784b.m34169g0().m34245v();
        }
        InterfaceC5434b interfaceC5434bM37587b = C7050b.m37587b();
        InterfaceC5433a interfaceC5433aMo26226a = interfaceC5434bM37587b != null ? interfaceC5434bM37587b.mo26226a() : null;
        if (interfaceC5433aMo26226a != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "strategy setXYOffset: " + interfaceC5433aMo26226a.mo26228a());
            }
            c20232nMo26229a = interfaceC5433aMo26226a.mo26229a(C5255k.f25691a, 1, c5978b, null);
        } else {
            c20232nMo26229a = null;
        }
        if (c20232nMo26229a != null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(TAG, "strategy setXYOffset: " + c20232nMo26229a);
            }
            return c20232nMo26229a;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(TAG, "setXYOffset: " + C5255k.f25691a);
        }
        int i10 = C5255k.f25691a;
        if (1 != i10) {
            if (2 == i10) {
                boolean z10 = RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState()) && C6938i.m36542u().m36568l();
                if (c5978b != null && c5978b.m26182G()) {
                    z10 = false;
                }
                iM37570c = z10 ? C7049a.f34325a.m37570c() / 4 : C6828x.m34987a().m35362x() / 2;
                c5568o = c5978b != null ? (C5568o) c5978b.mo25969c(C5568o.class) : null;
                boolean z11 = c5568o != null && c5568o.m27128f();
                int iM37568a = C7049a.f34325a.m37568a();
                if (z11) {
                    iM31090a = -((iM37568a / 2) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_90dp));
                    enumC7268i3.m38120d();
                    C6378a c6378a = C6378a.f29433a;
                    if (c6378a.m31110k()) {
                        iM31090a += c6378a.m31090a(45);
                    }
                } else {
                    iM31090a = -((iM37568a / 2) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_map_status_y_offset));
                }
                if (C4627a.m20760i().m20769d()) {
                }
            } else {
                iM31090a = 0;
                iM37570c = 0;
            }
            interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo19986b(true) != null && interfaceC4704lM21161k.mo19986b(true).length == 2) {
                long[] jArrMo19986b = interfaceC4704lM21161k.mo19986b(true);
                iM37570c = (int) jArrMo19986b[0];
                iM31090a = (int) jArrMo19986b[1];
            }
            return new C20232n<>(Integer.valueOf(iM37570c), Integer.valueOf(iM31090a));
        }
        c5568o = c5978b != null ? (C5568o) c5978b.mo25969c(C5568o.class) : null;
        iM31090a = (c5568o == null || !c5568o.m27131i()) ? -((C6378a.f29433a.m31099d() / 2) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_190dp)) : -(((C6378a.f29433a.m31099d() - c5568o.m27118a(true)) / 4) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_60dp));
        enumC7268i3.m38120d();
        iM37570c = 0;
        interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            long[] jArrMo19986b2 = interfaceC4704lM21161k.mo19986b(true);
            iM37570c = (int) jArrMo19986b2[0];
            iM31090a = (int) jArrMo19986b2[1];
        }
        return new C20232n<>(Integer.valueOf(iM37570c), Integer.valueOf(iM31090a));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter(Bundle bundle) {
        super.enter(bundle);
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
        BNMapController.getInstance().setMap2DLook(false);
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
        C6803d.m34416j().m34419a(true);
        C6936g.m36525g().m36536f();
        if (C5256l.m25012f().f25701d) {
            C5256l.m25012f().f25701d = false;
            BNRouteGuider.getInstance().setFullViewState(false);
        }
        Bundle bundle = this.enterParams;
        C7504b c7504bM34422b = (bundle == null || !bundle.getBoolean("not_set_mapstate", false)) ? C6803d.m34416j().m34422b() : null;
        if (c7504bM34422b != null) {
            C20232n<Integer, Integer> xYOffset = getXYOffset(getUiContext());
            c7504bM34422b.f36064i = xYOffset.m95608c().intValue();
            c7504bM34422b.f36065j = xYOffset.m95609d().intValue();
            c7504bM34422b.f36057b = (float) BNRouteGuider.getInstance().GetCarRotateAngle();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "onActionMapStatus GetCarRotateAngle _Rotation: " + c7504bM34422b.f36057b);
            }
            float f10 = c7504bM34422b.f36057b;
            if (f10 < 0.01f && f10 >= LlmConfig.TEMPERATURE_MIN) {
                c7504bM34422b.f36057b = 0.01f;
            }
            c7504bM34422b.f36058c = -45;
            Bundle bundle2 = new Bundle();
            boolean vehicleInfo = BNRouteGuider.getInstance().getVehicleInfo(bundle2);
            double d10 = bundle2.getDouble("vehicle_stPosX");
            double d11 = bundle2.getDouble("vehicle_stPosY");
            if (!vehicleInfo || d10 == 0.0d || d11 == 0.0d) {
                GeoPoint geoPointM38715a = C7366h.m38715a();
                if (geoPointM38715a == null || (!geoPointM38715a.isValid() && C7365g.m38703j().m38711f())) {
                    geoPointM38715a = C7365g.m38703j().m38708c();
                }
                if (geoPointM38715a != null) {
                    Bundle bundleM38260b = C7286r.m38260b(((double) geoPointM38715a.getLongitudeE6()) / 100000.0d, ((double) geoPointM38715a.getLatitudeE6()) / 100000.0d);
                    c7504bM34422b.f36059d = bundleM38260b.getDouble("MCx_D");
                    c7504bM34422b.f36060e = bundleM38260b.getDouble("MCy_D");
                }
            } else {
                Bundle bundleM38260b2 = C7286r.m38260b(d10, d11);
                c7504bM34422b.f36059d = bundleM38260b2.getDouble("MCx_D");
                c7504bM34422b.f36060e = bundleM38260b2.getDouble("MCy_D");
            }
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
        C5978b uiContext = getUiContext();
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
        BNRouteGuider.getInstance().setRotateMode(0);
        C6818n.m34704f().m34713b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGGlassState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        if (!C5256l.m25012f().f25699b) {
            C6828x.m34987a().m35282e(false);
            if (!C6828x.m34987a().m35178L0()) {
                BNMapController.getInstance().recoveryHighLightRoute();
            }
        }
        C6936g.m36525g().m36526a(1);
        C6936g.m36525g().m36532b(false);
        C6828x.m34987a().m35248b();
        ProNaviStatItem.m38884L().m38894C();
        C6828x.m34987a().m35281e(RGFSMTable.FsmState.Car3D);
        if (C6929b0.m36405D().m36456y()) {
            C6828x.m34987a().m35201T();
            C6828x.m34987a().m35186O();
        }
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

    public static C20232n<Integer, Integer> getXYOffset() {
        return getXYOffset(null);
    }
}
