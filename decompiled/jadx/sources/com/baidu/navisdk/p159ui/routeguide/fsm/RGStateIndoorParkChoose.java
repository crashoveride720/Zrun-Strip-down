package com.baidu.navisdk.p159ui.routeguide.fsm;

import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateIndoorParkChoose extends RGStateBaseBrowseMap {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGBaseState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        C6803d.m34416j().m34419a(false);
        C7504b c7504bM34422b = C6803d.m34416j().m34422b();
        c7504bM34422b.f36058c = 0;
        c7504bM34422b.f36056a = -1.0f;
        BNMapController.getInstance().setMapStatus(c7504bM34422b, ViewOnKeyListenerC7547l.b.eAnimationNone);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        super.onActionUI();
        if (C6813d.m34556K().m34633l()) {
            C6828x.m34987a().m35227a(0L);
        }
        C6813d.m34556K().m34621d();
    }
}
