package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateHighway extends RGBaseState {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter() {
        C6828x.m34987a().m35348s1();
        C6828x.m34987a().m35332o1();
        C6828x.m34987a().m35370z1();
        super.enter();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute(Bundle bundle) {
        super.excute(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        C6941l.m36596d(false);
        super.exit();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        C6803d.m34416j().m34419a(true);
        C6821q.m34723c().m34730b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        C6828x.m34987a().m35270c1();
        C6828x.m34987a().m35192Q();
        C6828x.m34987a().m35180M();
        C6828x.m34987a().m35321m(0);
        C6828x.m34987a().m35273d((Bundle) null);
        C6828x.m34987a().m35370z1();
        C6828x.m34987a().m35348s1();
        C6828x.m34987a().m35332o1();
        C6828x.m34987a().m35315l(0);
    }
}
