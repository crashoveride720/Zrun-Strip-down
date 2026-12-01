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
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.ugc.C6466d;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateEnlargeRoadmap extends RGBaseState {
    private boolean isLaneShow() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        C5543m c5543m = c5978bM34245v != null ? (C5543m) c5978bM34245v.mo25969c(C5543m.class) : null;
        return c5543m != null && c5543m.m27008k();
    }

    private boolean isPortrait() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            return c5978bM34245v.m26186K();
        }
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter() {
        super.enter();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute(Bundle bundle) {
        EnumC7268i.PRO_NAV.m38120d();
        super.excute(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        if (C5256l.m25012f().f25699b) {
            C5256l.m25012f().f25699b = false;
            BNMapController.getInstance().recoveryHighLightRoute();
        }
        if (!C6936g.m36525g().m36534d()) {
            C6828x.m34987a().m35189P();
        }
        C6828x.m34987a().m35370z1();
        if (!C6828x.m34987a().m35163G0()) {
            C6828x.m34987a().m35176K1();
        }
        C6828x.m34987a().m35332o1();
        if (C6851a.m35113X1().m35144A() == 2) {
            C6828x.m34987a().m35224a();
        }
        super.exit();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public boolean intercept(Bundle bundle) {
        if (C6466d.m31544a()) {
            return true;
        }
        return super.intercept(bundle);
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
        if (C5256l.m25012f().f25699b) {
            C5256l.m25012f().f25699b = false;
            BNMapController.getInstance().recoveryHighLightRoute();
        }
        if (!RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(C6936g.m36525g().m36531b())) {
            C6828x.m34987a().m35272d(1);
        }
        C6828x.m34987a().m35315l(0);
        C6828x.m34987a().m35336p1();
        C6828x.m34987a().m35321m(1);
        if (isLaneShow()) {
            C6851a.m35113X1().m35297h(true);
        }
        C6828x.m34987a().m35323m0();
        C6828x.m34987a().m35287f(!C6784b.m34169g0().m34177G());
        C6828x.m34987a().m35197R1();
        C6828x.m34987a().m35213Y();
        C6823s.m34780f0().m34942v();
        C6823s.m34780f0().m34936q();
        if (!C6823s.m34780f0().m34926k(999) || !isPortrait()) {
            C6823s.m34780f0().m34938r();
        }
        if (C6851a.m35113X1().m35144A() == 2) {
            C6828x.m34987a().m35224a();
        }
        C6828x.m34987a().m35322m(true);
        if (getUiContext() != null) {
            getUiContext().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(2).m19126a();
        }
        C6949t.m36781t().m36800f();
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34519c();
            C6784b.m34169g0().m34236m().m37245b().m34523g();
        }
    }
}
