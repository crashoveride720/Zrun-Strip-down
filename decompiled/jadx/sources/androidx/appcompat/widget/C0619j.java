package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.appcompat.R$attr;
import androidx.core.view.C0762c1;
import androidx.core.view.C0765d;
import androidx.core.view.InterfaceC0803m0;
import androidx.core.widget.C0872i;
import androidx.core.widget.C0873j;
import p691w1.C19643a;
import p691w1.C19645c;

/* JADX INFO: renamed from: androidx.appcompat.widget.j */
/* JADX INFO: loaded from: classes.dex */
public class C0619j extends EditText implements InterfaceC0803m0 {

    /* JADX INFO: renamed from: a */
    public final C0605d f2594a;

    /* JADX INFO: renamed from: b */
    public final C0649y f2595b;

    /* JADX INFO: renamed from: c */
    public final C0647x f2596c;

    /* JADX INFO: renamed from: d */
    public final C0873j f2597d;

    /* JADX INFO: renamed from: e */
    public final C0621k f2598e;

    /* JADX INFO: renamed from: f */
    public a f2599f;

    /* JADX INFO: renamed from: androidx.appcompat.widget.j$a */
    public class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public TextClassifier m2610a() {
            return C0619j.super.getTextClassifier();
        }

        /* JADX INFO: renamed from: b */
        public void m2611b(TextClassifier textClassifier) {
            C0619j.super.setTextClassifier(textClassifier);
        }
    }

    public C0619j(Context context, AttributeSet attributeSet, int i10) {
        super(C0640t0.m2761b(context), attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0605d c0605d = new C0605d(this);
        this.f2594a = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0649y c0649y = new C0649y(this);
        this.f2595b = c0649y;
        c0649y.m2815m(attributeSet, i10);
        c0649y.m2805b();
        this.f2596c = new C0647x(this);
        this.f2597d = new C0873j();
        C0621k c0621k = new C0621k(this);
        this.f2598e = c0621k;
        c0621k.m2651c(attributeSet, i10);
        m2609d(c0621k);
    }

    private a getSuperCaller() {
        if (this.f2599f == null) {
            this.f2599f = new a();
        }
        return this.f2599f;
    }

    @Override // androidx.core.view.InterfaceC0803m0
    /* JADX INFO: renamed from: a */
    public C0765d mo2608a(C0765d c0765d) {
        return this.f2597d.mo4215a(this, c0765d);
    }

    /* JADX INFO: renamed from: d */
    public void m2609d(C0621k c0621k) {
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
        C0605d c0605d = this.f2594a;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0649y c0649y = this.f2595b;
        if (c0649y != null) {
            c0649y.m2805b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0872i.m4437r(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2594a;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2594a;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2595b.m2812j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2595b.m2813k();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0647x c0647x;
        return (Build.VERSION.SDK_INT >= 28 || (c0647x = this.f2596c) == null) ? getSuperCaller().m2610a() : c0647x.m2797a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrM3958D;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f2595b.m2820r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM2666a = C0625m.m2666a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionM2666a != null && Build.VERSION.SDK_INT <= 30 && (strArrM3958D = C0762c1.m3958D(this)) != null) {
            C19643a.m94020c(editorInfo, strArrM3958D);
            inputConnectionM2666a = C19645c.m94029c(this, inputConnectionM2666a, editorInfo);
        }
        return this.f2598e.m2652d(inputConnectionM2666a, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C0641u.m2762a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (C0641u.m2763b(this, i10)) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2594a;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2594a;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2595b;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.f2595b;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0872i.m4438s(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f2598e.m2653e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f2598e.m2649a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.f2594a;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2594a;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2595b.m2825w(colorStateList);
        this.f2595b.m2805b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2595b.m2826x(mode);
        this.f2595b.m2805b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C0649y c0649y = this.f2595b;
        if (c0649y != null) {
            c0649y.m2819q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0647x c0647x;
        if (Build.VERSION.SDK_INT >= 28 || (c0647x = this.f2596c) == null) {
            getSuperCaller().m2611b(textClassifier);
        } else {
            c0647x.m2798b(textClassifier);
        }
    }

    public C0619j(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.editTextStyle);
    }
}
