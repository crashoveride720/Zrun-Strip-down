package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6926a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6930c;
import com.baidu.navisdk.p159ui.routeguide.model.C6948s;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateArriveDest extends RGStateBaseBrowseMap {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter(Bundle bundle) {
        super.enter(bundle);
        BNMapController.getInstance().setPreFinishStatus(true);
        BNRouteGuider.getInstance().setFullViewState(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        super.exit();
        C7054f.f34366a.m37680a(getLogicContext(), "RGRouteGuideService", 600008, 2);
        C4338e.m19198E().m19239c();
        C6807h.m34492i().m34505h();
        BNMapController.getInstance().setPreFinishStatus(false);
        BNRouteGuider.getInstance().setFullViewState(false);
        C5978b uiContext = getUiContext();
        if (uiContext != null) {
            uiContext.m20786j().m19141e("RGSettingPageComponent").m19123a(10002).m19126a();
        }
        C6926a.m36387c().f33513d = false;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        super.onActionMapStatus();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        super.onActionNaviEngine();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        super.onActionUI();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGStateArriveDest", "onActionUI");
        }
        String string = this.enterParams.getString(RGFSMTable.FsmParamsKey.RUN_EVENT);
        if (!RGFSMTable.FsmEvent.MSG_ENTER_ARRIVE_DEST.equals(string) && !RGFSMTable.FsmEvent.MSG_PORT_LAND_SCREEN_CHANGED.equals(string)) {
            if (RGFSMTable.FsmEvent.MAP_MOVE.equals(string) || RGFSMTable.FsmEvent.TOUCH_MAP.equals(string)) {
                C6807h.m34492i().m34505h();
                return;
            }
            return;
        }
        C6784b.m34169g0().m34222c0();
        C6930c.m36458a().m36460b(false);
        C6948s.m36764a().m36765a(false);
        C6828x.m34987a().m35334p(false);
        C6823s.m34780f0().m34862a(false, false, false);
        C6828x.m34987a().m35168I();
        C6828x.m34987a().m35268c(false);
        C6949t.m36781t().m36800f();
        C6929b0.m36405D().m36434f(false);
        C4338e.m19198E().m19214A();
        C6828x.m34987a().m35323m0();
        C5978b uiContext = getUiContext();
        if (uiContext != null) {
            uiContext.m29104a(false);
            uiContext.m20786j().m19141e("RGSettingPageComponent").m19123a(10003).m19126a();
            uiContext.m20786j().m19141e("GuidePanelICar").m19123a(20200).m19126a();
            uiContext.m20786j().m19141e("RGSaveParkComponent").m19123a(10002).m19126a();
            uiContext.m20786j().m19141e("RGParkingLotListComponent").m19123a(2).m19126a();
        }
        C6828x.m34987a().m35308j0();
        C6828x.m34987a().m35287f(true);
        C6828x.m34987a().m35286f();
        C6828x.m34987a().m35198S();
        C6828x.m34987a().m35201T();
        C6828x.m34987a().m35186O();
        C5381c.m25823f().mo25817c();
        C6828x.m34987a().m35173J1();
        C7054f.f34366a.m37680a(getLogicContext(), "RGRouteGuideService", 600008, 1);
    }
}
