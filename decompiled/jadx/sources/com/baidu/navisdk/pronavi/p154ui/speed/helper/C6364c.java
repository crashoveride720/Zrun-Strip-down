package com.baidu.navisdk.pronavi.p154ui.speed.helper;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6364c implements InterfaceC6366e {

    /* JADX INFO: renamed from: a */
    private final View f29390a;

    /* JADX INFO: renamed from: b */
    private final View f29391b;

    /* JADX INFO: renamed from: c */
    private boolean f29392c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f29393d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f29394e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f29395f;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final b f29396a = new b();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.c$b$a */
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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.c$c$a */
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6364c f29398a;

            public a(C6364c c6364c) {
                this.f29398a = c6364c;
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
                    enumC7268i.m38122e("BN2DSpeedAnimationHelper", ":onViewDetachedFromWindow ");
                }
                this.f29398a.mo31008a();
            }
        }

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6364c.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<ScaleAnimation> {

        /* JADX INFO: renamed from: a */
        public static final d f29399a = new d();

        public d() {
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

    public C6364c(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.f29390a = view;
        this.f29391b = view2;
        this.f29393d = C20228j.m95603a(d.f29399a);
        this.f29394e = C20228j.m95603a(b.f29396a);
        this.f29395f = C20228j.m95603a(new c());
        m31003b();
    }

    /* JADX INFO: renamed from: b */
    private final void m31003b() {
        this.f29390a.addOnAttachStateChangeListener(m31005d());
    }

    /* JADX INFO: renamed from: c */
    private final Animation.AnimationListener m31004c() {
        return (Animation.AnimationListener) this.f29394e.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final View.OnAttachStateChangeListener m31005d() {
        return (View.OnAttachStateChangeListener) this.f29395f.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final ScaleAnimation m31006e() {
        return (ScaleAnimation) this.f29393d.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final void m31007f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN2DSpeedAnimationHelper", "innerStartAnimation: " + this.f29392c);
        }
        if (this.f29392c) {
            this.f29391b.startAnimation(m31006e());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.helper.InterfaceC6366e
    /* JADX INFO: renamed from: a */
    public void mo31008a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN2DSpeedAnimationHelper", "endAnimation: ");
        }
        this.f29392c = false;
        this.f29391b.clearAnimation();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.helper.InterfaceC6366e
    public void startAnimation() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN2DSpeedAnimationHelper", "startAnimation: ");
        }
        this.f29392c = true;
        m31006e().setAnimationListener(m31004c());
        m31007f();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
