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

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6365d implements InterfaceC6366e {

    /* JADX INFO: renamed from: a */
    private final View f29400a;

    /* JADX INFO: renamed from: b */
    private final View f29401b;

    /* JADX INFO: renamed from: c */
    private boolean f29402c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f29403d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f29404e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f29405f;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.d$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final b f29406a = new b();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.d$b$a */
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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.d$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.d$c$a */
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6365d f29408a;

            public a(C6365d c6365d) {
                this.f29408a = c6365d;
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
                    enumC7268i.m38122e("BNSpeedAnimationHelper", ":onViewDetachedFromWindow ");
                }
                this.f29408a.mo31008a();
            }
        }

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6365d.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.d$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<ScaleAnimation> {

        /* JADX INFO: renamed from: a */
        public static final d f29409a = new d();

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

    public C6365d(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.f29400a = view;
        this.f29401b = view2;
        this.f29403d = C20228j.m95603a(d.f29409a);
        this.f29404e = C20228j.m95603a(b.f29406a);
        this.f29405f = C20228j.m95603a(new c());
        m31009b();
    }

    /* JADX INFO: renamed from: b */
    private final void m31009b() {
        this.f29400a.addOnAttachStateChangeListener(m31011d());
    }

    /* JADX INFO: renamed from: c */
    private final Animation.AnimationListener m31010c() {
        return (Animation.AnimationListener) this.f29404e.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final View.OnAttachStateChangeListener m31011d() {
        return (View.OnAttachStateChangeListener) this.f29405f.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final ScaleAnimation m31012e() {
        return (ScaleAnimation) this.f29403d.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final void m31013f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSpeedAnimationHelper", "innerStartAnimation: " + this.f29402c);
        }
        if (this.f29402c) {
            this.f29401b.startAnimation(m31012e());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.helper.InterfaceC6366e
    /* JADX INFO: renamed from: a */
    public void mo31008a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSpeedAnimationHelper", "endAnimation: ");
        }
        this.f29402c = false;
        this.f29401b.clearAnimation();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.helper.InterfaceC6366e
    public void startAnimation() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSpeedAnimationHelper", "startAnimation: ");
        }
        this.f29402c = true;
        m31012e().setAnimationListener(m31010c());
        m31013f();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.helper.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
