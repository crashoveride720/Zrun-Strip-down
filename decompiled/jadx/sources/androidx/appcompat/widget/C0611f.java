package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.appcompat.R$attr;
import androidx.core.widget.C0872i;
import p355h.C14083a;

/* JADX INFO: renamed from: androidx.appcompat.widget.f */
/* JADX INFO: loaded from: classes.dex */
public class C0611f extends CheckedTextView {

    /* JADX INFO: renamed from: a */
    public final C0613g f2535a;

    /* JADX INFO: renamed from: b */
    public final C0605d f2536b;

    /* JADX INFO: renamed from: c */
    public final C0649y f2537c;

    /* JADX INFO: renamed from: d */
    public C0623l f2538d;

    public C0611f(Context context, AttributeSet attributeSet, int i10) {
        super(C0640t0.m2761b(context), attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0649y c0649y = new C0649y(this);
        this.f2537c = c0649y;
        c0649y.m2815m(attributeSet, i10);
        c0649y.m2805b();
        C0605d c0605d = new C0605d(this);
        this.f2536b = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0613g c0613g = new C0613g(this);
        this.f2535a = c0613g;
        c0613g.m2544d(attributeSet, i10);
        getEmojiTextViewHelper().m2656c(attributeSet, i10);
    }

    private C0623l getEmojiTextViewHelper() {
        if (this.f2538d == null) {
            this.f2538d = new C0623l(this);
        }
        return this.f2538d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0649y c0649y = this.f2537c;
        if (c0649y != null) {
            c0649y.m2805b();
        }
        C0605d c0605d = this.f2536b;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0613g c0613g = this.f2535a;
        if (c0613g != null) {
            c0613g.m2541a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0872i.m4437r(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2536b;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2536b;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0613g c0613g = this.f2535a;
        if (c0613g != null) {
            return c0613g.m2542b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0613g c0613g = this.f2535a;
        if (c0613g != null) {
            return c0613g.m2543c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2537c.m2812j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2537c.m2813k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0625m.m2666a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m2657d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2536b;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2536b;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(C14083a.m74069b(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2537c;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2537c;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0872i.m4438s(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m2658e(z10);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.f2536b;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2536b;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0613g c0613g = this.f2535a;
        if (c0613g != null) {
            c0613g.m2546f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0613g c0613g = this.f2535a;
        if (c0613g != null) {
            c0613g.m2547g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2537c.m2825w(colorStateList);
        this.f2537c.m2805b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2537c.m2826x(mode);
        this.f2537c.m2805b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C0649y c0649y = this.f2537c;
        if (c0649y != null) {
            c0649y.m2819q(context, i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0613g c0613g = this.f2535a;
        if (c0613g != null) {
            c0613g.m2545e();
        }
    }

    public C0611f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkedTextViewStyle);
    }
}
