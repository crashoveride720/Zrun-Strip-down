package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateNearbySearch extends RGStateBaseBrowseMap {
    private static final String TAG = "RGStateNearbySearch";

    private void showNearbySearchView() {
        C5978b uiContext = getUiContext();
        if (uiContext != null) {
            uiContext.m20786j().m19141e("RGNearbySearchComponent").m19123a(10004).m19126a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        super.exit();
        C6822r.m34746h().m34760f();
        BNMapController.getInstance().setRouteSearchStatus(false);
        C6828x.m34987a().m35288f0();
        C6828x.m34987a().m35171J();
        C6822r.m34746h().m34749a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public boolean intercept(Bundle bundle) {
        return super.intercept(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        super.onActionMapStatus();
        C6821q.m34723c().m34730b();
        Bundle bundle = this.enterParams;
        if (bundle == null || !bundle.containsKey(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE)) {
            showNearbySearchView();
        } else {
            if (this.enterParams.getBoolean(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE)) {
                return;
            }
            showNearbySearchView();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        super.onActionUI();
        C6936g.m36525g().m36526a(3);
        C6828x.m34987a().m35322m(false);
        C6823s.m34780f0().m34862a(false, true, false);
        C6828x.m34987a().m35370z1();
        if (C6741d.m33915k().m33928d()) {
            C6828x.m34987a().m35180M();
            Bundle bundle = this.enterParams;
            if (bundle != null && RGFSMTable.FsmEvent.MSG_PORT_LAND_SCREEN_CHANGED.equals(bundle.getString(RGFSMTable.FsmParamsKey.RUN_EVENT))) {
                C6828x.m34987a().m35270c1();
            }
        } else {
            C6828x.m34987a().m35270c1();
            C6828x.m34987a().m35332o1();
            C6828x.m34987a().m35326n(false);
        }
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState())) {
            C6828x.m34987a().m35192Q();
        }
        C6828x.m34987a().m35315l(1);
        C6949t.m36781t().m36800f();
    }
}
