package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.ugc.C6466d;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateVoice extends RGBaseState {
    private boolean operableViewNeedHide() {
        return (C6954y.m36851z().m36881r() || C6823s.m34780f0().m34930m(112) || C6823s.m34780f0().m34930m(119) || C6823s.m34780f0().m34930m(UMErrorCode.E_UM_BE_NOT_MAINPROCESS) || C6823s.m34780f0().m34930m(UMErrorCode.E_UM_BE_EMPTY_URL_PATH) || C6823s.m34780f0().m34930m(133) || C6823s.m34780f0().m34930m(137) || C6823s.m34780f0().m34930m(140)) ? false : true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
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

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState())) {
            C6828x.m34987a().m35192Q();
        }
        C6828x.m34987a().m35180M();
        C6828x.m34987a().m35315l(0);
        C6828x.m34987a().m35168I();
        C6828x.m34987a().m35213Y();
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34522f();
        }
        if (getUiContext() != null) {
            getUiContext().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(2).m19126a();
        }
        if (operableViewNeedHide()) {
            C6823s.m34780f0().m34939s();
            C6823s.m34780f0().m34941u();
        }
        C6823s.m34780f0().m34939s();
        C6815k.m34664g().m34669b(ARPMessageType.MSG_TYPE_MUSIC_RESET);
        C6828x.m34987a().m35270c1();
        C6828x.m34987a().m35170I1();
        C6949t.m36781t().m36800f();
    }
}
