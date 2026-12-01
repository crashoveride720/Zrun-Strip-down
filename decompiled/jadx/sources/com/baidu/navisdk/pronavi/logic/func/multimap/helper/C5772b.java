package com.baidu.navisdk.pronavi.logic.func.multimap.helper;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5770b;
import com.baidu.navisdk.pronavi.logic.func.multimap.map.C5777a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5778a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5779b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5780c;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5782e;
import com.baidu.navisdk.pronavi.p139hd.C5625a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5772b implements InterfaceC5773c {

    /* JADX INFO: renamed from: a */
    private final C5758a f27735a;

    /* JADX INFO: renamed from: b */
    private C5777a f27736b;

    /* JADX INFO: renamed from: c */
    private final int f27737c;

    /* JADX INFO: renamed from: d */
    private final int f27738d;

    /* JADX INFO: renamed from: e */
    private int f27739e;

    /* JADX INFO: renamed from: f */
    private final Object f27740f;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.b$b */
    public static final class b extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f27741a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super("createAndAddMap-requestLayout");
            this.f27741a = view;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            this.f27741a.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.b$c */
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f27742a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5779b f27743b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5772b f27744c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f27745d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C5778a f27746e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f27747f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ C5780c f27748g;

        public c(boolean z10, C5779b c5779b, C5772b c5772b, boolean z11, C5778a c5778a, int i10, C5780c c5780c) {
            this.f27742a = z10;
            this.f27743b = c5779b;
            this.f27744c = c5772b;
            this.f27745d = z11;
            this.f27746e = c5778a;
            this.f27747f = i10;
            this.f27748g = c5780c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            super.onAnimationEnd(animator);
            boolean z10 = this.f27742a;
            C5779b c5779b = this.f27743b;
            if (z10) {
                c5779b.m28204c().setVisibility(0);
                this.f27744c.m28159a(this.f27743b.m28202a(), this.f27745d);
                this.f27744c.m28164a(this.f27747f != 2, false, this.f27748g);
            } else {
                c5779b.m28204c().setVisibility(8);
                this.f27744c.m28159a(0, this.f27745d);
                this.f27744c.m28167a(this.f27747f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            super.onAnimationStart(animator);
            if (this.f27742a) {
                this.f27743b.m28204c().setVisibility(0);
                C5777a c5777a = this.f27744c.f27736b;
                if (c5777a != null) {
                    c5777a.mo21254a(2, this.f27745d);
                }
                C5777a c5777a2 = this.f27744c.f27736b;
                if (c5777a2 != null) {
                    c5777a2.m27428b(2, this.f27746e.m28201c(), this.f27745d);
                }
            }
        }
    }

    static {
        new a(null);
    }

    public C5772b(C5758a c5758a) {
        c5758a.getClass();
        this.f27735a = c5758a;
        this.f27737c = -1;
        this.f27738d = -1;
        this.f27739e = FeatureCodes.f14127VO;
        this.f27740f = new Object();
    }

    /* JADX INFO: renamed from: a */
    public void m28168a(int i10, ViewGroup viewGroup, C5779b c5779b) {
        viewGroup.getClass();
        c5779b.getClass();
        InterfaceC5773c.a.m28182a(this, i10, viewGroup, c5779b);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("HdMapHelper", "createAndAddHDMap --> orientation = " + i10);
            enumC7268i.m38122e("HdMapHelper", "createAndAddHDMap --> mapFps = " + this.f27737c + ", nativeFps = " + this.f27738d);
        }
        synchronized (this.f27740f) {
            try {
                if (this.f27736b == null) {
                    C5777a c5777a = new C5777a();
                    this.f27736b = c5777a;
                    Context contextMo20774a = this.f27735a.mo20774a();
                    contextMo20774a.getClass();
                    c5777a.m28196a(contextMo20774a, c5779b.m28206e(), c5779b.m28202a(), i10, this.f27735a.m28083q());
                    c5777a.m27442l();
                }
                C5777a c5777a2 = this.f27736b;
                if (c5777a2 != null) {
                    Context contextMo20774a2 = this.f27735a.mo20774a();
                    contextMo20774a2.getClass();
                    View viewM28196a = c5777a2.m28196a(contextMo20774a2, c5779b.m28206e(), c5779b.m28202a(), i10, this.f27735a.m28083q());
                    int i11 = this.f27737c;
                    if (i11 > -1) {
                        c5777a2.m27431c(i11);
                    }
                    int i12 = this.f27738d;
                    if (i12 > -1) {
                        c5777a2.m27434d(i12);
                    }
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("HdMapHelper", "createAndAddHDMap --> view = " + viewM28196a + ", view.parent = " + viewM28196a.getParent() + ", mapViewContainer = " + viewGroup);
                    }
                    if (!C15526s.m79938b(viewM28196a.getParent(), viewGroup)) {
                        if (viewM28196a.getParent() instanceof ViewGroup) {
                            ViewParent parent = viewM28196a.getParent();
                            if (parent == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                            }
                            ((ViewGroup) parent).removeView(viewM28196a);
                        }
                        viewGroup.addView(viewM28196a, 0, new ViewGroup.MarginLayoutParams(-1, -1));
                    }
                    C7424a.m39137c(new b(viewM28196a));
                    C20221e0 c20221e0 = C20221e0.f100007a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m28174b(C5782e c5782e) {
        c5782e.getClass();
        InterfaceC5773c.a.m28188b(this, c5782e);
        C5779b c5779bM28211b = c5782e.m28211b();
        if (c5779bM28211b != null) {
            m28168a(c5782e.m28214e(), c5779bM28211b.m28204c(), c5779bM28211b);
        }
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.mo27421a(0, 2, c5782e.m28214e() != 2);
        }
        if (c5782e.m28213d()) {
            C5778a c5778aM28210a = c5782e.m28210a();
            if (c5778aM28210a != null && c5778aM28210a.m28201c() >= 0) {
                Animator animatorM28157a = m28157a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, true);
                if (animatorM28157a != null) {
                    c5778aM28210a.m28199a().add(animatorM28157a);
                    return;
                }
                return;
            }
        } else {
            boolean z10 = c5782e.m28214e() != 2;
            C5779b c5779bM28211b2 = c5782e.m28211b();
            m28164a(z10, false, c5779bM28211b2 != null ? c5779bM28211b2.m28203b() : null);
        }
        m28160a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), true);
    }

    /* JADX INFO: renamed from: c */
    public void m28176c(C5782e c5782e) {
        c5782e.getClass();
        InterfaceC5773c.a.m28189c(this, c5782e);
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.mo27421a(3, 0, c5782e.m28214e() != 2);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m28177d(C5782e c5782e) {
        c5782e.getClass();
        InterfaceC5773c.a.m28190d(this, c5782e);
        C5779b c5779bM28211b = c5782e.m28211b();
        if (c5779bM28211b != null) {
            m28168a(c5782e.m28214e(), c5779bM28211b.m28204c(), c5779bM28211b);
        }
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.mo27421a(3, 2, c5782e.m28214e() != 2);
        }
        if (c5782e.m28213d()) {
            C5778a c5778aM28210a = c5782e.m28210a();
            if (c5778aM28210a != null && c5778aM28210a.m28201c() >= 0) {
                Animator animatorM28157a = m28157a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, true);
                if (animatorM28157a != null) {
                    c5778aM28210a.m28199a().add(animatorM28157a);
                    return;
                }
                return;
            }
        } else {
            boolean z10 = c5782e.m28214e() != 2;
            C5779b c5779bM28211b2 = c5782e.m28211b();
            m28164a(z10, false, c5779bM28211b2 != null ? c5779bM28211b2.m28203b() : null);
        }
        m28160a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), true);
    }

    /* JADX INFO: renamed from: e */
    public void m28178e(C5782e c5782e) {
        C5778a c5778aM28210a;
        c5782e.getClass();
        InterfaceC5773c.a.m28191e(this, c5782e);
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.mo27421a(2, 0, c5782e.m28214e() != 2);
        }
        if (!c5782e.m28213d() || (c5778aM28210a = c5782e.m28210a()) == null || c5778aM28210a.m28201c() < 0) {
            m28160a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), false);
            return;
        }
        Animator animatorM28157a = m28157a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, false);
        if (animatorM28157a != null) {
            c5778aM28210a.m28199a().add(animatorM28157a);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m28179f(C5782e c5782e) {
        C5778a c5778aM28210a;
        c5782e.getClass();
        InterfaceC5773c.a.m28192f(this, c5782e);
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.mo27421a(2, 3, c5782e.m28214e() != 2);
        }
        if (!c5782e.m28213d() || (c5778aM28210a = c5782e.m28210a()) == null || c5778aM28210a.m28201c() < 0) {
            m28160a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), false);
            return;
        }
        Animator animatorM28157a = m28157a(c5782e.m28215f(), c5782e.m28214e(), c5782e.m28211b(), c5778aM28210a, false);
        if (animatorM28157a != null) {
            c5778aM28210a.m28199a().add(animatorM28157a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.helper.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m28173b() {
        InterfaceC5773c.a.m28187b(this);
        synchronized (this.f27740f) {
            C5777a c5777a = this.f27736b;
            if (c5777a != null) {
                c5777a.m27442l();
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m28175b(boolean z10) {
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.m27424a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28169a(int i10, EnumC5770b enumC5770b, C5779b c5779b) {
        InterfaceC5773c.a.m28183a(this, i10, enumC5770b, c5779b);
    }

    /* JADX INFO: renamed from: a */
    public void m28166a() {
        InterfaceC5773c.a.m28180a(this);
        synchronized (this.f27740f) {
            C5777a c5777a = this.f27736b;
            if (c5777a != null) {
                c5777a.m27441k();
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28167a(int i10) {
        InterfaceC5773c.a.m28181a(this, i10);
        synchronized (this.f27740f) {
            try {
                C5777a c5777a = this.f27736b;
                if (c5777a != null) {
                    View viewM27433d = c5777a.m27433d();
                    if (viewM27433d.getParent() instanceof ViewGroup) {
                        ViewParent parent = viewM27433d.getParent();
                        if (parent == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                        }
                        ((ViewGroup) parent).removeView(viewM27433d);
                    }
                    c5777a.m27440j();
                }
                this.f27736b = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28171a(C5782e c5782e) {
        c5782e.getClass();
        InterfaceC5773c.a.m28185a(this, c5782e);
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.mo27421a(0, 3, c5782e.m28214e() != 2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28170a(int i10, EnumC5770b enumC5770b, C5779b c5779b, Bundle bundle) {
        C20221e0 c20221e0;
        enumC5770b.getClass();
        InterfaceC5773c.a.m28184a(this, i10, enumC5770b, c5779b, bundle);
        if (c5779b != null) {
            m28164a(i10 != 2, true, c5779b.m28203b());
            C5777a c5777a = this.f27736b;
            if (c5777a != null) {
                c5777a.m28197a(i10, c5779b.m28206e(), c5779b.m28202a(), this.f27739e);
                c20221e0 = C20221e0.f100007a;
            } else {
                c20221e0 = null;
            }
            if (c20221e0 != null) {
                return;
            }
        }
        C5777a c5777a2 = this.f27736b;
        if (c5777a2 != null) {
            c5777a2.m27427b(i10);
            C20221e0 c20221e1 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28172a(boolean z10) {
        InterfaceC5773c.a.m28186a(this, z10);
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.m27429b(!z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28164a(boolean z10, boolean z11, C5780c c5780c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("HdMapHelper", "setHDMapRadiusShadow: " + z10 + ", " + c5780c + "， " + z11);
        }
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            if (c5780c == null) {
                c5777a = null;
            }
            if (c5777a != null) {
                if (z10) {
                    c5780c.getClass();
                    if (c5780c.m28208b() > 0) {
                        c5777a.m27422a(new C5625a(c5780c.m28208b(), false, 2, null));
                        return;
                    } else {
                        c5777a.m27435e();
                        return;
                    }
                }
                c5780c.getClass();
                if (c5780c.m28207a() > 0) {
                    c5777a.m27422a(new C5625a(c5780c.m28207a(), true));
                } else {
                    c5777a.m27435e();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final Animator m28157a(EnumC5770b enumC5770b, int i10, C5779b c5779b, C5778a c5778a, boolean z10) {
        ValueAnimator valueAnimatorOfInt;
        if (c5779b == null) {
            return null;
        }
        final boolean z11 = i10 != 2;
        C5780c c5780cM28203b = c5779b.m28203b();
        this.f27739e = c5778a.m28201c();
        if (z10) {
            valueAnimatorOfInt = ValueAnimator.ofInt(0, c5779b.m28202a());
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(c5779b.m28202a(), 0);
        }
        valueAnimatorOfInt.setDuration(c5778a.m28201c());
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.pronavi.logic.func.multimap.helper.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5772b.m28162a(this.f27751a, z11, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new c(z10, c5779b, this, z11, c5778a, i10, c5780cM28203b));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28162a(C5772b c5772b, boolean z10, ValueAnimator valueAnimator) {
        c5772b.getClass();
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            c5772b.m28159a(((Integer) animatedValue).intValue(), z10);
        } else {
            C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28160a(EnumC5770b enumC5770b, int i10, C5779b c5779b, boolean z10) {
        ViewGroup viewGroupM28204c = c5779b != null ? c5779b.m28204c() : null;
        if (viewGroupM28204c != null) {
            viewGroupM28204c.setVisibility(z10 ? 0 : 8);
        }
        if (!z10) {
            m28167a(i10);
            return;
        }
        boolean z11 = i10 != 2;
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            c5777a.mo21254a(2, z11);
        }
        C5777a c5777a2 = this.f27736b;
        if (c5777a2 != null) {
            c5777a2.m27428b(2, this.f27739e, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28159a(int i10, boolean z10) {
        C5777a c5777a = this.f27736b;
        if (c5777a != null) {
            View viewM27433d = c5777a.m27433d();
            if (viewM27433d.getParent() instanceof ViewGroup) {
                ViewParent parent = viewM27433d.getParent();
                if (parent != null) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("HdMapHelper", "changeHDMapViewHeight --> size = " + i10 + ", lp.height = " + layoutParams2.height);
                        }
                        int i11 = layoutParams2.height;
                        if (z10) {
                            if (i11 != i10) {
                                layoutParams2.height = i10;
                                viewGroup.requestLayout();
                                return;
                            }
                            return;
                        }
                        if (i11 != i10) {
                            layoutParams2.height = i10;
                            viewGroup.requestLayout();
                            return;
                        }
                        return;
                    }
                    C3582i.m15514a("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    return;
                }
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
            }
        }
    }
}
