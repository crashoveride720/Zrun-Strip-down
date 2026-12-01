package com.baidu.navisdk.pronavi.newenergy;

import android.app.Activity;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pageframe.store.p134i.InterfaceC5406b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5892a extends C5978b {
    public C5892a(Activity activity, C4668a c4668a, C5252h c5252h, InterfaceC7030a interfaceC7030a, InterfaceC5406b interfaceC5406b, ViewGroup viewGroup, RGBaseLogicFrame rGBaseLogicFrame) {
        super(activity, c4668a, c5252h, interfaceC7030a, interfaceC5406b, viewGroup, rGBaseLogicFrame);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.C5978b
    /* JADX INFO: renamed from: Y */
    public boolean mo28629Y() {
        C4330h c4330hM19126a;
        return RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState()) && (c4330hM19126a = m20786j().m19141e("RGChargeStationListComponent").m19123a(3).m19126a()) != null && c4330hM19126a.m19165b("resultA");
    }
}
