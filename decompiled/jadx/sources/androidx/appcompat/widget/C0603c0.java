package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: renamed from: androidx.appcompat.widget.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C0603c0 extends ToggleButton {

    /* JADX INFO: renamed from: a */
    public final C0605d f2517a;

    /* JADX INFO: renamed from: b */
    public final C0649y f2518b;

    /* JADX INFO: renamed from: c */
    public C0623l f2519c;

    public C0603c0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0605d c0605d = new C0605d(this);
        this.f2517a = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0649y c0649y = new C0649y(this);
        this.f2518b = c0649y;
        c0649y.m2815m(attributeSet, i10);
        getEmojiTextViewHelper().m2656c(attributeSet, i10);
    }

    private C0623l getEmojiTextViewHelper() {
        if (this.f2519c == null) {
            this.f2519c = new C0623l(this);
        }
        return this.f2519c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0605d c0605d = this.f2517a;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0649y c0649y = this.f2518b;
        if (c0649y != null) {
            c0649y.m2805b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2517a;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2517a;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2518b.m2812j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2518b.m2813k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m2657d(z10);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2517a;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2517a;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2518b;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2518b;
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
        C0605d c0605d = this.f2517a;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2517a;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2518b.m2825w(colorStateList);
        this.f2518b.m2805b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2518b.m2826x(mode);
        this.f2518b.m2805b();
    }

    public C0603c0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }
}
