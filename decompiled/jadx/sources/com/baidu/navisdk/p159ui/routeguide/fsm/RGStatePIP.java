package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.C7549n;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RGStatePIP extends RGBaseState {
    private static final String TAG = "RGStatePIP";

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute(Bundle bundle) {
        super.excute(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        if (c5758aM34233j != null) {
            c5758aM34233j.m20786j().m19141e("RGMultiMapStateService").m19123a(524291).m19124a((Object) "pip").m19133b();
        }
        BNMapController.getInstance().setMap2DLook(false);
        BNMapController.getInstance().setCompassVisible(BNCommSettingManager.getInstance().isShowCarDirCompass());
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
        if (C6936g.m36525g().m36534d()) {
            return;
        }
        BNRouteGuider.getInstance().setFullViewState(false);
        C4751a.m21395a().m21396d(new C7549n(false));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        int i10;
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        if (c5758aM34233j != null) {
            c5758aM34233j.m20786j().m19141e("RGMultiMapStateService").m19123a(524289).m19124a((Object) "pip").m19131b(Boolean.FALSE).m19126a();
        }
        BNMapController.getInstance().setCompassVisible(false);
        C6936g.m36525g().m36532b(false);
        C6936g.m36525g().m36536f();
        BNRouteGuider.getInstance().setFullViewState(false);
        Bundle bundle = this.enterParams;
        C7504b c7504bM34422b = (bundle == null || !bundle.getBoolean("not_set_mapstate", false)) ? C6803d.m34416j().m34422b() : null;
        if (c7504bM34422b != null) {
            Bundle bundle2 = this.enterParams;
            if (bundle2 == null || !bundle2.containsKey("flip_car_logo_offset_y")) {
                i10 = 1 == C5255k.f25691a ? -ScreenUtil.getInstance().dip2px(10) : 0;
            } else {
                i10 = this.enterParams.getInt("flip_car_logo_offset_y");
            }
            c7504bM34422b.f36064i = 0L;
            c7504bM34422b.f36065j = i10;
            float fGetCarRotateAngle = (float) BNRouteGuider.getInstance().GetCarRotateAngle();
            c7504bM34422b.f36057b = fGetCarRotateAngle;
            if (fGetCarRotateAngle < 0.01f && fGetCarRotateAngle >= LlmConfig.TEMPERATURE_MIN) {
                c7504bM34422b.f36057b = 0.01f;
            }
            c7504bM34422b.f36058c = 0;
            BNMapController.getInstance().setMap2DLook(true);
            Bundle bundle3 = new Bundle();
            boolean vehicleInfo = BNRouteGuider.getInstance().getVehicleInfo(bundle3);
            double d10 = bundle3.getDouble("vehicle_stPosX");
            double d11 = bundle3.getDouble("vehicle_stPosY");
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
            c7504bM34422b.f36056a = 17.0f;
            C7504b.b bVar = c7504bM34422b.f36062g;
            bVar.f36080a = 0;
            bVar.f36082c = 0;
            bVar.f36083d = 0;
            bVar.f36081b = 0;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "setMapStatus -> " + c7504bM34422b);
            }
            BNMapController.getInstance().setCarLogoOffsetXY((int) c7504bM34422b.f36064i, (int) c7504bM34422b.f36065j, true);
            BNMapController.getInstance().setMapStatus(c7504bM34422b, ViewOnKeyListenerC7547l.b.eAnimationArc, 0, true);
        }
        BNRouteGuider.getInstance().setBrowseStatus(false);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        BNRouteGuider.getInstance().setRotateMode(0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
    }
}
