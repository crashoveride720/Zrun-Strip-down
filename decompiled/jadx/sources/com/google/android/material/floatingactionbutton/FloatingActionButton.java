package com.google.android.material.floatingactionbutton;

import ag.C0218l;
import ag.InterfaceC0221o;
import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.C0617i;
import androidx.appcompat.widget.C0629o;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.C10392c;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.google.android.material.internal.C10413x;
import com.google.android.material.stateful.ExtendableSavedState;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.List;
import p333ff.C13677h;
import p333ff.InterfaceC13680k;
import p470m1.C15846a;
import p490n6.C16412h0;
import p626sf.C18488b;
import p626sf.InterfaceC18487a;
import p630t1.C18595i;
import p731xf.C20156c;
import p783zf.InterfaceC21247b;
import tf.C18883b;

/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends C10413x implements InterfaceC18487a, InterfaceC0221o, CoordinatorLayout.InterfaceC0733b {

    /* JADX INFO: renamed from: r */
    public static final int f62941r = R$style.Widget_Design_FloatingActionButton;

    /* JADX INFO: renamed from: b */
    public ColorStateList f62942b;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f62943c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f62944d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f62945e;

    /* JADX INFO: renamed from: f */
    public ColorStateList f62946f;

    /* JADX INFO: renamed from: g */
    public int f62947g;

    /* JADX INFO: renamed from: h */
    public int f62948h;

    /* JADX INFO: renamed from: i */
    public int f62949i;

    /* JADX INFO: renamed from: j */
    public int f62950j;

    /* JADX INFO: renamed from: k */
    public int f62951k;

    /* JADX INFO: renamed from: l */
    public boolean f62952l;

    /* JADX INFO: renamed from: m */
    public final Rect f62953m;

    /* JADX INFO: renamed from: n */
    public final Rect f62954n;

    /* JADX INFO: renamed from: o */
    public final C0629o f62955o;

    /* JADX INFO: renamed from: p */
    public final C18488b f62956p;

    /* JADX INFO: renamed from: q */
    public C10383a f62957q;

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    public class C10379a implements C10383a.k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC10380b f62961a;

        public C10379a(AbstractC10380b abstractC10380b) {
            this.f62961a = abstractC10380b;
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.k
        /* JADX INFO: renamed from: a */
        public void mo60504a() {
            this.f62961a.mo59785b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.k
        /* JADX INFO: renamed from: b */
        public void mo60505b() {
            this.f62961a.mo59784a(FloatingActionButton.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    public static abstract class AbstractC10380b {
        /* JADX INFO: renamed from: a */
        public void mo59784a(FloatingActionButton floatingActionButton) {
        }

        /* JADX INFO: renamed from: b */
        public void mo59785b(FloatingActionButton floatingActionButton) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    public class C10381c implements InterfaceC21247b {
        public C10381c() {
        }

        @Override // p783zf.InterfaceC21247b
        /* JADX INFO: renamed from: a */
        public void mo60506a(int i10, int i11, int i12, int i13) {
            FloatingActionButton.this.f62953m.set(i10, i11, i12, i13);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i10 + floatingActionButton.f62950j, i11 + FloatingActionButton.this.f62950j, i12 + FloatingActionButton.this.f62950j, i13 + FloatingActionButton.this.f62950j);
        }

        @Override // p783zf.InterfaceC21247b
        /* JADX INFO: renamed from: b */
        public void mo60507b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // p783zf.InterfaceC21247b
        /* JADX INFO: renamed from: c */
        public boolean mo60508c() {
            return FloatingActionButton.this.f62952l;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    public class C10382d<T extends FloatingActionButton> implements C10383a.j {
        public C10382d(InterfaceC13680k<T> interfaceC13680k) {
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.j
        /* JADX INFO: renamed from: a */
        public void mo60509a() {
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.C10383a.j
        /* JADX INFO: renamed from: b */
        public void mo60510b() {
            throw null;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C10382d) {
                throw null;
            }
            return false;
        }

        public int hashCode() {
            throw null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f62941r;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f62953m = new Rect();
        this.f62954n = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM60772i = C10409t.m60772i(context2, attributeSet, R$styleable.FloatingActionButton, i10, i11, new int[0]);
        this.f62942b = C20156c.m95361a(context2, typedArrayM60772i, R$styleable.FloatingActionButton_backgroundTint);
        this.f62943c = C10412w.m60790i(typedArrayM60772i.getInt(R$styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f62946f = C20156c.m95361a(context2, typedArrayM60772i, R$styleable.FloatingActionButton_rippleColor);
        this.f62948h = typedArrayM60772i.getInt(R$styleable.FloatingActionButton_fabSize, -1);
        this.f62949i = typedArrayM60772i.getDimensionPixelSize(R$styleable.FloatingActionButton_fabCustomSize, 0);
        this.f62947g = typedArrayM60772i.getDimensionPixelSize(R$styleable.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayM60772i.getDimension(R$styleable.FloatingActionButton_elevation, LlmConfig.TEMPERATURE_MIN);
        float dimension2 = typedArrayM60772i.getDimension(R$styleable.FloatingActionButton_hoveredFocusedTranslationZ, LlmConfig.TEMPERATURE_MIN);
        float dimension3 = typedArrayM60772i.getDimension(R$styleable.FloatingActionButton_pressedTranslationZ, LlmConfig.TEMPERATURE_MIN);
        this.f62952l = typedArrayM60772i.getBoolean(R$styleable.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayM60772i.getDimensionPixelSize(R$styleable.FloatingActionButton_maxImageSize, 0));
        C13677h c13677hM72999b = C13677h.m72999b(context2, typedArrayM60772i, R$styleable.FloatingActionButton_showMotionSpec);
        C13677h c13677hM72999b2 = C13677h.m72999b(context2, typedArrayM60772i, R$styleable.FloatingActionButton_hideMotionSpec);
        C0218l c0218lM1053m = C0218l.m1015g(context2, attributeSet, i10, i11, C0218l.f858m).m1053m();
        boolean z10 = typedArrayM60772i.getBoolean(R$styleable.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayM60772i.getBoolean(R$styleable.FloatingActionButton_android_enabled, true));
        typedArrayM60772i.recycle();
        C0629o c0629o = new C0629o(this);
        this.f62955o = c0629o;
        c0629o.m2701g(attributeSet, i10);
        this.f62956p = new C18488b(this);
        getImpl().m60538X(c0218lM1053m);
        getImpl().mo60568x(this.f62942b, this.f62943c, this.f62946f, this.f62947g);
        getImpl().m60534T(dimensionPixelSize);
        getImpl().m60528N(dimension);
        getImpl().m60531Q(dimension2);
        getImpl().m60535U(dimension3);
        getImpl().m60539Y(c13677hM72999b);
        getImpl().m60530P(c13677hM72999b2);
        getImpl().m60529O(z10);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private C10383a getImpl() {
        if (this.f62957q == null) {
            this.f62957q = m60484h();
        }
        return this.f62957q;
    }

    @Override // p626sf.InterfaceC18487a
    /* JADX INFO: renamed from: a */
    public boolean mo60480a() {
        return this.f62956p.m89675c();
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo60519E(getDrawableState());
    }

    /* JADX INFO: renamed from: e */
    public void m60481e(Animator.AnimatorListener animatorListener) {
        getImpl().m60545e(animatorListener);
    }

    /* JADX INFO: renamed from: f */
    public void m60482f(Animator.AnimatorListener animatorListener) {
        getImpl().m60547f(animatorListener);
    }

    /* JADX INFO: renamed from: g */
    public void m60483g(InterfaceC13680k<? extends FloatingActionButton> interfaceC13680k) {
        getImpl().m60549g(new C10382d(interfaceC13680k));
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f62942b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f62943c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0733b
    public CoordinatorLayout.AbstractC0734c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo60557m();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m60560p();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m60563s();
    }

    public Drawable getContentBackground() {
        return getImpl().m60556l();
    }

    @Deprecated
    public boolean getContentRect(Rect rect) {
        if (!C0762c1.m3983T(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m60491o(rect);
        return true;
    }

    public int getCustomSize() {
        return this.f62949i;
    }

    public int getExpandedComponentIdHint() {
        return this.f62956p.m89674b();
    }

    public C13677h getHideMotionSpec() {
        return getImpl().m60559o();
    }

    public void getMeasuredContentRect(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m60491o(rect);
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f62946f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f62946f;
    }

    public C0218l getShapeAppearanceModel() {
        return (C0218l) C18595i.m90007g(getImpl().m60564t());
    }

    public C13677h getShowMotionSpec() {
        return getImpl().m60565u();
    }

    public int getSize() {
        return this.f62948h;
    }

    public int getSizeDimension() {
        return m60485i(this.f62948h);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f62944d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f62945e;
    }

    public boolean getUseCompatPadding() {
        return this.f62952l;
    }

    /* JADX INFO: renamed from: h */
    public final C10383a m60484h() {
        return new C18883b(this, new C10381c());
    }

    /* JADX INFO: renamed from: i */
    public final int m60485i(int i10) {
        int i11 = this.f62949i;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            return i10 != 1 ? resources.getDimensionPixelSize(R$dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R$dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m60485i(1) : m60485i(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m60486j(Rect rect) {
        getMeasuredContentRect(rect);
        int i10 = -this.f62957q.m60566v();
        rect.inset(i10, i10);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo60515A();
    }

    /* JADX INFO: renamed from: k */
    public void m60487k(AbstractC10380b abstractC10380b) {
        m60488l(abstractC10380b, true);
    }

    /* JADX INFO: renamed from: l */
    public void m60488l(AbstractC10380b abstractC10380b, boolean z10) {
        getImpl().m60567w(m60495s(abstractC10380b), z10);
    }

    /* JADX INFO: renamed from: m */
    public boolean m60489m() {
        return getImpl().m60569y();
    }

    /* JADX INFO: renamed from: n */
    public boolean m60490n() {
        return getImpl().m60570z();
    }

    /* JADX INFO: renamed from: o */
    public final void m60491o(Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f62953m;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m60516B();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m60518D();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f62950j = (sizeDimension - this.f62951k) / 2;
        getImpl().m60548f0();
        int iMin = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f62953m;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.getSuperState());
        this.f62956p.m89676d((Bundle) C18595i.m90007g(extendableSavedState.extendableStates.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        extendableSavedState.extendableStates.put("expandableWidgetHelper", this.f62956p.m89677e());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            m60486j(this.f62954n);
            if (!this.f62954n.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public final void m60492p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f62944d;
        if (colorStateList == null) {
            C15846a.m81047c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f62945e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C0617i.m2579e(colorForState, mode));
    }

    /* JADX INFO: renamed from: q */
    public void m60493q(AbstractC10380b abstractC10380b) {
        m60494r(abstractC10380b, true);
    }

    /* JADX INFO: renamed from: r */
    public void m60494r(AbstractC10380b abstractC10380b, boolean z10) {
        getImpl().m60543c0(m60495s(abstractC10380b), z10);
    }

    /* JADX INFO: renamed from: s */
    public final C10383a.k m60495s(AbstractC10380b abstractC10380b) {
        if (abstractC10380b == null) {
            return null;
        }
        return new C10379a(abstractC10380b);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f62942b != colorStateList) {
            this.f62942b = colorStateList;
            getImpl().m60526L(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f62943c != mode) {
            this.f62943c = mode;
            getImpl().m60527M(mode);
        }
    }

    public void setCompatElevation(float f10) {
        getImpl().m60528N(f10);
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        getImpl().m60531Q(f10);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        getImpl().m60535U(f10);
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("Custom size must be non-negative");
        } else if (i10 != this.f62949i) {
            this.f62949i = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        getImpl().m60550g0(f10);
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().m60558n()) {
            getImpl().m60529O(z10);
            requestLayout();
        }
    }

    public boolean setExpanded(boolean z10) {
        return this.f62956p.m89678f(z10);
    }

    public void setExpandedComponentIdHint(int i10) {
        this.f62956p.m89679g(i10);
    }

    public void setHideMotionSpec(C13677h c13677h) {
        getImpl().m60530P(c13677h);
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(C13677h.m73000c(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m60546e0();
            if (this.f62944d != null) {
                m60492p();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f62955o.m2703i(i10);
        m60492p();
    }

    public void setMaxImageSize(int i10) {
        this.f62951k = i10;
        getImpl().m60533S(i10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f62946f != colorStateList) {
            this.f62946f = colorStateList;
            getImpl().mo60536V(this.f62946f);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        getImpl().m60523I();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        getImpl().m60523I();
    }

    public void setShadowPaddingEnabled(boolean z10) {
        getImpl().m60537W(z10);
    }

    @Override // ag.InterfaceC0221o
    public void setShapeAppearanceModel(C0218l c0218l) {
        getImpl().m60538X(c0218l);
    }

    public void setShowMotionSpec(C13677h c13677h) {
        getImpl().m60539Y(c13677h);
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(C13677h.m73000c(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f62949i = 0;
        if (i10 != this.f62948h) {
            this.f62948h = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f62944d != colorStateList) {
            this.f62944d = colorStateList;
            m60492p();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f62945e != mode) {
            this.f62945e = mode;
            m60492p();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().m60524J();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().m60524J();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().m60524J();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f62952l != z10) {
            this.f62952l = z10;
            getImpl().mo60517C();
        }
    }

    @Override // com.google.android.material.internal.C10413x, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo3712f(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo3712f(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: L */
        public /* bridge */ /* synthetic */ boolean mo3718l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo3718l(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: M */
        public /* bridge */ /* synthetic */ boolean mo3722p(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i10) {
            return super.mo3722p(coordinatorLayout, floatingActionButton, i10);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ void mo3717k(CoordinatorLayout.C0737f c0737f) {
            super.mo3717k(c0737f);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0734c<T> {

        /* JADX INFO: renamed from: a */
        public Rect f62958a;

        /* JADX INFO: renamed from: b */
        public AbstractC10380b f62959b;

        /* JADX INFO: renamed from: c */
        public boolean f62960c;

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FloatingActionButton_Behavior_Layout);
            this.f62960c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: J */
        private static boolean m60496J(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0737f) {
                return ((CoordinatorLayout.C0737f) layoutParams).m3738f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo3712f(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f62953m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* JADX INFO: renamed from: K */
        public final void m60498K(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i10;
            Rect rect = floatingActionButton.f62953m;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C0737f c0737f = (CoordinatorLayout.C0737f) floatingActionButton.getLayoutParams();
            int i11 = 0;
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0737f).rightMargin) {
                i10 = rect.right;
            } else {
                i10 = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0737f).leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0737f).bottomMargin) {
                i11 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0737f).topMargin) {
                i11 = -rect.top;
            }
            if (i11 != 0) {
                C0762c1.m3989Z(floatingActionButton, i11);
            }
            if (i10 != 0) {
                C0762c1.m3988Y(floatingActionButton, i10);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean mo3718l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m60502O(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!m60496J(view)) {
                return false;
            }
            m60503P(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean mo3722p(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i10) {
            List<View> dependencies = coordinatorLayout.getDependencies(floatingActionButton);
            int size = dependencies.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = dependencies.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (m60496J(view) && m60503P(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m60502O(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m3664C(floatingActionButton, i10);
            m60498K(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: N */
        public final boolean m60501N(View view, FloatingActionButton floatingActionButton) {
            return this.f62960c && ((CoordinatorLayout.C0737f) floatingActionButton.getLayoutParams()).m3737e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* JADX INFO: renamed from: O */
        public final boolean m60502O(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m60501N(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f62958a == null) {
                this.f62958a = new Rect();
            }
            Rect rect = this.f62958a;
            C10392c.m60655a(coordinatorLayout, appBarLayout, rect);
            int i10 = rect.bottom;
            int minimumHeightForVisibleOverlappingContent = appBarLayout.getMinimumHeightForVisibleOverlappingContent();
            AbstractC10380b abstractC10380b = this.f62959b;
            if (i10 <= minimumHeightForVisibleOverlappingContent) {
                floatingActionButton.m60488l(abstractC10380b, false);
                return true;
            }
            floatingActionButton.m60494r(abstractC10380b, false);
            return true;
        }

        /* JADX INFO: renamed from: P */
        public final boolean m60503P(View view, FloatingActionButton floatingActionButton) {
            if (!m60501N(view, floatingActionButton)) {
                return false;
            }
            CoordinatorLayout.C0737f c0737f = (CoordinatorLayout.C0737f) floatingActionButton.getLayoutParams();
            int top = view.getTop();
            int height = (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) c0737f).topMargin;
            AbstractC10380b abstractC10380b = this.f62959b;
            if (top < height) {
                floatingActionButton.m60488l(abstractC10380b, false);
                return true;
            }
            floatingActionButton.m60494r(abstractC10380b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: k */
        public void mo3717k(CoordinatorLayout.C0737f c0737f) {
            if (c0737f.f3658h == 0) {
                c0737f.f3658h = 80;
            }
        }

        public BaseBehavior() {
            this.f62960c = true;
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.floatingActionButtonStyle);
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }
}
