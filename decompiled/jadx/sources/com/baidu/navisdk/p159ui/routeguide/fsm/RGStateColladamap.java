package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateColladamap extends RGBaseState {
    private boolean isLaneShow() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        C5543m c5543m = c5978bM34245v != null ? (C5543m) c5978bM34245v.mo25969c(C5543m.class) : null;
        return c5543m != null && c5543m.m27008k();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter() {
        super.enter();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute() {
        super.excute();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "excute by reflection");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        if (C5256l.m25012f().f25699b) {
            C5256l.m25012f().f25699b = false;
            BNMapController.getInstance().recoveryHighLightRoute();
        }
        C6936g.m36525g().m36534d();
        super.exit();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        C6821q.m34723c().m34730b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        C6818n.m34704f().m34705a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        C5978b uiContext;
        if (C5256l.m25012f().f25699b) {
            C5256l.m25012f().f25699b = false;
            BNMapController.getInstance().recoveryHighLightRoute();
        }
        if (!RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(C6936g.m36525g().m36531b())) {
            C6828x.m34987a().m35272d(1);
        }
        if (isLaneShow() && (uiContext = getUiContext()) != null) {
            uiContext.m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10003).m19126a();
        }
        C6828x.m34987a().m35197R1();
        C6828x.m34987a().m35370z1();
        C6828x.m34987a().m35149B1();
        C6828x.m34987a().m35332o1();
        C6823s.m34780f0().m34877b(false, (Bundle) null);
        C6823s.m34780f0().m34943w();
        C6823s.m34780f0().m34858a(true, (Bundle) null);
        C6828x.m34987a().m35213Y();
    }
}
