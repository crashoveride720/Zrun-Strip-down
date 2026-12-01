package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.appcompat.R$attr;
import androidx.core.widget.InterfaceC0874k;
import p355h.C14083a;

/* JADX INFO: renamed from: androidx.appcompat.widget.s */
/* JADX INFO: loaded from: classes.dex */
public class C0637s extends RadioButton implements InterfaceC0874k {

    /* JADX INFO: renamed from: a */
    public final C0615h f2737a;

    /* JADX INFO: renamed from: b */
    public final C0605d f2738b;

    /* JADX INFO: renamed from: c */
    public final C0649y f2739c;

    /* JADX INFO: renamed from: d */
    public C0623l f2740d;

    public C0637s(Context context, AttributeSet attributeSet, int i10) {
        super(C0640t0.m2761b(context), attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0615h c0615h = new C0615h(this);
        this.f2737a = c0615h;
        c0615h.m2573d(attributeSet, i10);
        C0605d c0605d = new C0605d(this);
        this.f2738b = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0649y c0649y = new C0649y(this);
        this.f2739c = c0649y;
        c0649y.m2815m(attributeSet, i10);
        getEmojiTextViewHelper().m2656c(attributeSet, i10);
    }

    private C0623l getEmojiTextViewHelper() {
        if (this.f2740d == null) {
            this.f2740d = new C0623l(this);
        }
        return this.f2740d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0605d c0605d = this.f2738b;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0649y c0649y = this.f2739c;
        if (c0649y != null) {
            c0649y.m2805b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2738b;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2738b;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    @Override // androidx.core.widget.InterfaceC0874k
    public ColorStateList getSupportButtonTintList() {
        C0615h c0615h = this.f2737a;
        if (c0615h != null) {
            return c0615h.m2571b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0615h c0615h = this.f2737a;
        if (c0615h != null) {
            return c0615h.m2572c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2739c.m2812j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2739c.m2813k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m2657d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2738b;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2738b;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(C14083a.m74069b(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2739c;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2739c;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m2658e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m2654a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.f2738b;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2738b;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0874k
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0615h c0615h = this.f2737a;
        if (c0615h != null) {
            c0615h.m2575f(colorStateList);
        }
    }

    @Override // androidx.core.widget.InterfaceC0874k
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0615h c0615h = this.f2737a;
        if (c0615h != null) {
            c0615h.m2576g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2739c.m2825w(colorStateList);
        this.f2739c.m2805b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2739c.m2826x(mode);
        this.f2739c.m2805b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0615h c0615h = this.f2737a;
        if (c0615h != null) {
            c0615h.m2574e();
        }
    }

    public C0637s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }
}
