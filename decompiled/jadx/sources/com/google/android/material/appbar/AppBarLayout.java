package com.google.android.material.appbar;

import ag.C0214h;
import ag.C0215i;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0750a;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.InterfaceC0771e0;
import androidx.customview.view.AbsSavedState;
import com.baidu.platform.comapi.UIMsg;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p333ff.C13670a;
import p355h.C14083a;
import p470m1.C15846a;
import p490n6.C16412h0;
import p503o1.C16638a;
import p579qf.C17664d;
import p646u1.C18939t;

/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.InterfaceC0733b {

    /* JADX INFO: renamed from: y */
    public static final int f62244y = R$style.Widget_Design_AppBarLayout;

    /* JADX INFO: renamed from: a */
    public int f62245a;

    /* JADX INFO: renamed from: b */
    public int f62246b;

    /* JADX INFO: renamed from: c */
    public int f62247c;

    /* JADX INFO: renamed from: d */
    public int f62248d;

    /* JADX INFO: renamed from: e */
    public boolean f62249e;

    /* JADX INFO: renamed from: f */
    public int f62250f;

    /* JADX INFO: renamed from: g */
    public C0758b2 f62251g;

    /* JADX INFO: renamed from: h */
    public List<InterfaceC10269a> f62252h;

    /* JADX INFO: renamed from: i */
    public boolean f62253i;

    /* JADX INFO: renamed from: j */
    public boolean f62254j;

    /* JADX INFO: renamed from: k */
    public boolean f62255k;

    /* JADX INFO: renamed from: l */
    public boolean f62256l;

    /* JADX INFO: renamed from: m */
    public int f62257m;

    /* JADX INFO: renamed from: n */
    public WeakReference<View> f62258n;

    /* JADX INFO: renamed from: o */
    public final boolean f62259o;

    /* JADX INFO: renamed from: p */
    public ValueAnimator f62260p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator.AnimatorUpdateListener f62261q;

    /* JADX INFO: renamed from: r */
    public final long f62262r;

    /* JADX INFO: renamed from: s */
    public final TimeInterpolator f62263s;

    /* JADX INFO: renamed from: t */
    public int[] f62264t;

    /* JADX INFO: renamed from: u */
    public Drawable f62265u;

    /* JADX INFO: renamed from: v */
    public Integer f62266v;

    /* JADX INFO: renamed from: w */
    public final float f62267w;

    /* JADX INFO: renamed from: x */
    public Behavior f62268x;

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$a */
    public interface InterfaceC10269a<T extends AppBarLayout> {
        /* JADX INFO: renamed from: a */
        void mo59586a(T t10, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$b */
    public static abstract class AbstractC10270b {
        /* JADX INFO: renamed from: a */
        public abstract void mo59587a(AppBarLayout appBarLayout, View view, float f10);
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$c */
    public static class C10271c extends AbstractC10270b {

        /* JADX INFO: renamed from: a */
        public final Rect f62280a = new Rect();

        /* JADX INFO: renamed from: b */
        public final Rect f62281b = new Rect();

        /* JADX INFO: renamed from: b */
        public static void m59588b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC10270b
        /* JADX INFO: renamed from: a */
        public void mo59587a(AppBarLayout appBarLayout, View view, float f10) {
            m59588b(this.f62280a, appBarLayout, view);
            float fAbs = this.f62280a.top - Math.abs(f10);
            if (fAbs > LlmConfig.TEMPERATURE_MIN) {
                C0762c1.m4033v0(view, null);
                view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
                view.setVisibility(0);
                return;
            }
            float fM83413a = 1.0f - C16638a.m83413a(Math.abs(fAbs / this.f62280a.height()), LlmConfig.TEMPERATURE_MIN, 1.0f);
            float fHeight = (-fAbs) - ((this.f62280a.height() * 0.3f) * (1.0f - (fM83413a * fM83413a)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f62281b);
            this.f62281b.offset(0, (int) (-fHeight));
            if (fHeight >= this.f62281b.height()) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
            C0762c1.m4033v0(view, this.f62281b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$e */
    public interface InterfaceC10273e extends InterfaceC10269a<AppBarLayout> {
    }

    /* JADX INFO: renamed from: a */
    public void m59509a(InterfaceC10269a interfaceC10269a) {
        if (this.f62252h == null) {
            this.f62252h = new ArrayList();
        }
        if (interfaceC10269a == null || this.f62252h.contains(interfaceC10269a)) {
            return;
        }
        this.f62252h.add(interfaceC10269a);
    }

    /* JADX INFO: renamed from: b */
    public void m59510b(InterfaceC10273e interfaceC10273e) {
        m59509a(interfaceC10273e);
    }

    /* JADX INFO: renamed from: c */
    public final void m59511c() {
        WeakReference<View> weakReference = this.f62258n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f62258n = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10272d;
    }

    /* JADX INFO: renamed from: d */
    public final Integer m59512d() {
        Drawable drawable = this.f62265u;
        if (drawable instanceof C0214h) {
            return Integer.valueOf(((C0214h) drawable).m940A());
        }
        ColorStateList colorStateListM86213f = C17664d.m86213f(drawable);
        if (colorStateListM86213f != null) {
            return Integer.valueOf(colorStateListM86213f.getDefaultColor());
        }
        return null;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m59530v()) {
            int iSave = canvas.save();
            canvas.translate(LlmConfig.TEMPERATURE_MIN, -this.f62245a);
            this.f62265u.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f62265u;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: e */
    public final View m59513e(View view) {
        int i10;
        if (this.f62258n == null && (i10 = this.f62257m) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f62257m);
            }
            if (viewFindViewById != null) {
                this.f62258n = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f62258n;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C10272d generateDefaultLayoutParams() {
        return new C10272d(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C10272d generateLayoutParams(AttributeSet attributeSet) {
        return new C10272d(getContext(), attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0733b
    public CoordinatorLayout.AbstractC0734c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f62268x = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int iM3954B;
        int i10 = this.f62247c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                C10272d c10272d = (C10272d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = c10272d.f62282a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) c10272d).topMargin + ((LinearLayout.LayoutParams) c10272d).bottomMargin;
                    if ((i12 & 8) != 0) {
                        iM3954B = C0762c1.m3954B(childAt);
                    } else {
                        if ((i12 & 2) != 0) {
                            iM3954B = measuredHeight - C0762c1.m3954B(childAt);
                        } else {
                            iMin = i13 + measuredHeight;
                        }
                        if (childCount == 0 && C0762c1.m4036x(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i11 += iMin;
                    }
                    iMin = i13 + iM3954B;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.f62247c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.f62248d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iM3954B = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C10272d c10272d = (C10272d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c10272d).topMargin + ((LinearLayout.LayoutParams) c10272d).bottomMargin;
                int i12 = c10272d.f62282a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iM3954B += measuredHeight;
                if ((i12 & 2) != 0) {
                    iM3954B -= C0762c1.m3954B(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iM3954B);
        this.f62248d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f62257m;
    }

    public C0214h getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof C0214h) {
            return (C0214h) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iM3954B = C0762c1.m3954B(this);
        if (iM3954B == 0) {
            int childCount = getChildCount();
            iM3954B = childCount >= 1 ? C0762c1.m3954B(getChildAt(childCount - 1)) : 0;
            if (iM3954B == 0) {
                return getHeight() / 3;
            }
        }
        return (iM3954B * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f62250f;
    }

    public Drawable getStatusBarForeground() {
        return this.f62265u;
    }

    @Deprecated
    public float getTargetElevation() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    public final int getTopInset() {
        C0758b2 c0758b2 = this.f62251g;
        if (c0758b2 != null) {
            return c0758b2.m3872l();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f62246b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iM3954B = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C10272d c10272d = (C10272d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = c10272d.f62282a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iM3954B += measuredHeight + ((LinearLayout.LayoutParams) c10272d).topMargin + ((LinearLayout.LayoutParams) c10272d).bottomMargin;
                if (i11 == 0 && C0762c1.m4036x(childAt)) {
                    iM3954B -= getTopInset();
                }
                if ((i12 & 2) != 0) {
                    iM3954B -= C0762c1.m3954B(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iM3954B);
        this.f62246b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C10272d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new C10272d((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C10272d((ViewGroup.MarginLayoutParams) layoutParams) : new C10272d(layoutParams);
    }

    /* JADX INFO: renamed from: i */
    public boolean m59517i() {
        return this.f62249e;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m59518j() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((C10272d) getChildAt(i10).getLayoutParams()).m59593e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m59519k() {
        return getTotalScrollRange() != 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m59520l() {
        Behavior behavior = this.f62268x;
        BaseBehavior.SavedState savedStateM59571x0 = (behavior == null || this.f62246b == -1 || this.f62250f != 0) ? null : behavior.m59571x0(AbsSavedState.EMPTY_STATE, this);
        this.f62246b = -1;
        this.f62247c = -1;
        this.f62248d = -1;
        if (savedStateM59571x0 != null) {
            this.f62268x.m59570w0(savedStateM59571x0, false);
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m59521m() {
        return this.f62256l;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m59522n() {
        return getBackground() instanceof C0214h;
    }

    /* JADX INFO: renamed from: o */
    public void m59523o(int i10) {
        this.f62245a = i10;
        if (!willNotDraw()) {
            C0762c1.m4001f0(this);
        }
        List<InterfaceC10269a> list = this.f62252h;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC10269a interfaceC10269a = this.f62252h.get(i11);
                if (interfaceC10269a != null) {
                    interfaceC10269a.mo59586a(this, i10);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1006e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (this.f62264t == null) {
            this.f62264t = new int[4];
        }
        int[] iArr = this.f62264t;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f62254j;
        int i11 = R$attr.state_liftable;
        if (!z10) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (z10 && this.f62255k) ? R$attr.state_lifted : -R$attr.state_lifted;
        int i12 = R$attr.state_collapsible;
        if (!z10) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (z10 && this.f62255k) ? R$attr.state_collapsed : -R$attr.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m59511c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (C0762c1.m4036x(this) && m59532x()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C0762c1.m3989Z(getChildAt(childCount), topInset);
            }
        }
        m59520l();
        this.f62249e = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((C10272d) getChildAt(i14).getLayoutParams()).m59592d() != null) {
                this.f62249e = true;
                break;
            }
        }
        Drawable drawable = this.f62265u;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f62253i) {
            return;
        }
        if (!this.f62256l && !m59518j()) {
            z11 = false;
        }
        m59527s(z11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && C0762c1.m4036x(this) && m59532x()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C16638a.m83414b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m59520l();
    }

    /* JADX INFO: renamed from: p */
    public void m59524p() {
        this.f62250f = 0;
    }

    /* JADX INFO: renamed from: q */
    public void m59525q(boolean z10, boolean z11) {
        m59526r(z10, z11, true);
    }

    /* JADX INFO: renamed from: r */
    public final void m59526r(boolean z10, boolean z11, boolean z12) {
        this.f62250f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m59527s(boolean z10) {
        if (this.f62254j == z10) {
            return false;
        }
        this.f62254j = z10;
        refreshDrawableState();
        return true;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0215i.m1005d(this, f10);
    }

    public void setExpanded(boolean z10) {
        m59525q(z10, C0762c1.m3983T(this));
    }

    public void setLiftOnScroll(boolean z10) {
        this.f62256l = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f62257m = -1;
        if (view == null) {
            m59511c();
        } else {
            this.f62258n = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f62257m = i10;
        m59511c();
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f62253i = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 == 1) {
            super.setOrientation(i10);
        } else {
            C16412h0.m82600a("AppBarLayout is always vertical and does not support horizontal orientation");
        }
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f62265u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f62265u = drawable != null ? drawable.mutate() : null;
            this.f62266v = m59512d();
            Drawable drawable3 = this.f62265u;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f62265u.setState(getDrawableState());
                }
                C15846a.m81057m(this.f62265u, C0762c1.m3952A(this));
                this.f62265u.setVisible(getVisibility() == 0, false);
                this.f62265u.setCallback(this);
            }
            m59534z();
            C0762c1.m4001f0(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(C14083a.m74069b(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        C10278e.m59618a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f62265u;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m59528t(boolean z10) {
        return m59529u(z10, !this.f62253i);
    }

    /* JADX INFO: renamed from: u */
    public boolean m59529u(boolean z10, boolean z11) {
        if (!z11 || this.f62255k == z10) {
            return false;
        }
        this.f62255k = z10;
        refreshDrawableState();
        if (!m59522n()) {
            return true;
        }
        boolean z12 = this.f62259o;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        if (z12) {
            float f11 = z10 ? 0.0f : 1.0f;
            if (z10) {
                f10 = 1.0f;
            }
            m59533y(f11, f10);
            return true;
        }
        if (!this.f62256l) {
            return true;
        }
        float f12 = z10 ? 0.0f : this.f62267w;
        if (z10) {
            f10 = this.f62267w;
        }
        m59533y(f12, f10);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m59530v() {
        return this.f62265u != null && getTopInset() > 0;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f62265u;
    }

    /* JADX INFO: renamed from: w */
    public boolean m59531w(View view) {
        View viewM59513e = m59513e(view);
        if (viewM59513e != null) {
            view = viewM59513e;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m59532x() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !C0762c1.m4036x(childAt)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public final void m59533y(float f10, float f11) {
        ValueAnimator valueAnimator = this.f62260p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f62260p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f62262r);
        this.f62260p.setInterpolator(this.f62263s);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f62261q;
        if (animatorUpdateListener != null) {
            this.f62260p.addUpdateListener(animatorUpdateListener);
        }
        this.f62260p.start();
    }

    /* JADX INFO: renamed from: z */
    public final void m59534z() {
        setWillNotDraw(!m59530v());
    }

    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC10274a<T> {

        /* JADX INFO: renamed from: k */
        public int f62269k;

        /* JADX INFO: renamed from: l */
        public int f62270l;

        /* JADX INFO: renamed from: m */
        public ValueAnimator f62271m;

        /* JADX INFO: renamed from: n */
        public SavedState f62272n;

        /* JADX INFO: renamed from: o */
        public WeakReference<View> f62273o;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        public class C10267a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CoordinatorLayout f62274a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AppBarLayout f62275b;

            public C10267a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f62274a = coordinatorLayout;
                this.f62275b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.m59605T(this.f62274a, this.f62275b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        public class C10268b extends C0750a {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AppBarLayout f62277d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CoordinatorLayout f62278e;

            public C10268b(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f62277d = appBarLayout;
                this.f62278e = coordinatorLayout;
            }

            @Override // androidx.core.view.C0750a
            /* JADX INFO: renamed from: g */
            public void mo3809g(View view, C18939t c18939t) {
                View viewM59557j0;
                super.mo3809g(view, c18939t);
                c18939t.m91986g0(ScrollView.class.getName());
                if (this.f62277d.getTotalScrollRange() == 0 || (viewM59557j0 = BaseBehavior.this.m59557j0(this.f62278e)) == null || !BaseBehavior.this.m59554f0(this.f62277d)) {
                    return;
                }
                if (BaseBehavior.this.mo59545Q() != (-this.f62277d.getTotalScrollRange())) {
                    c18939t.m91975b(C18939t.a.f96185q);
                    c18939t.m92022z0(true);
                }
                if (BaseBehavior.this.mo59545Q() != 0) {
                    if (!viewM59557j0.canScrollVertically(-1)) {
                        c18939t.m91975b(C18939t.a.f96186r);
                        c18939t.m92022z0(true);
                    } else if ((-this.f62277d.getDownNestedPreScrollRange()) != 0) {
                        c18939t.m91975b(C18939t.a.f96186r);
                        c18939t.m92022z0(true);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.core.view.C0750a
            /* JADX INFO: renamed from: j */
            public boolean mo3812j(View view, int i10, Bundle bundle) {
                if (i10 == 4096) {
                    this.f62277d.setExpanded(false);
                    return true;
                }
                if (i10 != 8192) {
                    return super.mo3812j(view, i10, bundle);
                }
                if (BaseBehavior.this.mo59545Q() != 0) {
                    View viewM59557j0 = BaseBehavior.this.m59557j0(this.f62278e);
                    boolean zCanScrollVertically = viewM59557j0.canScrollVertically(-1);
                    AppBarLayout appBarLayout = this.f62277d;
                    if (!zCanScrollVertically) {
                        appBarLayout.setExpanded(true);
                        return true;
                    }
                    int i11 = -appBarLayout.getDownNestedPreScrollRange();
                    if (i11 != 0) {
                        BaseBehavior.this.mo3727u(this.f62278e, this.f62277d, viewM59557j0, 0, i11, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        public BaseBehavior() {
        }

        /* JADX INFO: renamed from: e0 */
        public static boolean m59538e0(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        /* JADX INFO: renamed from: h0 */
        public static View m59539h0(AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: A0 */
        public final void m59540A0(CoordinatorLayout coordinatorLayout, T t10) {
            int topInset = t10.getTopInset() + t10.getPaddingTop();
            int iMo59545Q = mo59545Q() - topInset;
            int iM59556i0 = m59556i0(t10, iMo59545Q);
            if (iM59556i0 >= 0) {
                View childAt = t10.getChildAt(iM59556i0);
                C10272d c10272d = (C10272d) childAt.getLayoutParams();
                int iM59591c = c10272d.m59591c();
                if ((iM59591c & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iM3954B = -childAt.getBottom();
                    if (iM59556i0 == 0 && C0762c1.m4036x(t10) && C0762c1.m4036x(childAt)) {
                        topInset2 -= t10.getTopInset();
                    }
                    if (m59538e0(iM59591c, 2)) {
                        iM3954B += C0762c1.m3954B(childAt);
                    } else if (m59538e0(iM59591c, 5)) {
                        int iM3954B2 = C0762c1.m3954B(childAt) + iM3954B;
                        if (iMo59545Q < iM3954B2) {
                            topInset2 = iM3954B2;
                        } else {
                            iM3954B = iM3954B2;
                        }
                    }
                    if (m59538e0(iM59591c, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) c10272d).topMargin;
                        iM3954B -= ((LinearLayout.LayoutParams) c10272d).bottomMargin;
                    }
                    m59549Z(coordinatorLayout, t10, C16638a.m83414b(m59551b0(iMo59545Q, iM3954B, topInset2) + topInset, -t10.getTotalScrollRange(), 0), LlmConfig.TEMPERATURE_MIN);
                }
            }
        }

        /* JADX INFO: renamed from: B0 */
        public final void m59541B0(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, boolean z10) {
            View viewM59539h0 = m59539h0(t10, i10);
            boolean zM59531w = false;
            if (viewM59539h0 != null) {
                int iM59591c = ((C10272d) viewM59539h0.getLayoutParams()).m59591c();
                if ((iM59591c & 1) != 0) {
                    int iM3954B = C0762c1.m3954B(viewM59539h0);
                    if (i11 <= 0 || (iM59591c & 12) == 0 ? !((iM59591c & 2) == 0 || (-i10) < (viewM59539h0.getBottom() - iM3954B) - t10.getTopInset()) : (-i10) >= (viewM59539h0.getBottom() - iM3954B) - t10.getTopInset()) {
                        zM59531w = true;
                    }
                }
            }
            if (t10.m59521m()) {
                zM59531w = t10.m59531w(m59555g0(coordinatorLayout));
            }
            boolean zM59528t = t10.m59528t(zM59531w);
            if (z10 || (zM59528t && m59573z0(coordinatorLayout, t10))) {
                if (t10.getBackground() != null) {
                    t10.getBackground().jumpToCurrentState();
                }
                if (t10.getForeground() != null) {
                    t10.getForeground().jumpToCurrentState();
                }
                if (t10.getStateListAnimator() != null) {
                    t10.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        @Override // com.google.android.material.appbar.AbstractC10274a
        /* JADX INFO: renamed from: Q */
        public int mo59545Q() {
            return mo59577I() + this.f62269k;
        }

        /* JADX INFO: renamed from: Y */
        public final void m59548Y(CoordinatorLayout coordinatorLayout, T t10) {
            if (C0762c1.m3978O(coordinatorLayout)) {
                return;
            }
            C0762c1.m4019o0(coordinatorLayout, new C10268b(t10, coordinatorLayout));
        }

        /* JADX INFO: renamed from: Z */
        public final void m59549Z(CoordinatorLayout coordinatorLayout, T t10, int i10, float f10) {
            int iAbs = Math.abs(mo59545Q() - i10);
            float fAbs = Math.abs(f10);
            m59550a0(coordinatorLayout, t10, i10, fAbs > LlmConfig.TEMPERATURE_MIN ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t10.getHeight()) + 1.0f) * 150.0f));
        }

        /* JADX INFO: renamed from: a0 */
        public final void m59550a0(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11) {
            int iMo59545Q = mo59545Q();
            ValueAnimator valueAnimator = this.f62271m;
            if (iMo59545Q == i10) {
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f62271m.cancel();
                return;
            }
            if (valueAnimator == null) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.f62271m = valueAnimator2;
                valueAnimator2.setInterpolator(C13670a.f76477e);
                this.f62271m.addUpdateListener(new C10267a(coordinatorLayout, t10));
            } else {
                valueAnimator.cancel();
            }
            this.f62271m.setDuration(Math.min(i11, UIMsg.MSG_MAP_PANO_DATA));
            this.f62271m.setIntValues(iMo59545Q, i10);
            this.f62271m.start();
        }

        /* JADX INFO: renamed from: b0 */
        public final int m59551b0(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        @Override // com.google.android.material.appbar.AbstractC10274a
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public boolean mo59542L(T t10) {
            WeakReference<View> weakReference = this.f62273o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: renamed from: d0 */
        public final boolean m59553d0(CoordinatorLayout coordinatorLayout, T t10, View view) {
            return t10.m59519k() && coordinatorLayout.getHeight() - view.getHeight() <= t10.getHeight();
        }

        /* JADX INFO: renamed from: f0 */
        public final boolean m59554f0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((C10272d) appBarLayout.getChildAt(i10).getLayoutParams()).f62282a != 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g0 */
        public final View m59555g0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof InterfaceC0771e0) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: i0 */
        public final int m59556i0(T t10, int i10) {
            int childCount = t10.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C10272d c10272d = (C10272d) childAt.getLayoutParams();
                if (m59538e0(c10272d.m59591c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c10272d).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c10272d).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: j0 */
        public final View m59557j0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.C0737f) childAt.getLayoutParams()).m3738f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.AbstractC10274a
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public int mo59543O(T t10) {
            return (-t10.getDownNestedScrollRange()) + t10.getTopInset();
        }

        @Override // com.google.android.material.appbar.AbstractC10274a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public int mo59544P(T t10) {
            return t10.getTotalScrollRange();
        }

        /* JADX INFO: renamed from: m0 */
        public final int m59560m0(T t10, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = t10.getChildCount();
            int topInset = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                C10272d c10272d = (C10272d) childAt.getLayoutParams();
                Interpolator interpolatorM59592d = c10272d.m59592d();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorM59592d == null) {
                        break;
                    }
                    int iM59591c = c10272d.m59591c();
                    if ((iM59591c & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) c10272d).topMargin + ((LinearLayout.LayoutParams) c10272d).bottomMargin;
                        if ((iM59591c & 2) != 0) {
                            topInset -= C0762c1.m3954B(childAt);
                        }
                    }
                    if (C0762c1.m4036x(childAt)) {
                        topInset -= t10.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f10 = topInset;
                    return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * interpolatorM59592d.getInterpolation((iAbs - childAt.getTop()) / f10)));
                }
            }
            return i10;
        }

        @Override // com.google.android.material.appbar.AbstractC10274a
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void mo59546R(CoordinatorLayout coordinatorLayout, T t10) {
            m59540A0(coordinatorLayout, t10);
            if (t10.m59521m()) {
                t10.m59528t(t10.m59531w(m59555g0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.C10276c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public boolean mo3722p(CoordinatorLayout coordinatorLayout, T t10, int i10) {
            boolean zMo3722p = super.mo3722p(coordinatorLayout, t10, i10);
            int pendingAction = t10.getPendingAction();
            SavedState savedState = this.f62272n;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -t10.getUpNestedPreScrollRange();
                        if (z10) {
                            m59549Z(coordinatorLayout, t10, i11, LlmConfig.TEMPERATURE_MIN);
                        } else {
                            m59605T(coordinatorLayout, t10, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            m59549Z(coordinatorLayout, t10, 0, LlmConfig.TEMPERATURE_MIN);
                        } else {
                            m59605T(coordinatorLayout, t10, 0);
                        }
                    }
                }
            } else if (savedState.fullyScrolled) {
                m59605T(coordinatorLayout, t10, -t10.getTotalScrollRange());
            } else if (savedState.fullyExpanded) {
                m59605T(coordinatorLayout, t10, 0);
            } else {
                View childAt = t10.getChildAt(savedState.firstVisibleChildIndex);
                m59605T(coordinatorLayout, t10, (-childAt.getBottom()) + (this.f62272n.firstVisibleChildAtMinimumHeight ? C0762c1.m3954B(childAt) + t10.getTopInset() : Math.round(childAt.getHeight() * this.f62272n.firstVisibleChildPercentageShown)));
            }
            t10.m59524p();
            this.f62272n = null;
            mo59578K(C16638a.m83414b(mo59577I(), -t10.getTotalScrollRange(), 0));
            m59541B0(coordinatorLayout, t10, mo59577I(), 0, true);
            t10.m59523o(mo59577I());
            m59548Y(coordinatorLayout, t10);
            return zMo3722p;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public boolean mo3723q(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0737f) t10.getLayoutParams())).height != -2) {
                return super.mo3723q(coordinatorLayout, t10, i10, i11, i12, i13);
            }
            coordinatorLayout.m3665D(t10, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0026  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public void mo3727u(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int[] iArr, int i12) {
            T t11;
            int i13;
            int downNestedPreScrollRange;
            if (i11 == 0) {
                t11 = t10;
            } else {
                if (i11 < 0) {
                    i13 = -t10.getTotalScrollRange();
                    downNestedPreScrollRange = t10.getDownNestedPreScrollRange() + i13;
                } else {
                    i13 = -t10.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i14 = i13;
                int i15 = downNestedPreScrollRange;
                if (i14 != i15) {
                    t11 = t10;
                    iArr[1] = m59604S(coordinatorLayout, t11, i11, i14, i15);
                } else {
                    t11 = t10;
                }
            }
            if (t11.m59521m()) {
                t11.m59528t(t11.m59531w(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void mo3730x(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            T t11;
            int i15;
            if (i13 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                i15 = i13;
                iArr[1] = m59604S(coordinatorLayout2, t11, i15, -t10.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                i15 = i13;
            }
            if (i15 == 0) {
                m59548Y(coordinatorLayout2, t11);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public void mo3704B(CoordinatorLayout coordinatorLayout, T t10, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                m59570w0((SavedState) parcelable, true);
                super.mo3704B(coordinatorLayout, t10, this.f62272n.getSuperState());
            } else {
                super.mo3704B(coordinatorLayout, t10, parcelable);
                this.f62272n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Parcelable mo3705C(CoordinatorLayout coordinatorLayout, T t10) {
            Parcelable parcelableMo3705C = super.mo3705C(coordinatorLayout, t10);
            SavedState savedStateM59571x0 = m59571x0(parcelableMo3705C, t10);
            return savedStateM59571x0 == null ? parcelableMo3705C : savedStateM59571x0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public boolean mo3707E(CoordinatorLayout coordinatorLayout, T t10, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t10.m59521m() || m59553d0(coordinatorLayout, t10, view));
            if (z10 && (valueAnimator = this.f62271m) != null) {
                valueAnimator.cancel();
            }
            this.f62273o = null;
            this.f62270l = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
        public void mo3709G(CoordinatorLayout coordinatorLayout, T t10, View view, int i10) {
            if (this.f62270l == 0 || i10 == 1) {
                m59540A0(coordinatorLayout, t10);
                if (t10.m59521m()) {
                    t10.m59528t(t10.m59531w(view));
                }
            }
            this.f62273o = new WeakReference<>(view);
        }

        /* JADX INFO: renamed from: w0 */
        public void m59570w0(SavedState savedState, boolean z10) {
            if (this.f62272n == null || z10) {
                this.f62272n = savedState;
            }
        }

        /* JADX INFO: renamed from: x0 */
        public SavedState m59571x0(Parcelable parcelable, T t10) {
            int iMo59577I = mo59577I();
            int childCount = t10.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t10.getChildAt(i10);
                int bottom = childAt.getBottom() + iMo59577I;
                if (childAt.getTop() + iMo59577I <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.EMPTY_STATE;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z10 = iMo59577I == 0;
                    savedState.fullyExpanded = z10;
                    savedState.fullyScrolled = !z10 && (-iMo59577I) >= t10.getTotalScrollRange();
                    savedState.firstVisibleChildIndex = i10;
                    savedState.firstVisibleChildAtMinimumHeight = bottom == C0762c1.m3954B(childAt) + t10.getTopInset();
                    savedState.firstVisibleChildPercentageShown = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.AbstractC10274a
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public int mo59547U(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12) {
            CoordinatorLayout coordinatorLayout2;
            T t11;
            int iMo59545Q = mo59545Q();
            int i13 = 0;
            if (i11 == 0 || iMo59545Q < i11 || iMo59545Q > i12) {
                coordinatorLayout2 = coordinatorLayout;
                t11 = t10;
                this.f62269k = 0;
            } else {
                int iM83414b = C16638a.m83414b(i10, i11, i12);
                if (iMo59545Q != iM83414b) {
                    int iM59560m0 = t10.m59517i() ? m59560m0(t10, iM83414b) : iM83414b;
                    boolean zMo59578K = mo59578K(iM59560m0);
                    int i14 = iMo59545Q - iM83414b;
                    this.f62269k = iM83414b - iM59560m0;
                    if (zMo59578K) {
                        while (i13 < t10.getChildCount()) {
                            C10272d c10272d = (C10272d) t10.getChildAt(i13).getLayoutParams();
                            AbstractC10270b abstractC10270bM59590b = c10272d.m59590b();
                            if (abstractC10270bM59590b != null && (c10272d.m59591c() & 1) != 0) {
                                abstractC10270bM59590b.mo59587a(t10, t10.getChildAt(i13), mo59577I());
                            }
                            i13++;
                        }
                    }
                    if (!zMo59578K && t10.m59517i()) {
                        coordinatorLayout.m3680g(t10);
                    }
                    t10.m59523o(mo59577I());
                    coordinatorLayout2 = coordinatorLayout;
                    t11 = t10;
                    m59541B0(coordinatorLayout2, t11, iM83414b, iM83414b < iMo59545Q ? -1 : 1, false);
                    i13 = i14;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    t11 = t10;
                }
            }
            m59548Y(coordinatorLayout2, t11);
            return i13;
        }

        /* JADX INFO: renamed from: z0 */
        public final boolean m59573z0(CoordinatorLayout coordinatorLayout, T t10) {
            List<View> dependents = coordinatorLayout.getDependents(t10);
            int size = dependents.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.AbstractC0734c abstractC0734cM3738f = ((CoordinatorLayout.C0737f) dependents.get(i10).getLayoutParams()).m3738f();
                if (abstractC0734cM3738f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) abstractC0734cM3738f).m59609O() != 0;
                }
            }
            return false;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new C10266a();
            boolean firstVisibleChildAtMinimumHeight;
            int firstVisibleChildIndex;
            float firstVisibleChildPercentageShown;
            boolean fullyExpanded;
            boolean fullyScrolled;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState$a */
            public class C10266a implements Parcelable.ClassLoaderCreator<SavedState> {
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
                this.fullyScrolled = parcel.readByte() != 0;
                this.fullyExpanded = parcel.readByte() != 0;
                this.firstVisibleChildIndex = parcel.readInt();
                this.firstVisibleChildPercentageShown = parcel.readFloat();
                this.firstVisibleChildAtMinimumHeight = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.fullyScrolled ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.fullyExpanded ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.firstVisibleChildIndex);
                parcel.writeFloat(this.firstVisibleChildPercentageShown);
                parcel.writeByte(this.firstVisibleChildAtMinimumHeight ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AbstractC10274a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: H */
        public /* bridge */ /* synthetic */ boolean mo3710H(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo3710H(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.C10276c
        /* JADX INFO: renamed from: I */
        public /* bridge */ /* synthetic */ int mo59577I() {
            return super.mo59577I();
        }

        @Override // com.google.android.material.appbar.C10276c
        /* JADX INFO: renamed from: K */
        public /* bridge */ /* synthetic */ boolean mo59578K(int i10) {
            return super.mo59578K(i10);
        }

        @Override // com.google.android.material.appbar.AbstractC10274a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: o */
        public /* bridge */ /* synthetic */ boolean mo3721o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo3721o(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o0 */
        public /* bridge */ /* synthetic */ boolean mo3722p(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            return super.mo3722p(coordinatorLayout, appBarLayout, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: p0 */
        public /* bridge */ /* synthetic */ boolean mo3723q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.mo3723q(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: q0 */
        public /* bridge */ /* synthetic */ void mo3727u(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.mo3727u(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: r0 */
        public /* bridge */ /* synthetic */ void mo3730x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.mo3730x(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: s0 */
        public /* bridge */ /* synthetic */ void mo3704B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo3704B(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: t0 */
        public /* bridge */ /* synthetic */ Parcelable mo3705C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo3705C(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: u0 */
        public /* bridge */ /* synthetic */ boolean mo3707E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            return super.mo3707E(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: v0 */
        public /* bridge */ /* synthetic */ void mo3709G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            super.mo3709G(coordinatorLayout, appBarLayout, view, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends AbstractC10275b {
        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingViewBehavior_Layout);
            m59611S(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: V */
        public static int m59579V(AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC0734c abstractC0734cM3738f = ((CoordinatorLayout.C0737f) appBarLayout.getLayoutParams()).m3738f();
            if (abstractC0734cM3738f instanceof BaseBehavior) {
                return ((BaseBehavior) abstractC0734cM3738f).mo59545Q();
            }
            return 0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: A */
        public boolean mo3703A(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayoutMo59580L = mo59580L(coordinatorLayout.getDependencies(view));
            if (appBarLayoutMo59580L != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f62302d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutMo59580L.m59525q(false, !z10);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.AbstractC10275b
        /* JADX INFO: renamed from: N */
        public float mo59581N(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iM59579V = m59579V(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iM59579V > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iM59579V / i10) + 1.0f;
                }
            }
            return LlmConfig.TEMPERATURE_MIN;
        }

        @Override // com.google.android.material.appbar.AbstractC10275b
        /* JADX INFO: renamed from: P */
        public int mo59582P(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo59582P(view);
        }

        @Override // com.google.android.material.appbar.AbstractC10275b
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public AppBarLayout mo59580L(List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: W */
        public final void m59584W(View view, View view2) {
            CoordinatorLayout.AbstractC0734c abstractC0734cM3738f = ((CoordinatorLayout.C0737f) view2.getLayoutParams()).m3738f();
            if (abstractC0734cM3738f instanceof BaseBehavior) {
                C0762c1.m3989Z(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC0734cM3738f).f62269k) + m59610Q()) - m59608M(view2));
            }
        }

        /* JADX INFO: renamed from: X */
        public final void m59585X(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m59521m()) {
                    appBarLayout.m59528t(appBarLayout.m59531w(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: i */
        public boolean mo3715i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: l */
        public boolean mo3718l(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m59584W(view, view2);
            m59585X(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: m */
        public void mo3719m(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C0762c1.m4019o0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.C10276c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: p */
        public /* bridge */ /* synthetic */ boolean mo3722p(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return super.mo3722p(coordinatorLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.AbstractC10275b, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: q */
        public /* bridge */ /* synthetic */ boolean mo3723q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return super.mo3723q(coordinatorLayout, view, i10, i11, i12, i13);
        }

        public ScrollingViewBehavior() {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$d */
    public static class C10272d extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        public int f62282a;

        /* JADX INFO: renamed from: b */
        public AbstractC10270b f62283b;

        /* JADX INFO: renamed from: c */
        public Interpolator f62284c;

        public C10272d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f62282a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AppBarLayout_Layout);
            this.f62282a = typedArrayObtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            m59594f(typedArrayObtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollEffect, 0));
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f62284c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC10270b m59589a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new C10271c();
        }

        /* JADX INFO: renamed from: b */
        public AbstractC10270b m59590b() {
            return this.f62283b;
        }

        /* JADX INFO: renamed from: c */
        public int m59591c() {
            return this.f62282a;
        }

        /* JADX INFO: renamed from: d */
        public Interpolator m59592d() {
            return this.f62284c;
        }

        /* JADX INFO: renamed from: e */
        public boolean m59593e() {
            int i10 = this.f62282a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        /* JADX INFO: renamed from: f */
        public void m59594f(int i10) {
            this.f62283b = m59589a(i10);
        }

        /* JADX INFO: renamed from: g */
        public void m59595g(int i10) {
            this.f62282a = i10;
        }

        public C10272d(int i10, int i11) {
            super(i10, i11);
            this.f62282a = 1;
        }

        public C10272d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f62282a = 1;
        }

        public C10272d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f62282a = 1;
        }

        public C10272d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f62282a = 1;
        }
    }
}
