package androidx.emoji2.text;

import android.text.TextPaint;
import p447l1.C15614i;

/* JADX INFO: renamed from: androidx.emoji2.text.b */
/* JADX INFO: loaded from: classes.dex */
public class C0917b implements C0918c.e {

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<StringBuilder> f4015b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public final TextPaint f4016a;

    public C0917b() {
        TextPaint textPaint = new TextPaint();
        this.f4016a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* JADX INFO: renamed from: b */
    public static StringBuilder m4669b() {
        ThreadLocal<StringBuilder> threadLocal = f4015b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.C0918c.e
    /* JADX INFO: renamed from: a */
    public boolean mo4670a(CharSequence charSequence, int i10, int i11, int i12) {
        StringBuilder sbM4669b = m4669b();
        sbM4669b.setLength(0);
        while (i10 < i11) {
            sbM4669b.append(charSequence.charAt(i10));
            i10++;
        }
        return C15614i.m80141a(this.f4016a, sbM4669b.toString());
    }
}
