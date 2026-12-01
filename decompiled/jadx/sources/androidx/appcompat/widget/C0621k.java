package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.appcompat.R$styleable;
import p358h2.C14104a;

/* JADX INFO: renamed from: androidx.appcompat.widget.k */
/* JADX INFO: loaded from: classes.dex */
public class C0621k {

    /* JADX INFO: renamed from: a */
    public final EditText f2642a;

    /* JADX INFO: renamed from: b */
    public final C14104a f2643b;

    public C0621k(EditText editText) {
        this.f2642a = editText;
        this.f2643b = new C14104a(editText, false);
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m2649a(KeyListener keyListener) {
        return m2650b(keyListener) ? this.f2643b.m74294a(keyListener) : keyListener;
    }

    /* JADX INFO: renamed from: b */
    public boolean m2650b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* JADX INFO: renamed from: c */
    public void m2651c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f2642a.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m2653e(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public InputConnection m2652d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f2643b.m74295b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: e */
    public void m2653e(boolean z10) {
        this.f2643b.m74296c(z10);
    }
}
