package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.app.Activity;
import android.os.Bundle;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6930c;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6948s;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateIndoorPark extends RGBaseState {
    private static final String TAG = "RGStateIndoorPark";

    private void resetEnlargeRoadMap() {
        C6938i.m36542u().m36549a(false);
        C6828x.m34987a().m35192Q();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter(Bundle bundle) {
        super.enter(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        super.exit();
        BNMapController.getInstance().setMap2DLook(false);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        super.onActionMapStatus();
        C6784b.m34169g0().m34238o().mo21303m();
        C6784b.m34169g0().m34238o().mo21292d(true);
        if (C6813d.m34556K().m34639r()) {
            C6813d.m34556K().m34607C();
        } else {
            C6813d.m34556K().m34631j();
        }
        C6803d.m34416j().m34419a(true);
        C3588e.m15545k().m15560b(true);
        C6821q.m34723c().m34730b();
        C6813d.m34556K().m34606B();
        BNMapController.getInstance().setMap2DLook(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onActionUI");
        }
        if (RGFSMTable.FsmEvent.ENTRY_INDOOR_PARK.equals(this.enterParams.getString(RGFSMTable.FsmParamsKey.RUN_EVENT))) {
            if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.IndoorPark)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "onActionUI top state is indoor park");
                    return;
                }
                return;
            } else if (!isICar()) {
                C6784b.m34169g0().m34238o().mo21315y();
                Activity activityM34220c = C6784b.m34169g0().m34220c();
                int iM35144A = C6828x.m34987a().m35144A();
                ScreenUtil.getInstance().setScreenOrientation(activityM34220c, 1);
                if (iM35144A == 2) {
                    return;
                }
            }
        }
        resetEnlargeRoadMap();
        C6741d.m33915k().m33923b(8, false);
        if (!C6813d.m34556K().m34633l()) {
            C6784b.m34169g0().m34222c0();
            C7054f.f34366a.m37679a(getLogicContext(), "RGRouteGuideService", 600016);
        }
        C6930c.m36458a().m36460b(false);
        C6948s.m36764a().m36765a(false);
        C6828x.m34987a().m35334p(false);
        C6828x.m34987a().m35168I();
        C6828x.m34987a().m35268c(false);
        C6949t.m36781t().m36800f();
        C5978b uiContext = getUiContext();
        if (uiContext != null) {
            uiContext.m29104a(true);
            uiContext.m20786j().m19141e("RGSettingPageComponent").m19123a(10003).m19126a();
        }
        C6929b0.m36405D().m36434f(false);
        C5381c.m25823f().mo25817c();
        C6828x.m34987a().m35173J1();
        C6828x.m34987a().m35270c1();
        if (C6813d.m34556K().m34633l()) {
            C6828x.m34987a().m35332o1();
        }
        C6813d.m34556K().m34623e();
    }
}
