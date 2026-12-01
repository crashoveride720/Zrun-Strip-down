package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.os.Bundle;
import android.view.View;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6070f extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    private boolean f28468b;

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        c5978b.getClass();
        view.getClass();
        if (C7086h.m37839a()) {
            return false;
        }
        C7411b.m39083r().m39089b("38.0.21.1461");
        Bundle bundle = new Bundle();
        bundle.putBoolean("show_by_click", true);
        bundle.putInt("key_type_show_views", 9);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n()) {
            return false;
        }
        if (c5978b != null && c5978b.m26184I()) {
            return false;
        }
        if (c5978b == null || !c5978b.m26180E()) {
            return this.f28468b;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m29558a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkBtnLogic", "updateState: " + z10);
        }
        this.f28468b = false;
    }
}
