package com.baidu.navisdk.p159ui.alphaanim;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6645a {

    /* JADX INFO: renamed from: a */
    private final View f31391a;

    /* JADX INFO: renamed from: b */
    private final View f31392b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f31393c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f31394d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f31395e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<AlphaAnimation> {

        /* JADX INFO: renamed from: a */
        public static final b f31396a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final AlphaAnimation invoke() {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, LlmConfig.TEMPERATURE_MIN);
            alphaAnimation.setDuration(250L);
            return alphaAnimation;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<AlphaAnimation> {

        /* JADX INFO: renamed from: a */
        public static final c f31397a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final AlphaAnimation invoke() {
            AlphaAnimation alphaAnimation = new AlphaAnimation(LlmConfig.TEMPERATURE_MIN, 1.0f);
            alphaAnimation.setDuration(250L);
            return alphaAnimation;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.a$d$a */
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6645a f31399a;

            public a(C6645a c6645a) {
                this.f31399a = c6645a;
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
                    enumC7268i.m38122e("RGAlphaAnimationHelper", ":onViewDetachedFromWindow ");
                }
                this.f31399a.m33387a();
            }
        }

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6645a.this);
        }
    }

    static {
        new a(null);
    }

    public C6645a(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.f31391a = view;
        this.f31392b = view2;
        this.f31393c = C20228j.m95603a(b.f31396a);
        this.f31394d = C20228j.m95603a(c.f31397a);
        this.f31395e = C20228j.m95603a(new d());
        m33383e();
    }

    /* JADX INFO: renamed from: e */
    private final void m33383e() {
        this.f31391a.addOnAttachStateChangeListener(m33386h());
    }

    /* JADX INFO: renamed from: f */
    private final AlphaAnimation m33384f() {
        return (AlphaAnimation) this.f31393c.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final AlphaAnimation m33385g() {
        return (AlphaAnimation) this.f31394d.getValue();
    }

    /* JADX INFO: renamed from: h */
    private final View.OnAttachStateChangeListener m33386h() {
        return (View.OnAttachStateChangeListener) this.f31395e.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m33387a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAlphaAnimationHelper", "endAllAnimation: ");
        }
        this.f31392b.clearAnimation();
    }

    /* JADX INFO: renamed from: b */
    public final void m33389b() {
        m33384f().setAnimationListener(null);
        m33385g().setAnimationListener(null);
        m33387a();
        this.f31391a.removeOnAttachStateChangeListener(m33386h());
    }

    /* JADX INFO: renamed from: c */
    public final void m33391c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAlphaAnimationHelper", "startHideAnimation: ");
        }
        this.f31392b.clearAnimation();
        this.f31392b.startAnimation(m33384f());
    }

    /* JADX INFO: renamed from: d */
    public final void m33392d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAlphaAnimationHelper", "startShowAnimation: ");
        }
        this.f31392b.clearAnimation();
        this.f31392b.startAnimation(m33385g());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m33388a(Animation.AnimationListener animationListener) {
        animationListener.getClass();
        m33384f().setAnimationListener(animationListener);
    }

    /* JADX INFO: renamed from: b */
    public final void m33390b(Animation.AnimationListener animationListener) {
        animationListener.getClass();
        m33385g().setAnimationListener(animationListener);
    }
}
