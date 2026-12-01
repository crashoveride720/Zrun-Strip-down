package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RGStateBaseBrowseMap extends RGBaseState {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter(Bundle bundle) {
        super.enter(bundle);
        if (RGFSMTable.FsmState.SimpleGuide.equals(RouteGuideFSM.getInstance().getTopState()) && RGFSMTable.FsmEvent.TOUCH_MAP.equals(RouteGuideFSM.getInstance().getCurrentEvent()) && (C6936g.m36525g().f33640e == -1 || C6936g.m36525g().f33640e == 1)) {
            C6936g.m36525g().f33640e = 1;
        } else {
            C6936g.m36525g().f33640e = 0;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGStateBrowseMap", "enter() sAdjustLevel=" + C6936g.m36525g().f33640e);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "excute by reflection , enterParams = " + bundle.toString());
        }
        super.excute(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        super.exit();
        BNRouteGuider.getInstance().setBrowseStatus(false);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        C6803d.m34416j().m34419a(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        BNRouteGuider.getInstance().setBrowseStatus(true);
        C6818n.m34704f().m34705a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        ProNaviStatItem.m38884L().m38894C();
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
    public void enter() {
        super.enter();
    }
}
