package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6072h extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    private C5203a f28469b;

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        boolean z10 = false;
        if (!C6929b0.m36405D().m36456y() && !C6929b0.m36405D().m36445n()) {
            if (c5978b != null && c5978b.m26184I()) {
                return false;
            }
            if (c5978b != null && c5978b.m26180E()) {
                return false;
            }
            if (TextUtils.isEmpty(C4666b.m21059g())) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGSaveParkBtnLogic", "return by no login");
                }
                return false;
            }
            C5203a c5203a = this.f28469b;
            if (c5203a != null && c5203a.m24633n()) {
                z10 = true;
            }
            if (z10) {
                C7411b.m39083r().m39087a("38.0.21.1477", null, null, null);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        c5978b.getClass();
        view.getClass();
        if (C7086h.m37839a()) {
            return false;
        }
        m29535b(c5978b);
        if (C15526s.m79938b(RGFSMTable.FsmState.BrowseMap, RouteGuideFSM.getInstance().getTopState())) {
            C6828x.m34987a().m35227a(0L);
        }
        C7411b.m39083r().m39087a("38.0.21.1474", null, null, null);
        c5978b.m20786j().m19141e("RGSaveParkComponent").m19123a(10001).m19124a(this.f28469b).m19126a();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m29560a(C5203a c5203a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSaveParkBtnLogic", "updateSaveParkData: " + c5203a);
        }
        this.f28469b = c5203a;
    }
}
