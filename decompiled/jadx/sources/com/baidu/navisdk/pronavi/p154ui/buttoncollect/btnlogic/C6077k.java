package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.os.CountDownTimer;
import android.view.View;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.pronavi.p154ui.naviplay.C6250a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C6077k extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    private boolean f28473b;

    /* JADX INFO: renamed from: c */
    private C5978b f28474c;

    /* JADX INFO: renamed from: d */
    public CountDownTimer f28475d;

    /* JADX INFO: renamed from: e */
    private int f28476e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f28477f = C20228j.m95603a(b.f28478a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.k$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C6250a> {

        /* JADX INFO: renamed from: a */
        public static final b f28478a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6250a invoke() {
            return new C6250a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.k$c */
    public static final class c extends CountDownTimer {
        public c(long j10) {
            super(j10, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C6077k.this.f28473b = false;
            C5978b c5978b = C6077k.this.f28474c;
            if (c5978b == null) {
                C15526s.m79949m("rgUiContext");
                c5978b = null;
            }
            C6085b c6085b = (C6085b) c5978b.mo25969c(C6085b.class);
            if (c6085b != null) {
                c6085b.m29648c(false);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
        }
    }

    static {
        new a(null);
    }

    public C6077k(C5978b c5978b) {
        this.f28476e = 60000;
        if (c5978b != null) {
            this.f28474c = c5978b;
        }
        if (C5044f.m23195c().f24119c.f24278Z != 0) {
            this.f28476e = C5044f.m23195c().f24119c.f24278Z;
        }
        if (BNCommSettingManager.getInstance().getVoiceMode() != 2 || C6378a.f29433a.m31110k()) {
            return;
        }
        m29571a(true);
    }

    /* JADX INFO: renamed from: h */
    private final C6250a m29567h() {
        return (C6250a) this.f28477f.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final void m29568i() {
        m29570a(new c(this.f28476e));
        m29572g().start();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        C4750d<Integer> c4750dM26681c;
        Integer value;
        c5978b.getClass();
        view.getClass();
        if (C7086h.m37839a()) {
            return false;
        }
        C5978b c5978b2 = this.f28474c;
        if (c5978b2 == null) {
            C15526s.m79949m("rgUiContext");
            c5978b2 = null;
        }
        C5484y c5484y = (C5484y) c5978b2.m25968b(C5484y.class);
        boolean z10 = (c5484y == null || (c4750dM26681c = c5484y.m26681c()) == null || (value = c4750dM26681c.getValue()) == null || value.intValue() != 2) ? false : true;
        InterfaceC7030a interfaceC7030aM26210z = c5978b.m26210z();
        if (interfaceC7030aM26210z != null) {
            int i10 = z10 ? 0 : 2;
            interfaceC7030aM26210z.mo37326a(6, 0, i10, null);
            if (z10) {
                C7411b.m39083r().mo21702a("11.0.9.1785", "a0");
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_play"));
            } else {
                C7411b.m39083r().mo21702a("11.0.9.1785", "a1");
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_quiet"));
            }
            m29567h().m30519a(i10, c5978b);
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final CountDownTimer m29572g() {
        CountDownTimer countDownTimer = this.f28475d;
        if (countDownTimer != null) {
            return countDownTimer;
        }
        C15526s.m79949m("countDownTimer");
        return null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29570a(CountDownTimer countDownTimer) {
        countDownTimer.getClass();
        this.f28475d = countDownTimer;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        return this.f28473b;
    }

    /* JADX INFO: renamed from: a */
    public final void m29571a(boolean z10) {
        C4750d<Integer> c4750dM26681c;
        Integer value;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGVoiceQuiteBtnLogic", "updateState: " + z10);
        }
        if (!this.f28473b && z10) {
            m29568i();
            C7411b.m39083r().m39089b("11.0.9.1784");
            C5978b c5978b = this.f28474c;
            if (c5978b == null) {
                C15526s.m79949m("rgUiContext");
                c5978b = null;
            }
            C5484y c5484y = (C5484y) c5978b.m25968b(C5484y.class);
            if (c5484y != null && (c4750dM26681c = c5484y.m26681c()) != null && (value = c4750dM26681c.getValue()) != null) {
                m29569a(value.intValue());
            }
        }
        this.f28473b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m29569a(int i10) {
        C6083a c6083aM29532a = m29532a();
        if (c6083aM29532a != null) {
            if (i10 == 2) {
                c6083aM29532a.m29592b(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_red);
                c6083aM29532a.m29597c("静音");
                c6083aM29532a.m29601e(C4662R.color.bnav_rg_navi_play_quite_color);
            } else {
                c6083aM29532a.m29592b(C4662R.drawable.nsdk_drawable_rg_cp_voice_open_off);
                c6083aM29532a.m29597c("播报");
                c6083aM29532a.m29601e(C4662R.color.nsdk_cl_text_h);
            }
        }
    }
}
