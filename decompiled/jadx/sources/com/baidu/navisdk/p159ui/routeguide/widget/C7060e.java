package com.baidu.navisdk.p159ui.routeguide.widget;

import android.animation.Animator;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.navisdk.util.common.C7291t0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C7060e {

    /* JADX INFO: renamed from: a */
    private LottieAnimationView f34383a;

    /* JADX INFO: renamed from: b */
    private final String f34384b;

    /* JADX INFO: renamed from: c */
    private String f34385c;

    /* JADX INFO: renamed from: d */
    private long f34386d;

    /* JADX INFO: renamed from: e */
    private int f34387e;

    /* JADX INFO: renamed from: f */
    private int f34388f;

    /* JADX INFO: renamed from: g */
    private int f34389g;

    /* JADX INFO: renamed from: h */
    private boolean f34390h;

    /* JADX INFO: renamed from: i */
    private String f34391i;

    /* JADX INFO: renamed from: j */
    private float f34392j;

    /* JADX INFO: renamed from: k */
    private float f34393k;

    /* JADX INFO: renamed from: l */
    private boolean f34394l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f34395m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC20227i f34396n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC20227i f34397o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC20227i f34398p;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$b */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final a f34399a = a.f34400a;

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$b$a */
        public static final class a {

            /* JADX INFO: renamed from: b */
            private static final int f34401b = 0;

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ a f34400a = new a();

            /* JADX INFO: renamed from: c */
            private static final int f34402c = 1;

            private a() {
            }

            /* JADX INFO: renamed from: a */
            public final int m37726a() {
                return f34401b;
            }

            /* JADX INFO: renamed from: b */
            public final int m37727b() {
                return f34402c;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$c$a */
        public static final class a implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C7060e f34404a;

            public a(C7060e c7060e) {
                this.f34404a = c7060e;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                animator.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", this.f34404a.f34384b + " onAnimationCancel");
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animator.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", this.f34404a.f34384b + " onAnimationEnd");
                }
                this.f34404a.m37722j();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                animator.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", this.f34404a.f34384b + " onAnimationRepeat");
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                animator.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", this.f34404a.f34384b + " onAnimationStart");
                }
                this.f34404a.f34394l = true;
                this.f34404a.m37712c();
            }
        }

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C7060e.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C7291t0> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C7291t0 invoke() {
            return new C7291t0("LottieAnimatorIntervalHolder" + C7060e.this.f34384b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C7291t0.b> {
        public e() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m37728a(C7060e c7060e, int i10) {
            LottieAnimationView lottieAnimationView;
            c7060e.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "TimerCallBack:" + i10 + ' ');
            }
            if (c7060e.f34385c == null || (lottieAnimationView = c7060e.f34383a) == null) {
                return;
            }
            lottieAnimationView.m10707t();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C7291t0.b invoke() {
            final C7060e c7060e = C7060e.this;
            return new C7291t0.b() { // from class: com.baidu.navisdk.ui.routeguide.widget.g
                @Override // com.baidu.navisdk.util.common.C7291t0.b
                public final void onTick(int i10) {
                    C7060e.e.m37728a(c7060e, i10);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$f$a */
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C7060e f34408a;

            public a(C7060e c7060e) {
                this.f34408a = c7060e;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                view.getClass();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                view.getClass();
                this.f34408a.m37720h();
            }
        }

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C7060e.this);
        }
    }

    static {
        new a(null);
    }

    public C7060e(LottieAnimationView lottieAnimationView, String str) {
        str.getClass();
        this.f34383a = lottieAnimationView;
        this.f34384b = str;
        this.f34387e = -1;
        this.f34388f = 1;
        this.f34389g = b.f34399a.m37726a();
        this.f34391i = "";
        this.f34392j = 1.0f;
        this.f34394l = true;
        this.f34395m = C20228j.m95603a(new f());
        m37709b();
        this.f34396n = C20228j.m95603a(new e());
        this.f34397o = C20228j.m95603a(new d());
        this.f34398p = C20228j.m95603a(new c());
    }

    /* JADX INFO: renamed from: b */
    private final void m37710b(String str, long j10, int i10, int i11, int i12, float f10, float f11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "showLottieAnimatorInner: " + str + ", " + j10 + ", " + i10 + ", " + i11);
        }
        this.f34394l = true;
        m37712c();
        LottieAnimationView lottieAnimationView = this.f34383a;
        if (lottieAnimationView != null) {
            if (!this.f34390h || !C15526s.m79938b(this.f34391i, str)) {
                this.f34390h = true;
                this.f34391i = str;
                b.a aVar = b.f34399a;
                if (i12 != aVar.m37726a() && i12 == aVar.m37727b()) {
                    lottieAnimationView.setAnimationFromUrl(str);
                } else {
                    lottieAnimationView.setAnimation(str);
                }
            }
            lottieAnimationView.setRepeatCount(i10);
            lottieAnimationView.setRepeatMode(i11);
            lottieAnimationView.setSpeed(f10);
            lottieAnimationView.setProgress(f11);
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.m10707t();
            if (j10 <= 0 || i10 == -1) {
                return;
            }
            lottieAnimationView.m10696i(m37713d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m37712c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "cancelCountDown: ");
        }
        m37715e().m38301a();
    }

    /* JADX INFO: renamed from: d */
    private final Animator.AnimatorListener m37713d() {
        return (Animator.AnimatorListener) this.f34398p.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final C7291t0 m37715e() {
        return (C7291t0) this.f34397o.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final C7291t0.b m37717f() {
        return (C7291t0.b) this.f34396n.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final View.OnAttachStateChangeListener m37719g() {
        return (View.OnAttachStateChangeListener) this.f34395m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m37720h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "onDestroy: ");
        }
        m37723a();
        m37715e().m38305b();
        LottieAnimationView lottieAnimationView = this.f34383a;
        if (lottieAnimationView != null) {
            lottieAnimationView.removeOnAttachStateChangeListener(m37719g());
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m37721i() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "removeLottieAnimator: " + this.f34383a);
        }
        this.f34385c = null;
        this.f34390h = false;
        this.f34391i = "";
        this.f34387e = -1;
        this.f34388f = 1;
        this.f34389g = b.f34399a.m37726a();
        this.f34392j = 1.0f;
        this.f34393k = LlmConfig.TEMPERATURE_MIN;
        LottieAnimationView lottieAnimationView = this.f34383a;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.m10698k();
            lottieAnimationView.clearAnimation();
            lottieAnimationView.setImageResource(0);
            lottieAnimationView.m10708u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m37722j() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "startCountDown: " + this.f34394l);
        }
        m37712c();
        if (this.f34394l) {
            C7291t0 c7291t0M37715e = m37715e();
            c7291t0M37715e.m38304a(m37717f());
            c7291t0M37715e.m38303a(this.f34386d);
            c7291t0M37715e.m38302a(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m37724a(LottieAnimationView lottieAnimationView, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "onLottieViewChange: lottieView = " + lottieAnimationView);
        }
        if (C15526s.m79938b(lottieAnimationView, this.f34383a)) {
            return;
        }
        m37721i();
        LottieAnimationView lottieAnimationView2 = this.f34383a;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.removeOnAttachStateChangeListener(m37719g());
        }
        this.f34383a = lottieAnimationView;
        m37709b();
        String str = this.f34385c;
        if (str != null) {
            int i10 = z10 ? this.f34387e : 0;
            str.getClass();
            m37710b(str, this.f34386d, i10, this.f34388f, this.f34389g, this.f34392j, this.f34393k);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m37725a(String str, long j10, int i10, int i11, int i12, float f10, float f11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "showLottieAnimator1: " + str + ", " + j10);
        }
        if (str != null && str.length() != 0) {
            this.f34385c = str;
            this.f34386d = j10;
            this.f34387e = i10;
            this.f34388f = i11;
            this.f34389g = i12;
            this.f34392j = f10;
            this.f34393k = f11;
            m37710b(str, j10, i10, i11, i12, f10, f11);
            return;
        }
        m37723a();
    }

    /* JADX INFO: renamed from: a */
    public final void m37723a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNLottieAnimatorIntervalHolder", "hideLottieAnimator: ");
        }
        this.f34394l = false;
        m37712c();
        m37721i();
    }

    /* JADX INFO: renamed from: b */
    private final void m37709b() {
        LottieAnimationView lottieAnimationView = this.f34383a;
        if (lottieAnimationView != null) {
            lottieAnimationView.addOnAttachStateChangeListener(m37719g());
        }
    }
}
