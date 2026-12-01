package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C6076j extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    private final boolean f28470b;

    /* JADX INFO: renamed from: c */
    private boolean f28471c;

    /* JADX INFO: renamed from: d */
    private boolean f28472d = true;

    static {
        new a(null);
    }

    public C6076j(boolean z10) {
        this.f28470b = z10;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (!BNSettingManager.isUgcButtonEnable()) {
            return false;
        }
        if (!EnumC4802b.FUNC_UGC_REPORT_BTN.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGUgcReportBtnLogic", "showUgcBtnLayout force hide , return!");
            }
            return false;
        }
        if (C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n()) {
            return false;
        }
        if (c5978b != null && c5978b.m26184I()) {
            return false;
        }
        if (c5978b != null && c5978b.m26180E()) {
            return false;
        }
        boolean z10 = this.f28470b;
        if (!z10 && !this.f28472d) {
            return false;
        }
        if (z10) {
            return true;
        }
        return this.f28471c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29564b(boolean z10) {
        if (z10 == this.f28472d) {
            return false;
        }
        this.f28472d = z10;
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: c */
    public boolean mo29536c() {
        return this.f28470b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.j$a */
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
        InterfaceC7030a interfaceC7030aM26210z = c5978b.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37327a(2, false);
        }
        if (C15526s.m79938b(RGFSMTable.FsmState.BrowseMap, RouteGuideFSM.getInstance().getTopState())) {
            C6828x.m34987a().m35227a(0L);
        }
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_reprot_ugc"));
        c5978b.m20786j().m19141e("RGSaveParkComponent").m19123a(10002).m19126a();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m29562a(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29563a(boolean z10) {
        if (z10 == this.f28471c) {
            return false;
        }
        this.f28471c = z10;
        return true;
    }
}
