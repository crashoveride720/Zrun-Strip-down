package com.baidu.platform.comapi.walknavi.fsm;

import com.baidu.bikenavi.C3594R;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateBrowseMap extends RGState {
    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void excute() {
        super.excute();
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void exit() {
        WGuideFSM.saveZoomLevel();
        super.exit();
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionMapStatus() {
        C7699b.m41013m().m41020G().mo40265c();
        if (C7699b.m41013m().m41118t() != 4) {
            C7699b.m41013m().m41020G().mo40266c(30000);
        }
        C7699b.m41013m().m41117s().m42432a(true);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionNaviEngine() {
        C7699b.m41013m().m41116r().m41938c(true);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionUI() {
        C7699b.m41013m().m41020G().mo40262b();
        C7699b.m41013m().m41020G().mo40268d(C3594R.drawable.wsdk_drawable_rg_ic_locate_walk_bike_point);
        if (WorkModeConfig.m41893b().m41906j()) {
            if (C7699b.m41013m().m41118t() != 4) {
                C7699b.m41013m().m41020G().mo40260a(false);
            }
        } else if (WorkModeConfig.m41893b().m41901e()) {
            C7699b.m41013m().m41020G().mo40260a(false);
        }
    }
}
