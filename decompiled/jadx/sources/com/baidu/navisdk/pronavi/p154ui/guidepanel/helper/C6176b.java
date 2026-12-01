package com.baidu.navisdk.pronavi.p154ui.guidepanel.helper;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5584c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6176b {

    /* JADX INFO: renamed from: a */
    private final View f28774a;

    /* JADX INFO: renamed from: b */
    private final View f28775b;

    /* JADX INFO: renamed from: c */
    private final int f28776c;

    /* JADX INFO: renamed from: d */
    private final int f28777d;

    /* JADX INFO: renamed from: e */
    private final int f28778e;

    /* JADX INFO: renamed from: f */
    private boolean f28779f;

    /* JADX INFO: renamed from: g */
    private ValueAnimator f28780g;

    /* JADX INFO: renamed from: h */
    private ValueAnimator f28781h;

    /* JADX INFO: renamed from: i */
    private ArrayList<WeakReference<InterfaceC6175a>> f28782i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f28783j;

    /* JADX INFO: renamed from: k */
    private final int f28784k;

    /* JADX INFO: renamed from: l */
    private final int f28785l;

    /* JADX INFO: renamed from: m */
    private int f28786m;

    /* JADX INFO: renamed from: n */
    private int f28787n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC20227i f28788o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC20227i f28789p;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final b f28790a = new b();

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b$b$a */
        public static final class a implements View.OnAttachStateChangeListener {
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                view.getClass();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                view.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", ":onViewDetachedFromWindow ");
                }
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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b$c$a */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6176b f28792a;

            public a(C6176b c6176b) {
                this.f28792a = c6176b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                animator.getClass();
                super.onAnimationCancel(animator);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "hideBottom onAnimationCancel");
                }
                this.f28792a.m30157a(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animator.getClass();
                super.onAnimationEnd(animator);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "hideBottom onAnimationEnd");
                }
                this.f28792a.m30162b(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                animator.getClass();
                super.onAnimationStart(animator);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "hideBottom onAnimationStart");
                }
                this.f28792a.m30167c(false);
            }
        }

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6176b.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b$d$a */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6176b f28794a;

            public a(C6176b c6176b) {
                this.f28794a = c6176b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                animator.getClass();
                super.onAnimationCancel(animator);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "showBottom onAnimationCancel");
                }
                this.f28794a.m30157a(true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animator.getClass();
                super.onAnimationEnd(animator);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "showBottom onAnimationEnd");
                }
                this.f28794a.m30162b(true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                animator.getClass();
                super.onAnimationStart(animator);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "showBottom onAnimationStart");
                }
                this.f28794a.m30167c(true);
            }
        }

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(C6176b.this);
        }
    }

    static {
        new a(null);
    }

    public C6176b(View view, View view2, int i10, int i11, int i12) {
        view.getClass();
        view2.getClass();
        this.f28774a = view;
        this.f28775b = view2;
        this.f28776c = i10;
        this.f28777d = i11;
        this.f28778e = i12;
        this.f28782i = new ArrayList<>(4);
        this.f28783j = C20228j.m95603a(b.f28790a);
        this.f28788o = C20228j.m95603a(new d());
        this.f28789p = C20228j.m95603a(new c());
        m30158b();
        this.f28786m = i10 - i11;
        this.f28784k = 0;
        this.f28785l = i12;
        m30153a(this, i10, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m30167c(boolean z10) {
        Iterator<T> it = this.f28782i.iterator();
        while (it.hasNext()) {
            InterfaceC6175a interfaceC6175a = (InterfaceC6175a) ((WeakReference) it.next()).get();
            if (interfaceC6175a != null) {
                interfaceC6175a.mo27581a(z10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final AnimatorListenerAdapter m30168d() {
        return (AnimatorListenerAdapter) this.f28789p.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final AnimatorListenerAdapter m30170e() {
        return (AnimatorListenerAdapter) this.f28788o.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m30172a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "updateAnimatorHelper height to " + i10);
        }
        this.f28787n = i10;
        this.f28786m = i10 - this.f28777d;
        this.f28780g = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f28784k, this.f28785l);
        this.f28780g = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(500L);
        }
        ValueAnimator valueAnimator = this.f28780g;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.helper.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    C6176b.m30154a(this.f28795a, valueAnimator2);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.f28780g;
        if (valueAnimator2 != null) {
            valueAnimator2.addListener(m30170e());
        }
        this.f28781h = null;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.f28785l, this.f28784k - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_2dp));
        this.f28781h = valueAnimatorOfInt2;
        if (valueAnimatorOfInt2 != null) {
            valueAnimatorOfInt2.setDuration(500L);
        }
        ValueAnimator valueAnimator3 = this.f28781h;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.helper.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    C6176b.m30159b(this.f28796a, valueAnimator4);
                }
            });
        }
        ValueAnimator valueAnimator4 = this.f28781h;
        if (valueAnimator4 != null) {
            valueAnimator4.addListener(m30168d());
        }
        if (z10) {
            if (this.f28779f) {
                m30177b(false, true);
            } else {
                m30175a(false, true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30177b(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "showBottom isAnimator = " + z10 + ", isForce = " + z11 + ", isShow = " + this.f28779f + '\"');
        }
        if (!this.f28779f || z11) {
            C5584c c5584c = (C5584c) C6784b.m34169g0().m34245v().mo25969c(C5584c.class);
            if (c5584c != null) {
                c5584c.m27202a(this.f28787n + this.f28778e);
            }
            ValueAnimator valueAnimator = this.f28780g;
            if (!z10) {
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                m30167c(true);
                m30151a(this.f28778e + this.f28786m);
                int i10 = this.f28787n;
                int i11 = this.f28778e;
                m30152a(i10, i10 + i11, i11, true);
                m30162b(true);
            } else if (valueAnimator != null) {
                valueAnimator.start();
            }
            this.f28779f = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.helper.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final View.OnAttachStateChangeListener m30164c() {
        return (View.OnAttachStateChangeListener) this.f28783j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30159b(C6176b c6176b, ValueAnimator valueAnimator) {
        c6176b.getClass();
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            int iIntValue = ((Integer) animatedValue).intValue();
            c6176b.m30151a(c6176b.f28786m + iIntValue);
            int i10 = c6176b.f28787n;
            c6176b.m30152a(c6176b.f28778e + i10, i10, iIntValue, false);
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
    }

    /* JADX INFO: renamed from: b */
    private final void m30158b() {
        this.f28774a.addOnAttachStateChangeListener(m30164c());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m30161b(C6176b c6176b, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        c6176b.m30177b(z10, z11);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m30163b(InterfaceC6175a interfaceC6175a) {
        Iterator<T> it = this.f28782i.iterator();
        while (it.hasNext()) {
            if (C15526s.m79938b(((WeakReference) it.next()).get(), interfaceC6175a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m30162b(boolean z10) {
        Iterator<T> it = this.f28782i.iterator();
        while (it.hasNext()) {
            InterfaceC6175a interfaceC6175a = (InterfaceC6175a) ((WeakReference) it.next()).get();
            if (interfaceC6175a != null) {
                interfaceC6175a.mo27583c(z10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30176b(Animator.AnimatorListener animatorListener) {
        animatorListener.getClass();
        ValueAnimator valueAnimator = this.f28780g;
        if (valueAnimator != null) {
            valueAnimator.addListener(animatorListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30153a(C6176b c6176b, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        c6176b.m30172a(i10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30154a(C6176b c6176b, ValueAnimator valueAnimator) {
        c6176b.getClass();
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            int iIntValue = ((Integer) animatedValue).intValue();
            c6176b.m30151a(c6176b.f28786m + iIntValue);
            int i10 = c6176b.f28787n;
            c6176b.m30152a(i10, c6176b.f28778e + i10, iIntValue, true);
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30156a(C6176b c6176b, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        c6176b.m30175a(z10, z11);
    }

    /* JADX INFO: renamed from: a */
    public final void m30175a(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "hideBottom isAnimator = " + z10 + ", isForce = " + z11 + ", isShow = " + this.f28779f);
        }
        if (this.f28779f || z11) {
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            C5584c c5584c = c5978bM34245v != null ? (C5584c) c5978bM34245v.mo25969c(C5584c.class) : null;
            if (c5584c != null) {
                c5584c.m27202a(this.f28787n);
            }
            ValueAnimator valueAnimator = this.f28781h;
            if (!z10) {
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                m30167c(false);
                m30151a(this.f28786m);
                int i10 = this.f28787n;
                m30152a(this.f28778e + i10, i10, 0, false);
                m30162b(false);
            } else if (valueAnimator != null) {
                valueAnimator.start();
            }
            this.f28779f = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30174a(InterfaceC6175a interfaceC6175a) {
        if (interfaceC6175a == null || m30163b(interfaceC6175a)) {
            return;
        }
        this.f28782i.add(new WeakReference<>(interfaceC6175a));
    }

    /* JADX INFO: renamed from: a */
    private final void m30152a(int i10, int i11, int i12, boolean z10) {
        Iterator<T> it = this.f28782i.iterator();
        while (it.hasNext()) {
            InterfaceC6175a interfaceC6175a = (InterfaceC6175a) ((WeakReference) it.next()).get();
            if (interfaceC6175a != null) {
                interfaceC6175a.mo27580a(i10, i11, i12, z10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30157a(boolean z10) {
        Iterator<T> it = this.f28782i.iterator();
        while (it.hasNext()) {
            InterfaceC6175a interfaceC6175a = (InterfaceC6175a) ((WeakReference) it.next()).get();
            if (interfaceC6175a != null) {
                interfaceC6175a.mo27582b(z10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30151a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelICarBottomAnimatorHelper", "changeBottomMarginTop value = " + i10);
        }
        ViewGroup.LayoutParams layoutParams = this.f28775b.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = i10;
            this.f28775b.setLayoutParams(marginLayoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = this.f28774a.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = layoutParams2 != null ? layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.height = this.f28777d + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_bottom) + i10;
            this.f28774a.setLayoutParams(layoutParams3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30173a(Animator.AnimatorListener animatorListener) {
        animatorListener.getClass();
        ValueAnimator valueAnimator = this.f28781h;
        if (valueAnimator != null) {
            valueAnimator.addListener(animatorListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30171a() {
        ValueAnimator valueAnimator = this.f28780g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f28781h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f28775b.clearAnimation();
    }
}
