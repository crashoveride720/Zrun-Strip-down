package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.module.viewbound.C5378a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6944o;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateBrowseMap extends RGStateBaseBrowseMap {
    private static final String TAG = "RGStateBrowseMap";

    private void hideVirtualMan() {
        getUiContext().m20786j().m19141e("RGXDVoiceComponent").m19123a(3333).m19126a();
    }

    private boolean noNeedEnter() {
        if (!RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
            return false;
        }
        Bundle bundle = this.enterParams;
        if (bundle != null) {
            return (bundle.containsKey(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE) || this.enterParams.getString(RGFSMTable.FsmParamsKey.RUN_EVENT, "").equals(RGFSMTable.FsmEvent.VOICE_STATE_EXIT)) ? false : true;
        }
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        Bundle bundle = this.enterParams;
        if (bundle == null || !bundle.getBoolean(RGFSMTable.FsmParamsKey.IS_AR_NAVI, false)) {
            super.exit();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onActionMapStatus: is ar navi");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
        super.onActionLayers();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        Bundle bundle = this.enterParams;
        if (bundle != null && bundle.getBoolean(RGFSMTable.FsmParamsKey.IS_AR_NAVI, false)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "onActionMapStatus: is ar navi");
                return;
            }
            return;
        }
        super.onActionMapStatus();
        Bundle bundle2 = this.enterParams;
        if (bundle2 == null || !bundle2.getBoolean(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE)) {
            return;
        }
        C20232n<Integer, Integer> xYOffset = C6784b.m34169g0().m34247x() == 1 ? RGStateCar3D.getXYOffset(getUiContext()) : RGStateNorth2D.getXYOffset(false, getUiContext());
        if (xYOffset != null) {
            BNMapController.getInstance().setCarLogoOffsetXY(xYOffset.m95608c().intValue(), xYOffset.m95609d().intValue(), true);
            C7504b mapStatus = BNMapController.getInstance().getMapStatus();
            mapStatus.f36064i = xYOffset.m95608c().intValue();
            mapStatus.f36065j = xYOffset.m95609d().intValue();
            BNMapController.getInstance().setMapStatus(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationNone, 0, true);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        Bundle bundle = this.enterParams;
        if (bundle != null && bundle.getBoolean(RGFSMTable.FsmParamsKey.IS_AR_NAVI, false)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "onActionMapStatus: is ar navi");
                return;
            }
            return;
        }
        Bundle bundle2 = this.enterParams;
        if (bundle2 == null || !bundle2.getBoolean(RGFSMTable.FsmParamsKey.IS_FROM_SUB_BASE_MAP, false)) {
            super.onActionNaviEngine();
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(TAG, "onActionMapStatus: is from sub base map");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        super.onActionUI();
        if (noNeedEnter()) {
            C6828x.m34987a().m35227a(0L);
            return;
        }
        C5378a.m25801e().m25808a();
        C6936g.m36525g().m36526a(3);
        C6828x.m34987a().m35322m(false);
        Bundle bundle = this.enterParams;
        if (bundle == null || !bundle.containsKey(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE) || !this.enterParams.getBoolean(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE)) {
            C6823s.m34780f0().m34809C();
            C6823s.m34780f0().m34811E();
        }
        C6828x.m34987a().m35370z1();
        if (C6741d.m33915k().m33928d()) {
            C6828x.m34987a().m35180M();
            C6828x.m34987a().m35227a(0L);
            Bundle bundle2 = this.enterParams;
            if (bundle2 != null && RGFSMTable.FsmEvent.MSG_PORT_LAND_SCREEN_CHANGED.equals(bundle2.getString(RGFSMTable.FsmParamsKey.RUN_EVENT))) {
                C6828x.m34987a().m35270c1();
            }
        } else {
            C6828x.m34987a().m35270c1();
            C6828x.m34987a().m35332o1();
            C6828x.m34987a().m35321m(2);
            C6828x.m34987a().m35326n(!C5415a.m26041k().m26058h());
        }
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState())) {
            C6828x.m34987a().m35192Q();
        }
        C6944o.m36715e().m36718a();
        if (!C6823s.m34780f0().m34813G()) {
            C6823s.m34780f0().m34860a(false, true);
        }
        hideVirtualMan();
        C6828x.m34987a().m35315l(1);
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34522f();
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19953G();
        }
    }
}
