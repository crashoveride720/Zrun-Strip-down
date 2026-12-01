package com.baidu.navisdk.pronavi.p154ui.speed.helper;

import android.view.View;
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

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6363b {

    /* JADX INFO: renamed from: a */
    private final View f29369a;

    /* JADX INFO: renamed from: b */
    private final View f29370b;

    /* JADX INFO: renamed from: c */
    private boolean f29371c;

    /* JADX INFO: renamed from: d */
    private boolean f29372d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f29373e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f29374f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f29375g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC20227i f29376h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f29377i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f29378j;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final b f29379a = new b();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$b$a */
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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<RotateAnimation> {

        /* JADX INFO: renamed from: a */
        public static final c f29380a = new c();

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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$d$a */
        public static final class a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6363b f29382a;

            public a(C6363b c6363b) {
                this.f29382a = c6363b;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (this.f29382a.f29371c) {
                    this.f29382a.m30998m();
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
            return new a(C6363b.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<RotateAnimation> {

        /* JADX INFO: renamed from: a */
        public static final e f29383a = new e();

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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$f$a */
        public static final class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6363b f29385a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6363b c6363b) {
                super("BN3DSpeedAnimation", null);
                this.f29385a = c6363b;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "mAutoHideRunnable: ");
                }
                if (!this.f29385a.f29371c) {
                    return null;
                }
                C6363b c6363b = this.f29385a;
                c6363b.m30986a(c6363b.m30993h());
                return null;
            }
        }

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6363b.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$g$a */
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6363b f29387a;

            public a(C6363b c6363b) {
                this.f29387a = c6363b;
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
                this.f29387a.m31000b();
                this.f29387a.m30999a();
            }
        }

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6363b.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final h f29388a = new h();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$h$a */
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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<ScaleAnimation> {

        /* JADX INFO: renamed from: a */
        public static final i f29389a = new i();

        public i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final ScaleAnimation invoke() {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.06f, 1.0f, 1.06f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setRepeatMode(2);
            scaleAnimation.setRepeatCount(-1);
            return scaleAnimation;
        }
    }

    static {
        new a(null);
    }

    public C6363b(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.f29369a = view;
        this.f29370b = view2;
        C20228j.m95603a(c.f29380a);
        this.f29373e = C20228j.m95603a(e.f29383a);
        this.f29374f = C20228j.m95603a(i.f29389a);
        C20228j.m95603a(b.f29379a);
        this.f29375g = C20228j.m95603a(new d());
        this.f29376h = C20228j.m95603a(h.f29388a);
        this.f29377i = C20228j.m95603a(new f());
        this.f29378j = C20228j.m95603a(new g());
        m30990e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30986a(Animation animation) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("innerStartAnimation: ");
            sb2.append(this.f29371c || this.f29372d);
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", sb2.toString());
        }
        if (this.f29371c || this.f29372d) {
            this.f29370b.startAnimation(animation);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30990e() {
        this.f29369a.addOnAttachStateChangeListener(m30995j());
    }

    /* JADX INFO: renamed from: f */
    private final void m30991f() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) m30994i(), true);
    }

    /* JADX INFO: renamed from: g */
    private final Animation.AnimationListener m30992g() {
        return (Animation.AnimationListener) this.f29375g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final Animation m30993h() {
        return (Animation) this.f29373e.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final AbstractC7421f<String, String> m30994i() {
        return (AbstractC7421f) this.f29377i.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final View.OnAttachStateChangeListener m30995j() {
        return (View.OnAttachStateChangeListener) this.f29378j.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final Animation.AnimationListener m30996k() {
        return (Animation.AnimationListener) this.f29376h.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final ScaleAnimation m30997l() {
        return (ScaleAnimation) this.f29374f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m30998m() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startGreenCountDown: ");
        }
        m30991f();
        C7418c.m39119a().mo39124a(m30994i(), new C7420e(2, 0), 1000L);
    }

    /* JADX INFO: renamed from: b */
    public final void m31000b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "endOverSpeedAnimation: ");
        }
        if (this.f29372d) {
            this.f29372d = false;
            m30991f();
            this.f29370b.clearAnimation();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m31001c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startGreenAnimation: ");
        }
        if (this.f29371c) {
            return;
        }
        m30991f();
        this.f29371c = true;
        this.f29372d = false;
        m30993h().setAnimationListener(m30992g());
        m30986a(m30993h());
    }

    /* JADX INFO: renamed from: d */
    public final void m31002d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "startOverSpeedAnimation: ");
        }
        if (this.f29372d) {
            return;
        }
        m30991f();
        this.f29371c = false;
        this.f29372d = true;
        m30997l().setAnimationListener(m30996k());
        m30986a(m30997l());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30999a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedAnimationHelper", "endGreenAnimation: ");
        }
        if (this.f29371c) {
            this.f29371c = false;
            m30991f();
            this.f29370b.clearAnimation();
        }
    }
}
