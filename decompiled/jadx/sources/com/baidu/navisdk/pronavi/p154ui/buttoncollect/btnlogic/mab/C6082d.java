package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab;

import android.view.View;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.mab.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6082d extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    private boolean f28488b;

    /* JADX INFO: renamed from: c */
    private boolean f28489c;

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (!EnumC4802b.FUNC_TRAVEL_SHARE.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGShareBtnLogic", "visibility: isEnable not");
            }
            return false;
        }
        if (C5101a.m23462b() || C4666b.m20984V()) {
            return false;
        }
        if (c5978b != null && c5978b.m29115f0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGShareBtnLogic", "visibility: isRoused");
            }
            return false;
        }
        C6083a c6083aM29532a = m29532a();
        if (c6083aM29532a != null && c6083aM29532a.m29599d()) {
            if (!this.f28489c) {
                this.f28489c = true;
                C7411b.m39083r().mo21702a("11.0.2.1739", "1");
            }
            return true;
        }
        if (this.f28488b && !this.f28489c) {
            this.f28489c = true;
            C7411b.m39083r().mo21702a("11.0.2.1739", "1");
        }
        return this.f28488b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.mab.d$a */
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
        C7411b.m39083r().mo21702a("11.0.2.1739", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        if (c5978b.m26210z() != null) {
            c5978b.m26210z().mo37334d();
        }
        if (C5101a.m23461a(c5978b.mo20774a())) {
            return false;
        }
        C4929a.m22560i().m22571a(C6784b.m34169g0().m34220c(), 0, true);
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_route_share"));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m29585a(boolean z10) {
        this.f28488b = z10;
    }
}
