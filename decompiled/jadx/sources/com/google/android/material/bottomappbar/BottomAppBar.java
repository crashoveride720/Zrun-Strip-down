package com.google.android.material.bottomappbar;

import ag.C0214h;
import ag.C0215i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$animator;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p333ff.C13670a;
import p470m1.C15846a;
import p681vf.C19501i;

/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.InterfaceC0733b {

    /* JADX INFO: renamed from: t0 */
    public static final int f62378t0 = R$style.Widget_MaterialComponents_BottomAppBar;

    /* JADX INFO: renamed from: u0 */
    public static final int f62379u0 = R$attr.motionDurationLong2;

    /* JADX INFO: renamed from: v0 */
    public static final int f62380v0 = R$attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: U */
    public Integer f62381U;

    /* JADX INFO: renamed from: V */
    public final C0214h f62382V;

    /* JADX INFO: renamed from: W */
    public Animator f62383W;

    /* JADX INFO: renamed from: a0 */
    public Animator f62384a0;

    /* JADX INFO: renamed from: b0 */
    public int f62385b0;

    /* JADX INFO: renamed from: c0 */
    public int f62386c0;

    /* JADX INFO: renamed from: d0 */
    public int f62387d0;

    /* JADX INFO: renamed from: e0 */
    public final int f62388e0;

    /* JADX INFO: renamed from: f0 */
    public int f62389f0;

    /* JADX INFO: renamed from: g0 */
    public int f62390g0;

    /* JADX INFO: renamed from: h0 */
    public final boolean f62391h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f62392i0;

    /* JADX INFO: renamed from: j0 */
    public int f62393j0;

    /* JADX INFO: renamed from: k0 */
    public ArrayList<InterfaceC10296g> f62394k0;

    /* JADX INFO: renamed from: l0 */
    public int f62395l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f62396m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f62397n0;

    /* JADX INFO: renamed from: o0 */
    public Behavior f62398o0;

    /* JADX INFO: renamed from: p0 */
    public int f62399p0;

    /* JADX INFO: renamed from: q0 */
    public int f62400q0;

    /* JADX INFO: renamed from: r0 */
    public int f62401r0;

    /* JADX INFO: renamed from: s0 */
    public AnimatorListenerAdapter f62402s0;

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    public class C10290a extends AnimatorListenerAdapter {
        public C10290a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m59768s0();
            BottomAppBar.this.f62383W = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m59769t0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    public class C10291b extends FloatingActionButton.AbstractC10380b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f62411a;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$b$a */
        public class a extends FloatingActionButton.AbstractC10380b {
            public a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC10380b
            /* JADX INFO: renamed from: b */
            public void mo59785b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m59768s0();
            }
        }

        public C10291b(int i10) {
            this.f62411a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC10380b
        /* JADX INFO: renamed from: a */
        public void mo59784a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m59773x0(this.f62411a));
            floatingActionButton.m60493q(new a());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    public class C10292c extends AnimatorListenerAdapter {
        public C10292c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m59768s0();
            BottomAppBar.this.f62396m0 = false;
            BottomAppBar.this.f62384a0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m59769t0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    public class C10293d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f62415a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ActionMenuView f62416b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f62417c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f62418d;

        public C10293d(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f62416b = actionMenuView;
            this.f62417c = i10;
            this.f62418d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f62415a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f62415a) {
                return;
            }
            boolean z10 = BottomAppBar.this.f62395l0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m59756C0(bottomAppBar.f62395l0);
            BottomAppBar.this.m59762I0(this.f62416b, this.f62417c, this.f62418d, z10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    public class RunnableC10294e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActionMenuView f62420a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f62421b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f62422c;

        public RunnableC10294e(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f62420a = actionMenuView;
            this.f62421b = i10;
            this.f62422c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f62420a;
            actionMenuView.setTranslationX(BottomAppBar.this.m59772w0(actionMenuView, this.f62421b, this.f62422c));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    public class C10295f extends AnimatorListenerAdapter {
        public C10295f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f62402s0.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonM59770u0 = BottomAppBar.this.m59770u0();
            if (floatingActionButtonM59770u0 != null) {
                floatingActionButtonM59770u0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    public interface InterfaceC10296g {
        /* JADX INFO: renamed from: a */
        void m59786a(BottomAppBar bottomAppBar);

        /* JADX INFO: renamed from: b */
        void m59787b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: renamed from: B0 */
    private Drawable m59732B0(Drawable drawable) {
        if (drawable == null || this.f62381U == null) {
            return drawable;
        }
        Drawable drawableM81062r = C15846a.m81062r(drawable.mutate());
        C15846a.m81058n(drawableM81062r, this.f62381U.intValue());
        return drawableM81062r;
    }

    /* JADX INFO: renamed from: J0 */
    public static void m59733J0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.C0737f c0737f = (CoordinatorLayout.C0737f) view.getLayoutParams();
        c0737f.f3654d = 17;
        int i10 = bottomAppBar.f62387d0;
        if (i10 == 1) {
            c0737f.f3654d = 17 | 48;
        }
        if (i10 == 0) {
            c0737f.f3654d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f62399p0;
    }

    private int getFabAlignmentAnimationDuration() {
        return C19501i.m93683f(getContext(), f62379u0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m59773x0(this.f62385b0);
    }

    private float getFabTranslationY() {
        if (this.f62387d0 == 1) {
            return -getTopEdgeTreatment().m59788c();
        }
        View viewM59771v0 = m59771v0();
        return viewM59771v0 != null ? (-((getMeasuredHeight() + getBottomInset()) - viewM59771v0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f62401r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f62400q0;
    }

    private C10298b getTopEdgeTreatment() {
        return (C10298b) this.f62382V.m944E().m1024p();
    }

    /* JADX INFO: renamed from: A0 */
    public final void m59755A0(int i10) {
        if (this.f62385b0 == i10 || !C0762c1.m3983T(this)) {
            return;
        }
        Animator animator = this.f62383W;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f62386c0 == 1) {
            m59766q0(i10, arrayList);
        } else {
            m59765p0(i10, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(C19501i.m93684g(getContext(), f62380v0, C13670a.f76473a));
        this.f62383W = animatorSet;
        animatorSet.addListener(new C10290a());
        this.f62383W.start();
    }

    /* JADX INFO: renamed from: C0 */
    public void m59756C0(int i10) {
        if (i10 != 0) {
            this.f62395l0 = 0;
            getMenu().clear();
            mo2458x(i10);
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m59757D0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f62384a0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m59774y0()) {
            m59761H0(actionMenuView, this.f62385b0, this.f62397n0);
        } else {
            m59761H0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m59758E0() {
        getTopEdgeTreatment().m59798n(getFabTranslationX());
        this.f62382V.m967c0((this.f62397n0 && m59774y0() && this.f62387d0 == 1) ? 1.0f : LlmConfig.TEMPERATURE_MIN);
        View viewM59771v0 = m59771v0();
        if (viewM59771v0 != null) {
            viewM59771v0.setTranslationY(getFabTranslationY());
            viewM59771v0.setTranslationX(getFabTranslationX());
        }
    }

    /* JADX INFO: renamed from: F0 */
    public void m59759F0(int i10, int i11) {
        this.f62395l0 = i11;
        this.f62396m0 = true;
        m59775z0(i10, this.f62397n0);
        m59755A0(i10);
        this.f62385b0 = i10;
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m59760G0(int i10) {
        float f10 = i10;
        if (f10 == getTopEdgeTreatment().m59792h()) {
            return false;
        }
        getTopEdgeTreatment().m59797m(f10);
        this.f62382V.invalidateSelf();
        return true;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m59761H0(ActionMenuView actionMenuView, int i10, boolean z10) {
        m59762I0(actionMenuView, i10, z10, false);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m59762I0(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        RunnableC10294e runnableC10294e = new RunnableC10294e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(runnableC10294e);
        } else {
            runnableC10294e.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f62382V.m948I();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0733b
    public Behavior getBehavior() {
        if (this.f62398o0 == null) {
            this.f62398o0 = new Behavior();
        }
        return this.f62398o0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m59788c();
    }

    public int getFabAlignmentMode() {
        return this.f62385b0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f62389f0;
    }

    public int getFabAnchorMode() {
        return this.f62387d0;
    }

    public int getFabAnimationMode() {
        return this.f62386c0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m59790f();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m59791g();
    }

    public boolean getHideOnScroll() {
        return this.f62392i0;
    }

    public int getMenuAlignmentMode() {
        return this.f62390g0;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m59763n0(FloatingActionButton floatingActionButton) {
        floatingActionButton.m60481e(this.f62402s0);
        floatingActionButton.m60482f(new C10295f());
        floatingActionButton.m60483g(null);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m59764o0() {
        Animator animator = this.f62384a0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f62383W;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1007f(this, this.f62382V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            m59764o0();
            m59758E0();
            final View viewM59771v0 = m59771v0();
            if (viewM59771v0 != null && C0762c1.m3983T(viewM59771v0)) {
                viewM59771v0.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewM59771v0.requestLayout();
                    }
                });
            }
        }
        m59757D0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f62385b0 = savedState.f62408a;
        this.f62397n0 = savedState.f62409b;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f62408a = this.f62385b0;
        savedState.f62409b = this.f62397n0;
        return savedState;
    }

    /* JADX INFO: renamed from: p0 */
    public void m59765p0(int i10, List<Animator> list) {
        FloatingActionButton floatingActionButtonM59770u0 = m59770u0();
        if (floatingActionButtonM59770u0 == null || floatingActionButtonM59770u0.m60489m()) {
            return;
        }
        m59769t0();
        floatingActionButtonM59770u0.m60487k(new C10291b(i10));
    }

    /* JADX INFO: renamed from: q0 */
    public final void m59766q0(int i10, List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m59770u0(), "translationX", m59773x0(i10));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m59767r0(int i10, boolean z10, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - m59772w0(actionMenuView, i10, z10)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", LlmConfig.TEMPERATURE_MIN);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new C10293d(actionMenuView, i10, z10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m59768s0() {
        ArrayList<InterfaceC10296g> arrayList;
        int i10 = this.f62393j0 - 1;
        this.f62393j0 = i10;
        if (i10 != 0 || (arrayList = this.f62394k0) == null) {
            return;
        }
        Iterator<InterfaceC10296g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m59786a(this);
        }
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C15846a.m81059o(this.f62382V, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m59793i(f10);
            this.f62382V.invalidateSelf();
            m59758E0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.f62382V.m965a0(f10);
        getBehavior().m59711M(this, this.f62382V.m943D() - this.f62382V.m942C());
    }

    public void setFabAlignmentMode(int i10) {
        m59759F0(i10, 0);
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f62389f0 != i10) {
            this.f62389f0 = i10;
            m59758E0();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f62387d0 = i10;
        m59758E0();
        View viewM59771v0 = m59771v0();
        if (viewM59771v0 != null) {
            m59733J0(this, viewM59771v0);
            viewM59771v0.requestLayout();
            this.f62382V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f62386c0 = i10;
    }

    public void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().m59789d()) {
            getTopEdgeTreatment().m59794j(f10);
            this.f62382V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().m59795k(f10);
            this.f62382V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m59796l(f10);
            this.f62382V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f62392i0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f62390g0 != i10) {
            this.f62390g0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m59761H0(actionMenuView, this.f62385b0, m59774y0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m59732B0(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f62381U = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: t0 */
    public final void m59769t0() {
        ArrayList<InterfaceC10296g> arrayList;
        int i10 = this.f62393j0;
        this.f62393j0 = i10 + 1;
        if (i10 != 0 || (arrayList = this.f62394k0) == null) {
            return;
        }
        Iterator<InterfaceC10296g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m59787b(this);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final FloatingActionButton m59770u0() {
        View viewM59771v0 = m59771v0();
        if (viewM59771v0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewM59771v0;
        }
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public final View m59771v0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public int m59772w0(ActionMenuView actionMenuView, int i10, boolean z10) {
        int dimensionPixelOffset = 0;
        if (this.f62390g0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean zM60789h = C10412w.m60789h(this);
        int measuredWidth = zM60789h ? getMeasuredWidth() : 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0593g) && (((Toolbar.C0593g) childAt.getLayoutParams()).f1892a & 8388615) == 8388611) {
                measuredWidth = zM60789h ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zM60789h ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i12 = zM60789h ? this.f62400q0 : -this.f62401r0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.m3_bottomappbar_horizontal_padding);
            if (!zM60789h) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i12) + dimensionPixelOffset);
    }

    /* JADX INFO: renamed from: x0 */
    public final float m59773x0(int i10) {
        boolean zM60789h = C10412w.m60789h(this);
        if (i10 != 1) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        View viewM59771v0 = m59771v0();
        return ((getMeasuredWidth() / 2) - ((zM60789h ? this.f62401r0 : this.f62400q0) + ((this.f62389f0 == -1 || viewM59771v0 == null) ? this.f62388e0 : (viewM59771v0.getMeasuredWidth() / 2) + this.f62389f0))) * (zM60789h ? -1 : 1);
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m59774y0() {
        FloatingActionButton floatingActionButtonM59770u0 = m59770u0();
        return floatingActionButtonM59770u0 != null && floatingActionButtonM59770u0.m60490n();
    }

    /* JADX INFO: renamed from: z0 */
    public final void m59775z0(int i10, boolean z10) {
        if (!C0762c1.m3983T(this)) {
            this.f62396m0 = false;
            m59756C0(this.f62395l0);
            return;
        }
        Animator animator = this.f62384a0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m59774y0()) {
            i10 = 0;
            z10 = false;
        }
        m59767r0(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f62384a0 = animatorSet;
        animatorSet.addListener(new C10292c());
        this.f62384a0.start();
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: m */
        public final Rect f62403m;

        /* JADX INFO: renamed from: n */
        public WeakReference<BottomAppBar> f62404n;

        /* JADX INFO: renamed from: o */
        public int f62405o;

        /* JADX INFO: renamed from: p */
        public final View.OnLayoutChangeListener f62406p;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        public class ViewOnLayoutChangeListenerC10288a implements View.OnLayoutChangeListener {
            public ViewOnLayoutChangeListenerC10288a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f62404n.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.getMeasuredContentRect(Behavior.this.f62403m);
                    int iHeight = Behavior.this.f62403m.height();
                    bottomAppBar.m59760G0(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m1026r().mo926a(new RectF(Behavior.this.f62403m)));
                    height = iHeight;
                }
                CoordinatorLayout.C0737f c0737f = (CoordinatorLayout.C0737f) view.getLayoutParams();
                if (Behavior.this.f62405o == 0) {
                    if (bottomAppBar.f62387d0 == 1) {
                        ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) c0737f).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c0737f).rightMargin = bottomAppBar.getRightInset();
                    if (C10412w.m60789h(view)) {
                        ((ViewGroup.MarginLayoutParams) c0737f).leftMargin += bottomAppBar.f62388e0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0737f).rightMargin += bottomAppBar.f62388e0;
                    }
                }
                bottomAppBar.m59758E0();
            }
        }

        public Behavior() {
            this.f62406p = new ViewOnLayoutChangeListenerC10288a();
            this.f62403m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public boolean mo3722p(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f62404n = new WeakReference<>(bottomAppBar);
            View viewM59771v0 = bottomAppBar.m59771v0();
            if (viewM59771v0 != null && !C0762c1.m3983T(viewM59771v0)) {
                BottomAppBar.m59733J0(bottomAppBar, viewM59771v0);
                this.f62405o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0737f) viewM59771v0.getLayoutParams())).bottomMargin;
                if (viewM59771v0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewM59771v0;
                    if (bottomAppBar.f62387d0 == 0 && bottomAppBar.f62391h0) {
                        C0762c1.m4035w0(floatingActionButton, LlmConfig.TEMPERATURE_MIN);
                        floatingActionButton.setCompatElevation(LlmConfig.TEMPERATURE_MIN);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(R$animator.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(R$animator.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.m59763n0(floatingActionButton);
                }
                viewM59771v0.addOnLayoutChangeListener(this.f62406p);
                bottomAppBar.m59758E0();
            }
            coordinatorLayout.m3664C(bottomAppBar, i10);
            return super.mo3722p(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public boolean mo3707E(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            return bottomAppBar.getHideOnScroll() && super.mo3707E(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f62406p = new ViewOnLayoutChangeListenerC10288a();
            this.f62403m = new Rect();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10289a();

        /* JADX INFO: renamed from: a */
        public int f62408a;

        /* JADX INFO: renamed from: b */
        public boolean f62409b;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$SavedState$a */
        public class C10289a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f62408a = parcel.readInt();
            this.f62409b = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f62408a);
            parcel.writeInt(this.f62409b ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
