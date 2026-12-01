package com.baidu.navisdk.pronavi.p154ui.speed.helper;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6362a {

    /* JADX INFO: renamed from: a */
    private final View f29342a;

    /* JADX INFO: renamed from: b */
    private final View f29343b;

    /* JADX INFO: renamed from: c */
    private final View f29344c;

    /* JADX INFO: renamed from: d */
    private boolean f29345d;

    /* JADX INFO: renamed from: e */
    private boolean f29346e;

    /* JADX INFO: renamed from: f */
    private boolean f29347f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f29348g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC20227i f29349h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f29350i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f29351j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20227i f29352k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC20227i f29353l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f29354m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC20227i f29355n;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final b f29356a = new b();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$b$a */
        public static final class a implements Animation.AnimationListener {
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<RotateAnimation> {

        /* JADX INFO: renamed from: a */
        public static final c f29357a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final RotateAnimation invoke() {
            RotateAnimation rotateAnimation = new RotateAnimation(LlmConfig.TEMPERATURE_MIN, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setRepeatCount(2);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            return rotateAnimation;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$d$a */
        public static final class a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6362a f29359a;

            public a(C6362a c6362a) {
                this.f29359a = c6362a;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (this.f29359a.f29345d) {
                    this.f29359a.m30978q();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6362a.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<RotateAnimation> {

        /* JADX INFO: renamed from: a */
        public static final e f29360a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final RotateAnimation invoke() {
            RotateAnimation rotateAnimation = new RotateAnimation(LlmConfig.TEMPERATURE_MIN, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setRepeatCount(0);
            rotateAnimation.setDuration(2000L);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            return rotateAnimation;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$f$a */
        public static final class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6362a f29362a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6362a c6362a) {
                super("BN3DSpeedAnimation", null);
                this.f29362a = c6362a;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "mAutoHideRunnable: ");
                }
                if (!this.f29362a.f29345d) {
                    return null;
                }
                C6362a c6362a = this.f29362a;
                c6362a.m30963a(c6362a.m30971j());
                return null;
            }
        }

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6362a.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$g$a */
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6362a f29364a;

            public a(C6362a c6362a) {
                this.f29364a = c6362a;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                view.getClass();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                view.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BN3DSpeedAnimationHelper", ":onViewDetachedFromWindow ");
                }
                this.f29364a.m30980b();
                this.f29364a.m30979a();
                this.f29364a.m30981c();
            }
        }

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6362a.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final h f29365a = new h();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$h$a */
        public static final class a implements Animation.AnimationListener {
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<ScaleAnimation> {

        /* JADX INFO: renamed from: a */
        public static final i f29366a = new i();

        public i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final ScaleAnimation invoke() {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.88f, 1.0f, 0.88f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setRepeatMode(2);
            scaleAnimation.setRepeatCount(-1);
            return scaleAnimation;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final j f29367a = new j();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$j$a */
        public static final class a implements Animation.AnimationListener {
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$k */
    public static final class k extends AbstractC15528u implements InterfaceC16556a<AlphaAnimation> {

        /* JADX INFO: renamed from: a */
        public static final k f29368a = new k();

        public k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final AlphaAnimation invoke() {
            AlphaAnimation alphaAnimation = new AlphaAnimation(LlmConfig.TEMPERATURE_MIN, 1.0f);
            alphaAnimation.setDuration(500L);
            alphaAnimation.setRepeatMode(2);
            alphaAnimation.setRepeatCount(-1);
            return alphaAnimation;
        }
    }

    static {
        new a(null);
    }

    public C6362a(View view, View view2, View view3) {
        view.getClass();
        view2.getClass();
        view3.getClass();
        this.f29342a = view;
        this.f29343b = view2;
        this.f29344c = view3;
        C20228j.m95603a(c.f29357a);
        this.f29348g = C20228j.m95603a(e.f29360a);
        this.f29349h = C20228j.m95603a(i.f29366a);
        this.f29350i = C20228j.m95603a(k.f29368a);
        C20228j.m95603a(b.f29356a);
        this.f29351j = C20228j.m95603a(new d());
        this.f29352k = C20228j.m95603a(h.f29365a);
        this.f29353l = C20228j.m95603a(j.f29367a);
        this.f29354m = C20228j.m95603a(new f());
        this.f29355n = C20228j.m95603a(new g());
        m30968g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30963a(Animation animation) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("innerStartAnimation: ");
            sb2.append(this.f29345d || this.f29346e);
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", sb2.toString());
        }
        if (this.f29345d || this.f29346e) {
            this.f29343b.startAnimation(animation);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30968g() {
        this.f29342a.addOnAttachStateChangeListener(m30973l());
    }

    /* JADX INFO: renamed from: h */
    private final void m30969h() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) m30972k(), true);
    }

    /* JADX INFO: renamed from: i */
    private final Animation.AnimationListener m30970i() {
        return (Animation.AnimationListener) this.f29351j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final Animation m30971j() {
        return (Animation) this.f29348g.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final AbstractC7421f<String, String> m30972k() {
        return (AbstractC7421f) this.f29354m.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final View.OnAttachStateChangeListener m30973l() {
        return (View.OnAttachStateChangeListener) this.f29355n.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final Animation.AnimationListener m30974m() {
        return (Animation.AnimationListener) this.f29352k.getValue();
    }

    /* JADX INFO: renamed from: n */
    private final ScaleAnimation m30975n() {
        return (ScaleAnimation) this.f29349h.getValue();
    }

    /* JADX INFO: renamed from: o */
    private final Animation.AnimationListener m30976o() {
        return (Animation.AnimationListener) this.f29353l.getValue();
    }

    /* JADX INFO: renamed from: p */
    private final AlphaAnimation m30977p() {
        return (AlphaAnimation) this.f29350i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m30978q() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startGreenCountDown: ");
        }
        m30969h();
        C7418c.m39119a().mo39124a(m30972k(), new C7420e(2, 0), 1000L);
    }

    /* JADX INFO: renamed from: b */
    public final void m30980b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "endOverSpeedAnimation: ");
        }
        if (this.f29346e) {
            this.f29346e = false;
            m30969h();
            this.f29343b.clearAnimation();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30981c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "endSuperOverSpeedAnimation: ");
        }
        if (this.f29347f) {
            this.f29347f = false;
            this.f29344c.clearAnimation();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m30982d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startGreenAnimation: ");
        }
        if (this.f29345d) {
            return;
        }
        m30969h();
        this.f29345d = true;
        this.f29346e = false;
        m30971j().setAnimationListener(m30970i());
        m30963a(m30971j());
    }

    /* JADX INFO: renamed from: e */
    public final void m30983e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startOverSpeedAnimation: ");
        }
        if (this.f29346e) {
            return;
        }
        m30969h();
        this.f29345d = false;
        this.f29346e = true;
        m30975n().setAnimationListener(m30974m());
        m30963a(m30975n());
    }

    /* JADX INFO: renamed from: f */
    public final void m30984f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startSuperOverSpeedAnimation: ");
        }
        if (this.f29347f) {
            return;
        }
        this.f29347f = true;
        m30977p().setAnimationListener(m30976o());
        m30965b(m30977p());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m30965b(Animation animation) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startExtraAnimation: ");
        }
        if (this.f29347f) {
            this.f29344c.startAnimation(animation);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30979a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "endGreenAnimation: ");
        }
        if (this.f29345d) {
            this.f29345d = false;
            m30969h();
            this.f29343b.clearAnimation();
        }
    }
}
