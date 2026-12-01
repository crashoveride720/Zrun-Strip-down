package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.p159ui.routeguide.widget.C7060e;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.data.model.C5465h;
import com.baidu.navisdk.pronavi.data.model.C5469l;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5584c;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5531i extends C5429d {

    /* JADX INFO: renamed from: b */
    private b f26949b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26950c = C20228j.m95603a(e.f26966a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26951d = C20228j.m95603a(d.f26965a);

    /* JADX INFO: renamed from: e */
    private boolean f26952e;

    /* JADX INFO: renamed from: f */
    private int f26953f;

    /* JADX INFO: renamed from: g */
    private int f26954g;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.i$c */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26964a;

        static {
            int[] iArr = new int[C5469l.a.values().length];
            iArr[C5469l.a.EXIT.ordinal()] = 1;
            iArr[C5469l.a.ENTER.ordinal()] = 2;
            f26964a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.i$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f26965a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.i$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4749c<b>> {

        /* JADX INFO: renamed from: a */
        public static final e f26966a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<b> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m26907a(C6726d c6726d) {
        C5525g c5525g;
        C4750d<Boolean> c4750dM26874e;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "onChangeACEStatus:" + c6726d);
        }
        if (c6726d != null) {
            m26915f();
            if (c6726d.m33837a()) {
                return;
            }
            if (c6726d.m33839b() || c6726d.m33841c()) {
                this.f26953f = 1;
                C5978b c5978bM25963a = m25963a();
                if ((c5978bM25963a == null || (c5525g = (C5525g) c5978bM25963a.mo25969c(C5525g.class)) == null || (c4750dM26874e = c5525g.m26874e()) == null) ? false : C15526s.m79938b(c4750dM26874e.getValue(), Boolean.TRUE)) {
                    return;
                }
            }
            if (c6726d.m33839b()) {
                m26926l();
            }
            if (c6726d.m33841c()) {
                m26927m();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m26915f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "hideACELottieAnimator, " + this.f26949b);
        }
        m26898a(1);
    }

    /* JADX INFO: renamed from: g */
    private final void m26917g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "hideBeiDouLottieAnimator, " + this.f26949b);
        }
        m26898a(3);
        m26925k();
    }

    /* JADX INFO: renamed from: h */
    private final void m26919h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "hideLottieAnimator: " + m26931e().getValue());
        }
        if (m26931e().getValue() != null) {
            m26931e().setValue(null);
        }
    }

    /* JADX INFO: renamed from: i */
    private final boolean m26922i() {
        C5978b c5978bM25963a = m25963a();
        C5588d c5588d = c5978bM25963a != null ? (C5588d) c5978bM25963a.mo25969c(C5588d.class) : null;
        return c5588d != null && c5588d.m27260d() == 2;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m26924j() {
        Integer value = m26930d().getValue();
        return value != null && value.intValue() == 1;
    }

    /* JADX INFO: renamed from: k */
    private final void m26925k() {
        C5978b c5978bM25963a;
        C5458a c5458a;
        C1014a0<C6726d> c1014a0M26399f;
        C6726d value;
        C5469l c5469l;
        C4750d<C5469l.a> c4750dM26510b;
        C5469l.a value2;
        int i10 = this.f26953f;
        if (i10 == 2) {
            C5978b c5978bM25963a2 = m25963a();
            if (c5978bM25963a2 == null || (c5469l = (C5469l) c5978bM25963a2.m25968b(C5469l.class)) == null || (c4750dM26510b = c5469l.m26510b()) == null || (value2 = c4750dM26510b.getValue()) == null || value2 != C5469l.a.ENTER) {
                return;
            }
            m26899a(value2);
            return;
        }
        if (i10 != 1 || (c5978bM25963a = m25963a()) == null || (c5458a = (C5458a) c5978bM25963a.m25968b(C5458a.class)) == null || (c1014a0M26399f = c5458a.m26399f()) == null || (value = c1014a0M26399f.getValue()) == null || value.m33837a()) {
            return;
        }
        if (value.m33839b() || value.m33841c()) {
            m26907a(value);
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m26926l() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "showACEBlueLottieAnimator");
        }
        m26905a(this, "bluelottiledata.json", 1, false, 0L, 0, 0, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 504, null);
    }

    /* JADX INFO: renamed from: m */
    private final void m26927m() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "showACEGreenLottieAnimator");
        }
        m26905a(this, "greenlottiledata.json", 1, false, 0L, 0, 0, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 504, null);
    }

    /* JADX INFO: renamed from: n */
    private final void m26928n() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "showBeiDouLottieAnimator");
        }
        m26905a(this, "lottie/nsdk_beidou_guide_panel_anim.json", 3, false, 0L, 0, 0, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 480, null);
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5469l c5469l = (C5469l) c5978bM25963a.m25968b(C5469l.class);
            if (c5469l != null) {
                m26931e().addSource(c5469l.m26510b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.u0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5531i.m26900a(this.f27198a, (C5469l.a) obj);
                    }
                });
            }
            C5465h c5465h = (C5465h) c5978bM25963a.m25968b(C5465h.class);
            if (c5465h != null) {
                m26930d().addSource(c5465h.m26459b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.v0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5531i.m26911b(this.f27209a, (Integer) obj);
                    }
                });
            }
            C5458a c5458a = (C5458a) c5978bM25963a.m25968b(C5458a.class);
            if (c5458a != null) {
                m26931e().addSource(c5458a.m26399f(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.w0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5531i.m26902a(this.f27227a, (C6726d) obj);
                    }
                });
            }
            C5525g c5525g = (C5525g) c5978bM25963a.mo25969c(C5525g.class);
            if (c5525g != null) {
                m26931e().addSource(c5525g.m26874e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.x0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5531i.m26910b(this.f27231a, (Boolean) obj);
                    }
                });
            }
            C5618y c5618y = (C5618y) c5978bM25963a.mo25969c(C5618y.class);
            if (c5618y != null) {
                m26931e().addSource(c5618y.m27381d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.y0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5531i.m26901a(this.f27245a, (C5618y.b) obj);
                    }
                });
            }
            C5588d c5588d = (C5588d) c5978bM25963a.mo25969c(C5588d.class);
            if (c5588d != null) {
                m26930d().addSource(c5588d.m27261e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.z0
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5531i.m26904a(this.f27250a, (Integer) obj);
                    }
                });
            }
            C5584c c5584c = (C5584c) c5978bM25963a.mo25969c(C5584c.class);
            if (c5584c != null) {
                m26930d().addSource(c5584c.m27205g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.a1
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5531i.m26903a(this.f26833a, (Boolean) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<Integer> m26930d() {
        return (C4749c) this.f26951d.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C4749c<b> m26931e() {
        return (C4749c) this.f26950c.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.i$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private String f26955a;

        /* JADX INFO: renamed from: b */
        private int f26956b;

        /* JADX INFO: renamed from: c */
        private boolean f26957c;

        /* JADX INFO: renamed from: d */
        private long f26958d;

        /* JADX INFO: renamed from: e */
        private int f26959e;

        /* JADX INFO: renamed from: f */
        private int f26960f;

        /* JADX INFO: renamed from: g */
        private int f26961g;

        /* JADX INFO: renamed from: h */
        private float f26962h;

        /* JADX INFO: renamed from: i */
        private float f26963i;

        public b(String str, int i10, boolean z10, long j10, int i11, int i12, int i13, float f10, float f11) {
            str.getClass();
            this.f26955a = str;
            this.f26956b = i10;
            this.f26957c = z10;
            this.f26958d = j10;
            this.f26959e = i11;
            this.f26960f = i12;
            this.f26961g = i13;
            this.f26962h = f10;
            this.f26963i = f11;
        }

        /* JADX INFO: renamed from: a */
        public final void m26936a(String str) {
            str.getClass();
            this.f26955a = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m26940b(int i10) {
            this.f26959e = i10;
        }

        /* JADX INFO: renamed from: c */
        public final String m26941c() {
            return this.f26955a;
        }

        /* JADX INFO: renamed from: d */
        public final void m26944d(int i10) {
            this.f26956b = i10;
        }

        /* JADX INFO: renamed from: e */
        public final long m26945e() {
            return this.f26958d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f26955a, bVar.f26955a) && this.f26956b == bVar.f26956b && this.f26957c == bVar.f26957c && this.f26958d == bVar.f26958d && this.f26959e == bVar.f26959e && this.f26960f == bVar.f26960f && this.f26961g == bVar.f26961g && C15526s.m79938b(Float.valueOf(this.f26962h), Float.valueOf(bVar.f26962h)) && C15526s.m79938b(Float.valueOf(this.f26963i), Float.valueOf(bVar.f26963i));
        }

        /* JADX INFO: renamed from: f */
        public final int m26946f() {
            return this.f26959e;
        }

        /* JADX INFO: renamed from: g */
        public final int m26947g() {
            return this.f26960f;
        }

        /* JADX INFO: renamed from: h */
        public final int m26948h() {
            return this.f26956b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        public int hashCode() {
            int iHashCode = ((this.f26955a.hashCode() * 31) + Integer.hashCode(this.f26956b)) * 31;
            boolean z10 = this.f26957c;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return ((((((((((((iHashCode + r10) * 31) + Long.hashCode(this.f26958d)) * 31) + Integer.hashCode(this.f26959e)) * 31) + Integer.hashCode(this.f26960f)) * 31) + Integer.hashCode(this.f26961g)) * 31) + Float.hashCode(this.f26962h)) * 31) + Float.hashCode(this.f26963i);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m26949i() {
            return this.f26957c;
        }

        public String toString() {
            return "LottieAnimatorData(assertName=" + this.f26955a + ", type=" + this.f26956b + ", isShowInSimpleGuide=" + this.f26957c + ", intervalDuration=" + this.f26958d + ", repeatCount=" + this.f26959e + ", repeatMode=" + this.f26960f + ", fromType=" + this.f26961g + ", animSpeed=" + this.f26962h + ", animProgress=" + this.f26963i + ')';
        }

        /* JADX INFO: renamed from: b */
        public final float m26938b() {
            return this.f26962h;
        }

        /* JADX INFO: renamed from: c */
        public final void m26942c(int i10) {
            this.f26960f = i10;
        }

        /* JADX INFO: renamed from: d */
        public final int m26943d() {
            return this.f26961g;
        }

        /* JADX INFO: renamed from: b */
        public final void m26939b(float f10) {
            this.f26962h = f10;
        }

        /* JADX INFO: renamed from: a */
        public final void m26937a(boolean z10) {
            this.f26957c = z10;
        }

        /* JADX INFO: renamed from: a */
        public final void m26935a(long j10) {
            this.f26958d = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m26934a(int i10) {
            this.f26961g = i10;
        }

        /* JADX INFO: renamed from: a */
        public final float m26932a() {
            return this.f26963i;
        }

        /* JADX INFO: renamed from: a */
        public final void m26933a(float f10) {
            this.f26963i = f10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26902a(C5531i c5531i, C6726d c6726d) {
        c5531i.getClass();
        if (c5531i.m26922i()) {
            return;
        }
        c5531i.m26907a(c6726d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26901a(C5531i c5531i, C5618y.b bVar) {
        c5531i.getClass();
        bVar.getClass();
        c5531i.m26906a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26904a(C5531i c5531i, Integer num) {
        c5531i.getClass();
        Integer value = c5531i.m26930d().getValue();
        if (num != null && num.intValue() == 1) {
            if (value != null && value.intValue() == 2) {
                c5531i.m26909b(c5531i.f26954g);
                return;
            }
            return;
        }
        if (num != null && num.intValue() == 2) {
            if (value == null || value.intValue() != 2) {
                c5531i.f26954g = value != null ? value.intValue() : 0;
            }
            c5531i.m26909b(2);
            return;
        }
        if (num != null && num.intValue() == 3) {
            c5531i.m26909b(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26903a(C5531i c5531i, Boolean bool) {
        c5531i.getClass();
        Integer value = c5531i.m26930d().getValue();
        if (value != null) {
            c5531i.m26909b(value.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26900a(C5531i c5531i, C5469l.a aVar) {
        c5531i.getClass();
        if (c5531i.m26922i()) {
            return;
        }
        aVar.getClass();
        c5531i.m26899a(aVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m26899a(C5469l.a aVar) {
        C5525g c5525g;
        C4750d<Boolean> c4750dM26874e;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "onChangeIHighSpeedState:" + aVar);
        }
        int i10 = c.f26964a[aVar.ordinal()];
        if (i10 == 1) {
            m26898a(2);
            return;
        }
        if (i10 != 2) {
            return;
        }
        this.f26953f = 2;
        C5978b c5978bM25963a = m25963a();
        if ((c5978bM25963a == null || (c5525g = (C5525g) c5978bM25963a.mo25969c(C5525g.class)) == null || (c4750dM26874e = c5525g.m26874e()) == null) ? false : C15526s.m79938b(c4750dM26874e.getValue(), Boolean.TRUE)) {
            return;
        }
        m26905a(this, "bluelottiledata.json", 2, true, 480000L, 3, 0, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 480, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m26929a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "changeExitMainRoadGuidePanelVisible:" + z10 + ", " + this.f26949b + ", " + this.f26952e);
        }
        if (z10 == this.f26952e) {
            return;
        }
        this.f26952e = z10;
        if (z10) {
            m26919h();
            return;
        }
        b bVar = this.f26949b;
        if (bVar != null) {
            m26908a(bVar.m26941c(), bVar.m26948h(), bVar.m26949i(), bVar.m26945e(), bVar.m26946f(), bVar.m26947g(), bVar.m26943d(), bVar.m26938b(), bVar.m26932a());
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26906a(C5618y.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "onChangeSpeedState: " + bVar);
        }
        if (bVar.m27397g() && bVar.m27398h()) {
            m26908a("https://lbsnavi.cdn.bcebos.com/base/online/20230817143219/guide.json", 4, false, 500L, -1, 1, C7060e.b.f34399a.m37727b(), 0.63f, 0.3f);
        } else {
            m26898a(4);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26898a(int i10) {
        b value = m26931e().getValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "exitLottieAnimator:" + i10 + ", " + this.f26949b + ", showed:" + value);
        }
        b bVar = this.f26949b;
        if (bVar == null || bVar.m26948h() != i10) {
            return;
        }
        this.f26949b = null;
        if (value != null) {
            m26931e().setValue(null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26905a(C5531i c5531i, String str, int i10, boolean z10, long j10, int i11, int i12, int i13, float f10, float f11, int i14, Object obj) {
        c5531i.m26908a(str, i10, z10, (i14 & 8) != 0 ? 0L : j10, (i14 & 16) != 0 ? -1 : i11, (i14 & 32) != 0 ? 1 : i12, (i14 & 64) != 0 ? C7060e.b.f34399a.m37726a() : i13, (i14 & 128) != 0 ? 1.0f : f10, (i14 & 256) != 0 ? 0.0f : f11);
    }

    /* JADX INFO: renamed from: a */
    private final void m26908a(String str, int i10, boolean z10, long j10, int i11, int i12, int i13, float f10, float f11) {
        b bVar = this.f26949b;
        if (bVar == null) {
            this.f26949b = new b(str, i10, z10, j10, i11, i12, i13, f10, f11);
        } else {
            bVar.m26936a(str);
            bVar.m26940b(i11);
            bVar.m26942c(i12);
            bVar.m26937a(z10);
            bVar.m26944d(i10);
            bVar.m26935a(j10);
            bVar.m26934a(i13);
            bVar.m26939b(f10);
            bVar.m26933a(f11);
        }
        if ((!z10 && m26924j()) || (this.f26952e && i10 != 4)) {
            m26919h();
        } else {
            m26931e().setValue(this.f26949b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m26911b(C5531i c5531i, Integer num) {
        c5531i.getClass();
        num.getClass();
        c5531i.m26909b(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m26910b(C5531i c5531i, Boolean bool) {
        c5531i.getClass();
        bool.getClass();
        c5531i.m26912b(bool.booleanValue());
    }

    /* JADX INFO: renamed from: b */
    private final void m26912b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "onChangeBeiDouStatus:" + z10);
        }
        if (z10) {
            m26928n();
        } else {
            m26917g();
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m26909b(int i10) {
        b value;
        C5978b c5978bM25963a;
        Integer value2 = m26930d().getValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieViewVM", "updateGuidePanelMode: " + value2 + " -> " + i10 + "; " + this.f26952e);
        }
        if (value2 == null || value2.intValue() != i10 || ((c5978bM25963a = m25963a()) != null && c5978bM25963a.m26182G())) {
            m26930d().setValue(Integer.valueOf(i10));
        }
        if (this.f26949b == null || this.f26952e) {
            return;
        }
        if (i10 == 1) {
            if (m26931e().getValue() != null && (value = m26931e().getValue()) != null && !value.m26949i()) {
                m26931e().setValue(null);
                return;
            } else {
                m26931e().setValue(this.f26949b);
                return;
            }
        }
        m26931e().setValue(this.f26949b);
    }
}
