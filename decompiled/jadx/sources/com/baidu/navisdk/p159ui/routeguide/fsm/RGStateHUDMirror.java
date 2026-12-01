package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateHUDMirror extends RGBaseState {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter(Bundle bundle) {
        super.enter(bundle);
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
    public void exit(Bundle bundle) {
        if (bundle == null || !bundle.getString(RGFSMTable.FsmParamsKey.RUN_EVENT).equals(RGFSMTable.FsmEvent.MSG_MIRROR_GOTO_HUD)) {
            BNRouteGuider.getInstance().setHUDEnabled(false);
            C5231f.m24805o().mo24791j();
            super.exit();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        C6818n.m34704f().m34705a();
        BNRouteGuider.getInstance().setHUDEnabled(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        C5231f.m24805o().mo24793l();
    }
}
