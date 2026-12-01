package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R$attr;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p333ff.C13670a;
import p681vf.C19501i;

/* JADX INFO: loaded from: classes4.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC0734c<V> {

    /* JADX INFO: renamed from: j */
    public static final int f62347j = R$attr.motionDurationLong2;

    /* JADX INFO: renamed from: k */
    public static final int f62348k = R$attr.motionDurationMedium4;

    /* JADX INFO: renamed from: l */
    public static final int f62349l = R$attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet<InterfaceC10283b> f62350a;

    /* JADX INFO: renamed from: b */
    public int f62351b;

    /* JADX INFO: renamed from: c */
    public int f62352c;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f62353d;

    /* JADX INFO: renamed from: e */
    public TimeInterpolator f62354e;

    /* JADX INFO: renamed from: f */
    public int f62355f;

    /* JADX INFO: renamed from: g */
    public int f62356g;

    /* JADX INFO: renamed from: h */
    public int f62357h;

    /* JADX INFO: renamed from: i */
    public ViewPropertyAnimator f62358i;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    public class C10282a extends AnimatorListenerAdapter {
        public C10282a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f62358i = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$b */
    public interface InterfaceC10283b {
        /* JADX INFO: renamed from: a */
        void m59717a(View view, int i10);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f62350a = new LinkedHashSet<>();
        this.f62355f = 0;
        this.f62356g = 2;
        this.f62357h = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: E */
    public boolean mo3707E(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        return i10 == 2;
    }

    /* JADX INFO: renamed from: J */
    public final void m59708J(V v10, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f62358i = v10.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new C10282a());
    }

    /* JADX INFO: renamed from: K */
    public boolean m59709K() {
        return this.f62356g == 1;
    }

    /* JADX INFO: renamed from: L */
    public boolean m59710L() {
        return this.f62356g == 2;
    }

    /* JADX INFO: renamed from: M */
    public void m59711M(V v10, int i10) {
        this.f62357h = i10;
        if (this.f62356g == 1) {
            v10.setTranslationY(this.f62355f + i10);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m59712N(V v10) {
        m59713O(v10, true);
    }

    /* JADX INFO: renamed from: O */
    public void m59713O(V v10, boolean z10) {
        if (m59709K()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f62358i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        m59716R(v10, 1);
        int i10 = this.f62355f + this.f62357h;
        if (z10) {
            m59708J(v10, i10, this.f62352c, this.f62354e);
        } else {
            v10.setTranslationY(i10);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m59714P(V v10) {
        m59715Q(v10, true);
    }

    /* JADX INFO: renamed from: Q */
    public void m59715Q(V v10, boolean z10) {
        if (m59710L()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f62358i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        m59716R(v10, 2);
        if (z10) {
            m59708J(v10, 0, this.f62351b, this.f62353d);
        } else {
            v10.setTranslationY(0);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m59716R(V v10, int i10) {
        this.f62356g = i10;
        Iterator<InterfaceC10283b> it = this.f62350a.iterator();
        while (it.hasNext()) {
            it.next().m59717a(v10, this.f62356g);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: p */
    public boolean mo3722p(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        this.f62355f = v10.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v10.getLayoutParams()).bottomMargin;
        this.f62351b = C19501i.m93683f(v10.getContext(), f62347j, 225);
        this.f62352c = C19501i.m93683f(v10.getContext(), f62348k, 175);
        Context context = v10.getContext();
        int i11 = f62349l;
        this.f62353d = C19501i.m93684g(context, i11, C13670a.f76476d);
        this.f62354e = C19501i.m93684g(v10.getContext(), i11, C13670a.f76475c);
        return super.mo3722p(coordinatorLayout, v10, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: x */
    public void mo3730x(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            m59712N(v10);
        } else if (i11 < 0) {
            m59714P(v10);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62350a = new LinkedHashSet<>();
        this.f62355f = 0;
        this.f62356g = 2;
        this.f62357h = 0;
    }
}
