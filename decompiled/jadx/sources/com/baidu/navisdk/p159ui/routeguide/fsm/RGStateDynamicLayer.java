package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateDynamicLayer extends RGStateBaseBrowseMap {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        C6828x.m34987a().m35232a(this.exitParams);
        super.exit();
        BNMapController.getInstance().setRouteSearchStatus(false);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public boolean intercept(Bundle bundle) {
        return super.intercept(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        super.onActionMapStatus();
        BNMapController.getInstance().setRouteSearchStatus(true);
        Bundle bundle = this.enterParams;
        if (bundle != null && bundle.containsKey(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE) && this.enterParams.getBoolean(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE)) {
            C6828x.m34987a().m35251b(this.enterParams);
        } else {
            C6828x.m34987a().m35264c(this.enterParams);
        }
        C6821q.m34723c().m34730b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        super.onActionUI();
        C6936g.m36525g().m36526a(3);
        C6828x.m34987a().m35322m(false);
        C6828x.m34987a().m35370z1();
        C6828x.m34987a().m35270c1();
        C6828x.m34987a().m35332o1();
        C6828x.m34987a().m35326n(false);
        C6949t.m36781t().m36800f();
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState())) {
            C6828x.m34987a().m35192Q();
        }
    }
}
