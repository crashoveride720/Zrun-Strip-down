package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import p358h2.C14109f;

/* JADX INFO: renamed from: androidx.appcompat.widget.l */
/* JADX INFO: loaded from: classes.dex */
public class C0623l {

    /* JADX INFO: renamed from: a */
    public final TextView f2644a;

    /* JADX INFO: renamed from: b */
    public final C14109f f2645b;

    public C0623l(TextView textView) {
        this.f2644a = textView;
        this.f2645b = new C14109f(textView, false);
    }

    /* JADX INFO: renamed from: a */
    public InputFilter[] m2654a(InputFilter[] inputFilterArr) {
        return this.f2645b.m74307a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m2655b() {
        return this.f2645b.m74308b();
    }

    /* JADX INFO: renamed from: c */
    public void m2656c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f2644a.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m2658e(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m2657d(boolean z10) {
        this.f2645b.m74309c(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m2658e(boolean z10) {
        this.f2645b.m74310d(z10);
    }
}
