package com.google.android.material.button;

import ag.C0215i;
import ag.C0218l;
import ag.InterfaceC0221o;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0872i;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p355h.C14083a;
import p470m1.C15846a;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p731xf.C20156c;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButton extends AppCompatButton implements Checkable, InterfaceC0221o {

    /* JADX INFO: renamed from: r */
    public static final int[] f62514r = {R.attr.state_checkable};

    /* JADX INFO: renamed from: s */
    public static final int[] f62515s = {R.attr.state_checked};

    /* JADX INFO: renamed from: t */
    public static final int f62516t = R$style.Widget_MaterialComponents_Button;

    /* JADX INFO: renamed from: d */
    public final C10320a f62517d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet<InterfaceC10313a> f62518e;

    /* JADX INFO: renamed from: f */
    public InterfaceC10314b f62519f;

    /* JADX INFO: renamed from: g */
    public PorterDuff.Mode f62520g;

    /* JADX INFO: renamed from: h */
    public ColorStateList f62521h;

    /* JADX INFO: renamed from: i */
    public Drawable f62522i;

    /* JADX INFO: renamed from: j */
    public String f62523j;

    /* JADX INFO: renamed from: k */
    public int f62524k;

    /* JADX INFO: renamed from: l */
    public int f62525l;

    /* JADX INFO: renamed from: m */
    public int f62526m;

    /* JADX INFO: renamed from: n */
    public int f62527n;

    /* JADX INFO: renamed from: o */
    public boolean f62528o;

    /* JADX INFO: renamed from: p */
    public boolean f62529p;

    /* JADX INFO: renamed from: q */
    public int f62530q;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$a */
    public interface InterfaceC10313a {
        /* JADX INFO: renamed from: a */
        void m59908a(MaterialButton materialButton, boolean z10);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$b */
    public interface InterfaceC10314b {
        /* JADX INFO: renamed from: a */
        void mo59909a(MaterialButton materialButton, boolean z10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f62516t;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f62518e = new LinkedHashSet<>();
        this.f62528o = false;
        this.f62529p = false;
        Context context2 = getContext();
        TypedArray typedArrayM60772i = C10409t.m60772i(context2, attributeSet, R$styleable.MaterialButton, i10, i11, new int[0]);
        this.f62527n = typedArrayM60772i.getDimensionPixelSize(R$styleable.MaterialButton_iconPadding, 0);
        this.f62520g = C10412w.m60790i(typedArrayM60772i.getInt(R$styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f62521h = C20156c.m95361a(getContext(), typedArrayM60772i, R$styleable.MaterialButton_iconTint);
        this.f62522i = C20156c.m95365e(getContext(), typedArrayM60772i, R$styleable.MaterialButton_icon);
        this.f62530q = typedArrayM60772i.getInteger(R$styleable.MaterialButton_iconGravity, 1);
        this.f62524k = typedArrayM60772i.getDimensionPixelSize(R$styleable.MaterialButton_iconSize, 0);
        C10320a c10320a = new C10320a(this, C0218l.m1013e(context2, attributeSet, i10, i11).m1053m());
        this.f62517d = c10320a;
        c10320a.m59966r(typedArrayM60772i);
        typedArrayM60772i.recycle();
        setCompoundDrawablePadding(this.f62527n);
        m59902h(this.f62522i != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = LlmConfig.TEMPERATURE_MIN;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    /* JADX INFO: renamed from: a */
    public boolean m59895a() {
        C10320a c10320a = this.f62517d;
        return c10320a != null && c10320a.m59964p();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m59896b() {
        int i10 = this.f62530q;
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m59897c() {
        int i10 = this.f62530q;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m59898d() {
        int i10 = this.f62530q;
        return i10 == 16 || i10 == 32;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m59899e() {
        return C0762c1.m3952A(this) == 1;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m59900f() {
        C10320a c10320a = this.f62517d;
        return (c10320a == null || c10320a.m59963o()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public final void m59901g() {
        if (m59897c()) {
            C0872i.m4429j(this, this.f62522i, null, null, null);
        } else if (m59896b()) {
            C0872i.m4429j(this, null, null, this.f62522i, null);
        } else if (m59898d()) {
            C0872i.m4429j(this, null, this.f62522i, null, null);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f62523j)) {
            return (m59895a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f62523j;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m59900f()) {
            return this.f62517d.m59950b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f62522i;
    }

    public int getIconGravity() {
        return this.f62530q;
    }

    public int getIconPadding() {
        return this.f62527n;
    }

    public int getIconSize() {
        return this.f62524k;
    }

    public ColorStateList getIconTint() {
        return this.f62521h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f62520g;
    }

    public int getInsetBottom() {
        return this.f62517d.m59951c();
    }

    public int getInsetTop() {
        return this.f62517d.m59952d();
    }

    public ColorStateList getRippleColor() {
        if (m59900f()) {
            return this.f62517d.m59956h();
        }
        return null;
    }

    public C0218l getShapeAppearanceModel() {
        if (m59900f()) {
            return this.f62517d.m59957i();
        }
        C18248r0.m88772a("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (m59900f()) {
            return this.f62517d.m59958j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m59900f()) {
            return this.f62517d.m59959k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return m59900f() ? this.f62517d.m59960l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m59900f() ? this.f62517d.m59961m() : super.getSupportBackgroundTintMode();
    }

    /* JADX INFO: renamed from: h */
    public final void m59902h(boolean z10) {
        Drawable drawable = this.f62522i;
        if (drawable != null) {
            Drawable drawableMutate = C15846a.m81062r(drawable).mutate();
            this.f62522i = drawableMutate;
            C15846a.m81059o(drawableMutate, this.f62521h);
            PorterDuff.Mode mode = this.f62520g;
            if (mode != null) {
                C15846a.m81060p(this.f62522i, mode);
            }
            int intrinsicWidth = this.f62524k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f62522i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f62524k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f62522i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f62522i;
            int i10 = this.f62525l;
            int i11 = this.f62526m;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f62522i.setVisible(true, z10);
        }
        if (z10) {
            m59901g();
            return;
        }
        Drawable[] drawableArrM4420a = C0872i.m4420a(this);
        Drawable drawable3 = drawableArrM4420a[0];
        Drawable drawable4 = drawableArrM4420a[1];
        Drawable drawable5 = drawableArrM4420a[2];
        if ((!m59897c() || drawable3 == this.f62522i) && ((!m59896b() || drawable5 == this.f62522i) && (!m59898d() || drawable4 == this.f62522i))) {
            return;
        }
        m59901g();
    }

    /* JADX INFO: renamed from: i */
    public final void m59903i(int i10, int i11) {
        if (this.f62522i == null || getLayout() == null) {
            return;
        }
        if (!m59897c() && !m59896b()) {
            if (m59898d()) {
                this.f62525l = 0;
                if (this.f62530q == 16) {
                    this.f62526m = 0;
                    m59902h(false);
                    return;
                }
                int intrinsicHeight = this.f62524k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f62522i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f62527n) - getPaddingBottom()) / 2);
                if (this.f62526m != iMax) {
                    this.f62526m = iMax;
                    m59902h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f62526m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f62530q;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f62525l = 0;
            m59902h(false);
            return;
        }
        int intrinsicWidth = this.f62524k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f62522i.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - C0762c1.m3960E(this)) - intrinsicWidth) - this.f62527n) - C0762c1.m3962F(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m59899e() != (this.f62530q == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f62525l != textLayoutWidth) {
            this.f62525l = textLayoutWidth;
            m59902h(false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f62528o;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m59900f()) {
            C0215i.m1007f(this, this.f62517d.m59954f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (m59895a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62514r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62515s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m59895a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m59903i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.f62531a);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f62531a = this.f62528o;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        m59903i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f62517d.m59965q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f62522i != null) {
            if (this.f62522i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f62523j = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (m59900f()) {
            this.f62517d.m59967s(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m59900f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f62517d.m59968t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (m59900f()) {
            this.f62517d.m59969u(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (m59895a() && isEnabled() && this.f62528o != z10) {
            this.f62528o = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m59923m(this, this.f62528o);
            }
            if (this.f62529p) {
                return;
            }
            this.f62529p = true;
            Iterator<InterfaceC10313a> it = this.f62518e.iterator();
            while (it.hasNext()) {
                it.next().m59908a(this, this.f62528o);
            }
            this.f62529p = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (m59900f()) {
            this.f62517d.m59970v(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (m59900f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (m59900f()) {
            this.f62517d.m59954f().m965a0(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f62522i != drawable) {
            this.f62522i = drawable;
            m59902h(true);
            m59903i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f62530q != i10) {
            this.f62530q = i10;
            m59903i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f62527n != i10) {
            this.f62527n = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("iconSize cannot be less than 0");
        } else if (this.f62524k != i10) {
            this.f62524k = i10;
            m59902h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f62521h != colorStateList) {
            this.f62521h = colorStateList;
            m59902h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f62520g != mode) {
            this.f62520g = mode;
            m59902h(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(C14083a.m74068a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f62517d.m59971w(i10);
    }

    public void setInsetTop(int i10) {
        this.f62517d.m59972x(i10);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC10314b interfaceC10314b) {
        this.f62519f = interfaceC10314b;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        InterfaceC10314b interfaceC10314b = this.f62519f;
        if (interfaceC10314b != null) {
            interfaceC10314b.mo59909a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m59900f()) {
            this.f62517d.m59973y(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (m59900f()) {
            setRippleColor(C14083a.m74068a(getContext(), i10));
        }
    }

    @Override // ag.InterfaceC0221o
    public void setShapeAppearanceModel(C0218l c0218l) {
        if (m59900f()) {
            this.f62517d.m59974z(c0218l);
        } else {
            C18248r0.m88772a("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (m59900f()) {
            this.f62517d.m59938A(z10);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m59900f()) {
            this.f62517d.m59939B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (m59900f()) {
            setStrokeColor(C14083a.m74068a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (m59900f()) {
            this.f62517d.m59940C(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (m59900f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m59900f()) {
            this.f62517d.m59941D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m59900f()) {
            this.f62517d.m59942E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        m59903i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f62517d.m59943F(z10);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f62528o);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10312a();

        /* JADX INFO: renamed from: a */
        public boolean f62531a;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$SavedState$a */
        public class C10312a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m59904a(parcel);
        }

        /* JADX INFO: renamed from: a */
        public final void m59904a(Parcel parcel) {
            this.f62531a = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f62531a ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonStyle);
    }
}
