package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.appcompat.R$attr;
import androidx.core.widget.C0872i;
import p355h.C14083a;

/* JADX INFO: renamed from: androidx.appcompat.widget.c */
/* JADX INFO: loaded from: classes.dex */
public class C0602c extends AutoCompleteTextView {

    /* JADX INFO: renamed from: d */
    public static final int[] f2513d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a */
    public final C0605d f2514a;

    /* JADX INFO: renamed from: b */
    public final C0649y f2515b;

    /* JADX INFO: renamed from: c */
    public final C0621k f2516c;

    public C0602c(Context context, AttributeSet attributeSet, int i10) {
        super(C0640t0.m2761b(context), attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0646w0 c0646w0M2775v = C0646w0.m2775v(getContext(), attributeSet, f2513d, i10, 0);
        if (c0646w0M2775v.m2794s(0)) {
            setDropDownBackgroundDrawable(c0646w0M2775v.m2782g(0));
        }
        c0646w0M2775v.m2796x();
        C0605d c0605d = new C0605d(this);
        this.f2514a = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0649y c0649y = new C0649y(this);
        this.f2515b = c0649y;
        c0649y.m2815m(attributeSet, i10);
        c0649y.m2805b();
        C0621k c0621k = new C0621k(this);
        this.f2516c = c0621k;
        c0621k.m2651c(attributeSet, i10);
        m2517a(c0621k);
    }

    /* JADX INFO: renamed from: a */
    public void m2517a(C0621k c0621k) {
        KeyListener keyListener = getKeyListener();
        if (c0621k.m2650b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM2649a = c0621k.m2649a(keyListener);
            if (keyListenerM2649a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM2649a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0605d c0605d = this.f2514a;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0649y c0649y = this.f2515b;
        if (c0649y != null) {
            c0649y.m2805b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0872i.m4437r(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2514a;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2514a;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2515b.m2812j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2515b.m2813k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f2516c.m2652d(C0625m.m2666a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2514a;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2514a;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2515b;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2515b;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0872i.m4438s(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(C14083a.m74069b(getContext(), i10));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f2516c.m2653e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f2516c.m2649a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.f2514a;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2514a;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2515b.m2825w(colorStateList);
        this.f2515b.m2805b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2515b.m2826x(mode);
        this.f2515b.m2805b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C0649y c0649y = this.f2515b;
        if (c0649y != null) {
            c0649y.m2819q(context, i10);
        }
    }

    public C0602c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
    }
}
