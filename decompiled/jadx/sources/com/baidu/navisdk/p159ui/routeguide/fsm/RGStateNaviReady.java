package com.baidu.navisdk.p159ui.routeguide.fsm;

import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6930c;
import com.baidu.navisdk.p159ui.routeguide.model.C6939j;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.model.C6948s;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateNaviReady extends RGBaseState {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        super.exit();
        C6828x.m34987a().m35327n0();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
        if (C5415a.m26041k().m26058h()) {
            BNMapController.getInstance().showLayer(4, true);
            BNMapController.getInstance().updateLayer(4);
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
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGStateNaviReady", "onActionUI");
        }
        C6848a.m35100d().m35102a(true);
        C5254j.m24998g().m25010e();
        C7054f.f34366a.m37679a(getLogicContext(), "RGRouteGuideService", 600001);
        C6942m.m36610w().m36642u();
        C6939j.m36577e().m36582d();
        C6784b.m34169g0().m34245v().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(2).m19126a();
        if (getUiContext() != null) {
            getUiContext().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(2).m19126a();
        }
        C6784b.m34169g0().m34233j().m20786j().m19141e("RGHighwayPanelService").m19123a(800005).m19126a();
        C6930c.m36458a().m36460b(false);
        C6948s.m36764a().m36765a(false);
        C6823s.m34780f0().m34862a(false, false, false);
        C6828x.m34987a().m35270c1();
        C6828x.m34987a().m35268c(false);
        C6828x.m34987a().m35269c0();
        C6828x.m34987a().m35276d0();
        C6828x.m34987a().m35215Z();
        C6828x.m34987a().m35361w1();
        C6828x.m34987a().m35180M();
        C6929b0.m36405D().m36434f(false);
        C6828x.m34987a().m35310k();
    }
}
