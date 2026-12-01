package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.skyeye.event.C6437b;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateSimpleGuide extends RGBaseState {
    private void resetEnlargeRoadMap() {
        C6938i.m36542u().m36549a(false);
        C6828x.m34987a().m35192Q();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute(Bundle bundle) {
        super.excute(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        C4338e.m19198E().m19219a(1);
        C4751a.m21395a().m21403a(new C6437b(RGFSMTable.FsmState.SimpleGuide));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() throws Throwable {
        if (C5415a.m26041k().m26058h()) {
            BNMapController.getInstance().showLayer(4, true);
            BNMapController.getInstance().updateLayer(4);
        }
        if (C6949t.m36781t().m36804j() && RGFSMTable.FsmState.Fullview.equals(RouteGuideFSM.getInstance().getCurrentGlassState())) {
            C6949t.m36781t().m36808n();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        C6803d.m34416j().m34419a(true);
        C6821q.m34723c().m34730b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        C6818n.m34704f().m34713b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        C6828x.m34987a().m35270c1();
        resetEnlargeRoadMap();
        C6828x.m34987a().m35197R1();
        C6828x.m34987a().m35370z1();
        C6828x.m34987a().m35332o1();
        C6828x.m34987a().m35180M();
        C6828x.m34987a().m35321m(0);
        Bundle bundle = this.enterParams;
        if (bundle == null || !bundle.getBoolean(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE, false)) {
            C6823s.m34780f0().m34817N();
            C6823s.m34780f0().m34816M();
        }
        if (!C5256l.m25012f().f25699b) {
            C6828x.m34987a().m35282e(false);
            if (!C6828x.m34987a().m35178L0()) {
                BNMapController.getInstance().recoveryHighLightRoute();
            }
        }
        C6828x.m34987a().m35322m(true);
        C6828x.m34987a().m35315l(0);
    }
}
