package com.baidu.navisdk.p159ui.routeguide.fsm;

import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateIndoorParkBrowseMap extends RGStateBaseBrowseMap {
    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGStateBaseBrowseMap, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        super.onActionUI();
        if (C6813d.m34556K().m34633l()) {
            C6828x.m34987a().m35227a(0L);
        }
        C6813d.m34556K().m34621d();
    }
}
