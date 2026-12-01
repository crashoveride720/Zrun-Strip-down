package com.baidu.navisdk.pronavi.icar.p140ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.buttoncollect.btnlogic.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5633b extends AbstractC6065a {
    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        C6092b c6092b;
        c5978b.getClass();
        view.getClass();
        if (c5978b.m26194c(RGFSMTable.FsmState.DynamicLayer)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
        if (!c5978b.m26182G() && (c6092b = (C6092b) c5978b.mo25969c(C6092b.class)) != null) {
            c6092b.m29730a(true);
        }
        c5978b.m20786j().m19141e("RGNewBottomComponent").m19123a(5005).m19126a();
        if (c5978b.m26208x() != null) {
            InterfaceC4704l interfaceC4704lM26208x = c5978b.m26208x();
            interfaceC4704lM26208x.getClass();
            interfaceC4704lM26208x.mo20032u();
        }
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        return (c5978b == null || !c5978b.m26184I()) && BNSettingManager.isSettingButtonVisible();
    }
}
