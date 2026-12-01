package p320f2;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p617s1.C18321b;
import p617s1.C18335p;

/* JADX INFO: renamed from: f2.l */
/* JADX INFO: loaded from: classes.dex */
public class C13497l implements Spannable {

    /* JADX INFO: renamed from: a */
    public boolean f75554a = false;

    /* JADX INFO: renamed from: b */
    public Spannable f75555b;

    /* JADX INFO: renamed from: f2.l$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static IntStream m72229a(CharSequence charSequence) {
            return charSequence.chars();
        }

        /* JADX INFO: renamed from: b */
        public static IntStream m72230b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: renamed from: f2.l$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public boolean mo72231a(CharSequence charSequence) {
            return charSequence instanceof C18335p;
        }
    }

    /* JADX INFO: renamed from: f2.l$c */
    public static class c extends b {
        @Override // p320f2.C13497l.b
        /* JADX INFO: renamed from: a */
        public boolean mo72231a(CharSequence charSequence) {
            return C18321b.m88970a(charSequence) || (charSequence instanceof C18335p);
        }
    }

    public C13497l(CharSequence charSequence) {
        this.f75555b = new SpannableString(charSequence);
    }

    /* JADX INFO: renamed from: c */
    public static b m72226c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    /* JADX INFO: renamed from: a */
    public final void m72227a() {
        Spannable spannable = this.f75555b;
        if (!this.f75554a && m72226c().mo72231a(spannable)) {
            this.f75555b = new SpannableString(spannable);
        }
        this.f75554a = true;
    }

    /* JADX INFO: renamed from: b */
    public Spannable m72228b() {
        return this.f75555b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f75555b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.m72229a(this.f75555b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.m72230b(this.f75555b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f75555b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f75555b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f75555b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f75555b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f75555b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f75555b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m72227a();
        this.f75555b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        m72227a();
        this.f75555b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f75555b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f75555b.toString();
    }

    public C13497l(Spannable spannable) {
        this.f75555b = spannable;
    }
}
