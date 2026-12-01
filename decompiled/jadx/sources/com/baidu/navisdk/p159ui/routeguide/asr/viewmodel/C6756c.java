package com.baidu.navisdk.p159ui.routeguide.asr.viewmodel;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.model.asr.C4865a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5459b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p687vo.C19614g0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6756c extends C5429d {

    /* JADX INFO: renamed from: b */
    private C6758e f31983b;

    /* JADX INFO: renamed from: c */
    private C6754a f31984c;

    /* JADX INFO: renamed from: d */
    private final C4749c<C6757d> f31985d = new C4749c<>();

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f31986e = C20228j.m95603a(d.f31990a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f31987f = C20228j.m95603a(c.f31989a);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.c$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31988a;

        static {
            int[] iArr = new int[EnumC6760g.values().length];
            iArr[EnumC6760g.START.ordinal()] = 1;
            iArr[EnumC6760g.PLAY.ordinal()] = 2;
            iArr[EnumC6760g.MUTIPLY_PLAY.ordinal()] = 3;
            iArr[EnumC6760g.LISTEN.ordinal()] = 4;
            iArr[EnumC6760g.RECOGNIZE.ordinal()] = 5;
            iArr[EnumC6760g.RELISTEN.ordinal()] = 6;
            iArr[EnumC6760g.REJECT.ordinal()] = 7;
            f31988a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C1014a0<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final c f31989a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Integer> invoke() {
            return new C1014a0<>(1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C1014a0<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final d f31990a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Boolean> invoke() {
            return new C1014a0<>(Boolean.FALSE);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m33999a(boolean z10, C6759f c6759f) {
        C4749c<C6757d> c4749c = this.f31985d;
        if (!z10) {
            C6757d c6757d = new C6757d(C6757d.b.NORMAL_TEXT, null, null, 0, null, false, null, false, false, 510, null);
            if (c6759f.m34055d() == EnumC6760g.MUTIPLY_PLAY) {
                c6757d.m34028b(String.valueOf(c6759f.m34054c()));
            } else {
                c6757d.m34028b(String.valueOf(c6759f.m34053b()));
                c6757d.m34031c(true);
            }
            c6757d.m34026a(true);
            c6757d.m34029b(C6784b.m34169g0().m34182L());
            c4749c.setValue(c6757d);
            return;
        }
        C6757d c6757d2 = new C6757d(C6757d.b.MINI_TEXT, null, null, 0, null, false, null, false, false, 510, null);
        if (c6759f.m34055d() == EnumC6760g.MUTIPLY_PLAY) {
            c6757d2.m34028b(String.valueOf(c6759f.m34054c()));
            c6757d2.m34022a(C7080b.m37796b(C4662R.color.xd_duplex_text_black));
        } else {
            c6757d2.m34028b(String.valueOf(c6759f.m34053b()));
            c6757d2.m34022a(C7080b.m37796b(C4662R.color.xd_duplex_text_gray));
            c6757d2.m34031c(true);
        }
        c6757d2.m34026a(true);
        c6757d2.m34029b(C6784b.m34169g0().m34182L());
        c4749c.setValue(c6757d2);
    }

    /* JADX INFO: renamed from: b */
    private final void m34003b(boolean z10, boolean z11, String str) {
        if (z10) {
            C4749c<C6757d> c4749c = this.f31985d;
            if (z11) {
                C6757d c6757d = new C6757d(C6757d.b.MINI_TEXT, null, null, 0, null, false, null, false, false, 510, null);
                c6757d.m34028b(str != null ? str : "");
                c6757d.m34022a(C7080b.m37796b(C4662R.color.xd_duplex_text_gray));
                c4749c.setValue(c6757d);
                return;
            }
            C6757d c6757d2 = new C6757d(C6757d.b.NORMAL_TEXT, null, null, 0, null, false, null, false, false, 510, null);
            c6757d2.m34028b(str != null ? str : "");
            c6757d2.m34022a(C7080b.m37796b(C4662R.color.xd_text_gray));
            c4749c.setValue(c6757d2);
            return;
        }
        C4749c<C6757d> c4749c2 = this.f31985d;
        if (z11) {
            C6757d c6757d3 = new C6757d(C6757d.b.MINI_TEXT, null, null, 0, null, false, null, false, false, 510, null);
            c6757d3.m34028b(str != null ? str : "");
            c6757d3.m34022a(C7080b.m37796b(C4662R.color.xd_duplex_text_gray));
            c4749c2.setValue(c6757d3);
            return;
        }
        C6757d c6757d4 = new C6757d(C6757d.b.NORMAL_TEXT, null, null, 0, null, false, null, false, false, 510, null);
        c6757d4.m34028b(str != null ? str : "");
        c6757d4.m34022a(C7080b.m37796b(C4662R.color.xd_text_gray));
        c4749c2.setValue(c6757d4);
    }

    /* JADX INFO: renamed from: g */
    private final C6759f m34007g() {
        C5459b c5459b;
        C4747a<C6759f> c4747aM26402c;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5459b = (C5459b) c5978bM25963a.m25968b(C5459b.class)) == null || (c4747aM26402c = c5459b.m26402c()) == null) {
            return null;
        }
        return c4747aM26402c.getValue();
    }

    /* JADX INFO: renamed from: h */
    private final C1014a0<Integer> m34009h() {
        return (C1014a0) this.f31987f.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final C1014a0<Boolean> m34010i() {
        return (C1014a0) this.f31986e.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final boolean m34011j() {
        return C4338e.m19198E().m19255p();
    }

    /* JADX INFO: renamed from: k */
    private final boolean m34012k() {
        return C15526s.m79938b(m34010i().getValue(), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: l */
    private final void m34013l() {
        C4865a c4865aM33980a;
        C4865a c4865aM33980a2;
        C6759f c6759fM34007g = m34007g();
        if (c6759fM34007g != null) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNVoiceViewModel", "newStatus, event = " + m34007g() + " , isMini = " + m34012k() + ", isDuplex = " + m34011j());
            }
            String str = null;
            switch (b.f31988a[c6759fM34007g.m34055d().ordinal()]) {
                case 1:
                    m33998a(String.valueOf(c6759fM34007g.m34053b()), String.valueOf(c6759fM34007g.m34052a()));
                    break;
                case 2:
                    if (c6759fM34007g.m34056e() != null) {
                        m33996a(c6759fM34007g);
                    } else {
                        boolean zM34011j = m34011j();
                        boolean zM34012k = m34012k();
                        C6754a c6754a = this.f31984c;
                        if (c6754a != null && (c4865aM33980a = c6754a.m33980a()) != null) {
                            str = c4865aM33980a.f22930b;
                        }
                        m34000a(zM34011j, zM34012k, String.valueOf(str));
                    }
                    break;
                case 3:
                    m33997a(c6759fM34007g, m34011j(), m34012k());
                    break;
                case 4:
                    m33999a(m34012k(), c6759fM34007g);
                    break;
                case 5:
                    m33999a(m34012k(), c6759fM34007g);
                    break;
                case 6:
                    boolean zM34011j2 = m34011j();
                    boolean zM34012k2 = m34012k();
                    C6754a c6754a2 = this.f31984c;
                    if (c6754a2 != null && (c4865aM33980a2 = c6754a2.m33980a()) != null) {
                        str = c4865aM33980a2.f22930b;
                    }
                    m34003b(zM34011j2, zM34012k2, String.valueOf(str));
                    break;
                case 7:
                    m34014m();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m34014m() {
        boolean zM34012k = m34012k();
        C4749c<C6757d> c4749c = this.f31985d;
        if (zM34012k) {
            C6757d c6757d = new C6757d(C6757d.b.MINI_TEXT, null, null, 0, null, false, null, false, false, 510, null);
            C6759f c6759fM34007g = m34007g();
            c6757d.m34028b(String.valueOf(c6759fM34007g != null ? c6759fM34007g.m34053b() : null));
            c6757d.m34022a(C7080b.m37796b(C4662R.color.xd_duplex_text_gray));
            c6757d.m34029b(C6784b.m34169g0().m34182L());
            c6757d.m34024a(C6757d.a.REJECT);
            c6757d.m34026a(true);
            c4749c.setValue(c6757d);
            return;
        }
        C6757d c6757d2 = new C6757d(C6757d.b.NORMAL_TEXT, null, null, 0, null, false, null, false, false, 510, null);
        C6759f c6759fM34007g2 = m34007g();
        c6757d2.m34028b(String.valueOf(c6759fM34007g2 != null ? c6759fM34007g2.m34053b() : null));
        c6757d2.m34022a(C7080b.m37796b(C4662R.color.xd_text_gray));
        c6757d2.m34029b(C6784b.m34169g0().m34182L());
        c6757d2.m34024a(C6757d.a.REJECT);
        c6757d2.m34026a(true);
        c4749c.setValue(c6757d2);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<Boolean> m34019e() {
        return m34010i();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1063x<Integer> m34020f() {
        return m34009h();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<C6757d> m34018d() {
        return this.f31985d;
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        C5459b c5459b;
        C4747a<C6759f> c4747aM26402c;
        super.mo25965a(c5978b);
        c5978b.getClass();
        C6758e c6758e = new C6758e(c5978b);
        this.f31983b = c6758e;
        c6758e.m34051e();
        C6754a c6754a = new C6754a(c5978b);
        this.f31984c = c6754a;
        c6754a.m33984d();
        C4749c<C6757d> c4749c = this.f31985d;
        C6758e c6758e2 = this.f31983b;
        c6758e2.getClass();
        c4749c.addSource(c6758e2.m34048b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.asr.viewmodel.i
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6756c.m33993a(this.f32037a, (C4865a) obj);
            }
        });
        C4749c<C6757d> c4749c2 = this.f31985d;
        C6754a c6754a2 = this.f31984c;
        c6754a2.getClass();
        c4749c2.addSource(c6754a2.m33982b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.asr.viewmodel.j
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6756c.m34002b(this.f32038a, (C4865a) obj);
            }
        });
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null && (c5459b = (C5459b) c5978bM25963a.m25968b(C5459b.class)) != null && (c4747aM26402c = c5459b.m26402c()) != null) {
            this.f31985d.addSource(c4747aM26402c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.asr.viewmodel.k
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6756c.m33994a(this.f32039a, (C6759f) obj);
                }
            });
        }
        this.f31985d.addSource(m34010i(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.asr.viewmodel.l
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6756c.m33995a(this.f32040a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private final void m34001b(C4865a c4865a) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVoiceViewModel", "newWakeUpRecommend, model = " + c4865a);
        }
        if (c4865a != null) {
            String str = c4865a.f22930b;
            str.getClass();
            String str2 = c4865a.f22935g;
            str2.getClass();
            m33998a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m34002b(C6756c c6756c, C4865a c4865a) {
        c6756c.getClass();
        c6756c.m33992a(c4865a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33993a(C6756c c6756c, C4865a c4865a) {
        c6756c.getClass();
        c6756c.m34001b(c4865a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33994a(C6756c c6756c, C6759f c6759f) {
        c6756c.getClass();
        c6756c.m34013l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33995a(C6756c c6756c, Boolean bool) {
        c6756c.getClass();
        c6756c.m34013l();
    }

    /* JADX INFO: renamed from: a */
    private final void m33992a(C4865a c4865a) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVoiceViewModel", "newOrderRecommend, model = " + c4865a + ", " + m34011j() + ", " + m34012k());
        }
        if (c4865a != null) {
            m34003b(m34011j(), m34012k(), c4865a.f22930b);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m33996a(C6759f c6759f) {
        C4749c<C6757d> c4749c = this.f31985d;
        C6757d c6757d = new C6757d(C6757d.b.PLAY_WITH_VIEW, null, null, 0, null, false, null, false, false, 510, null);
        c6757d.m34023a(c6759f.m34056e());
        c4749c.setValue(c6757d);
    }

    /* JADX INFO: renamed from: a */
    private final void m33997a(C6759f c6759f, boolean z10, boolean z11) {
        C4865a c4865aM33980a;
        String strM34054c = c6759f.m34054c();
        if (strM34054c != null && !C19614g0.m93923o0(strM34054c)) {
            m33999a(z11, c6759f);
        } else {
            C6754a c6754a = this.f31984c;
            m34000a(z10, z11, String.valueOf((c6754a == null || (c4865aM33980a = c6754a.m33980a()) == null) ? null : c4865aM33980a.f22930b));
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m34000a(boolean z10, boolean z11, String str) {
        if (z10) {
            C4749c<C6757d> c4749c = this.f31985d;
            if (z11) {
                C6757d c6757d = new C6757d(C6757d.b.MINI_TEXT, null, null, 0, null, false, null, false, false, 510, null);
                c6757d.m34028b(str);
                c6757d.m34022a(C7080b.m37796b(C4662R.color.xd_duplex_text_gray));
                c4749c.setValue(c6757d);
                return;
            }
            C6757d c6757d2 = new C6757d(C6757d.b.NORMAL_TEXT, null, null, 0, null, false, null, false, false, 510, null);
            c6757d2.m34028b(str);
            c6757d2.m34022a(C7080b.m37796b(C4662R.color.xd_text_gray));
            c4749c.setValue(c6757d2);
            return;
        }
        C4749c<C6757d> c4749c2 = this.f31985d;
        if (z11) {
            c4749c2.setValue(new C6757d(C6757d.b.EMPTY, null, null, 0, null, false, null, false, false, 510, null));
            return;
        }
        C6757d c6757d3 = new C6757d(C6757d.b.NORMAL_TEXT, null, null, 0, null, false, null, false, false, 510, null);
        c6757d3.m34028b("小度正在说");
        c6757d3.m34022a(C7080b.m37796b(C4662R.color.xd_text_gray));
        c4749c2.setValue(c6757d3);
    }

    /* JADX INFO: renamed from: a */
    private final void m33998a(String str, String str2) {
        boolean zM34012k = m34012k();
        C4749c<C6757d> c4749c = this.f31985d;
        if (zM34012k) {
            C6757d c6757d = new C6757d(C6757d.b.MINI_TEXT, null, null, 0, null, false, null, false, false, 510, null);
            c6757d.m34028b("");
            c4749c.setValue(c6757d);
        } else {
            C6757d c6757d2 = new C6757d(C6757d.b.TWO_LINE_RECOMMEND, null, null, 0, null, false, null, false, false, 510, null);
            c6757d2.m34028b(str);
            c6757d2.m34025a(str2);
            c6757d2.m34031c(true);
            c4749c.setValue(c6757d2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m34017a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVoiceViewModel", "useMiniBar: mini = " + z10);
        }
        m34010i().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: a */
    public final void m34015a(int i10) {
        m34009h().setValue(Integer.valueOf(i10));
    }
}
