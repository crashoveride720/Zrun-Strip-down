package com.google.android.material.card;

import ag.C0215i;
import ag.C0218l;
import ag.InterfaceC0221o;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import eg.C13368a;
import p355h.C14083a;
import p415jf.C14877b;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends CardView implements Checkable, InterfaceC0221o {

    /* JADX INFO: renamed from: n */
    public static final int[] f62573n = {R.attr.state_checkable};

    /* JADX INFO: renamed from: o */
    public static final int[] f62574o = {R.attr.state_checked};

    /* JADX INFO: renamed from: p */
    public static final int[] f62575p = {R$attr.state_dragged};

    /* JADX INFO: renamed from: q */
    public static final int f62576q = R$style.Widget_MaterialComponents_CardView;

    /* JADX INFO: renamed from: j */
    public final C14877b f62577j;

    /* JADX INFO: renamed from: k */
    public boolean f62578k;

    /* JADX INFO: renamed from: l */
    public boolean f62579l;

    /* JADX INFO: renamed from: m */
    public boolean f62580m;

    /* JADX INFO: renamed from: com.google.android.material.card.MaterialCardView$a */
    public interface InterfaceC10321a {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f62576q;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f62579l = false;
        this.f62580m = false;
        this.f62578k = true;
        TypedArray typedArrayM60772i = C10409t.m60772i(getContext(), attributeSet, R$styleable.MaterialCardView, i10, i11, new int[0]);
        C14877b c14877b = new C14877b(this, attributeSet, i10, i11);
        this.f62577j = c14877b;
        c14877b.m77188L(super.getCardBackgroundColor());
        c14877b.m77205b0(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c14877b.m77185I(typedArrayM60772i);
        typedArrayM60772i.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f62577j.m77224l().getBounds());
        return rectF;
    }

    /* JADX INFO: renamed from: f */
    public final void m59976f() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f62577j.m77222k();
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m59977g() {
        C14877b c14877b = this.f62577j;
        return c14877b != null && c14877b.m77182F();
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f62577j.m77226m();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f62577j.m77227n();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f62577j.m77228o();
    }

    public int getCheckedIconGravity() {
        return this.f62577j.m77229p();
    }

    public int getCheckedIconMargin() {
        return this.f62577j.m77230q();
    }

    public int getCheckedIconSize() {
        return this.f62577j.m77231r();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f62577j.m77232s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f62577j.m77179C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f62577j.m77179C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f62577j.m77179C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f62577j.m77179C().top;
    }

    public float getProgress() {
        return this.f62577j.m77236w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f62577j.m77234u();
    }

    public ColorStateList getRippleColor() {
        return this.f62577j.m77237x();
    }

    public C0218l getShapeAppearanceModel() {
        return this.f62577j.m77238y();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f62577j.m77239z();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f62577j.m77177A();
    }

    public int getStrokeWidth() {
        return this.f62577j.m77178B();
    }

    /* JADX INFO: renamed from: h */
    public boolean m59978h() {
        return this.f62580m;
    }

    /* JADX INFO: renamed from: i */
    public void m59979i(int i10, int i11, int i12, int i13) {
        super.m3260d(i10, i11, i12, i13);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f62579l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f62577j.m77213f0();
        C0215i.m1007f(this, this.f62577j.m77224l());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (m59977g()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62573n);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62574o);
        }
        if (m59978h()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62575p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(m59977g());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f62577j.m77186J(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f62578k) {
            if (!this.f62577j.m77181E()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f62577j.m77187K(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f62577j.m77188L(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        this.f62577j.m77217h0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f62577j.m77189M(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f62577j.m77190N(z10);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f62579l != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f62577j.m77193Q(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        if (this.f62577j.m77229p() != i10) {
            this.f62577j.m77194R(i10);
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.f62577j.m77195S(i10);
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.f62577j.m77195S(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconResource(int i10) {
        this.f62577j.m77193Q(C14083a.m74069b(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.f62577j.m77196T(i10);
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.f62577j.m77196T(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f62577j.m77197U(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        C14877b c14877b = this.f62577j;
        if (c14877b != null) {
            c14877b.m77213f0();
        }
    }

    public void setDragged(boolean z10) {
        if (this.f62580m != z10) {
            this.f62580m = z10;
            refreshDrawableState();
            m59976f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f62577j.m77221j0();
    }

    public void setOnCheckedChangeListener(InterfaceC10321a interfaceC10321a) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        this.f62577j.m77221j0();
        this.f62577j.m77215g0();
    }

    public void setProgress(float f10) {
        this.f62577j.m77199W(f10);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        this.f62577j.m77198V(f10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f62577j.m77200X(colorStateList);
    }

    public void setRippleColorResource(int i10) {
        this.f62577j.m77200X(C14083a.m74068a(getContext(), i10));
    }

    @Override // ag.InterfaceC0221o
    public void setShapeAppearanceModel(C0218l c0218l) {
        setClipToOutline(c0218l.m1029u(getBoundsAsRectF()));
        this.f62577j.m77201Y(c0218l);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f62577j.m77202Z(colorStateList);
        invalidate();
    }

    public void setStrokeWidth(int i10) {
        this.f62577j.m77203a0(i10);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        this.f62577j.m77221j0();
        this.f62577j.m77215g0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m59977g() && isEnabled()) {
            this.f62579l = !this.f62579l;
            refreshDrawableState();
            m59976f();
            this.f62577j.m77192P(this.f62579l, true);
        }
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f62577j.m77188L(colorStateList);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }
}
