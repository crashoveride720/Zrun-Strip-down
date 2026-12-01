package p320f2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p630t1.C18595i;

/* JADX INFO: renamed from: f2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C13494i extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a */
    public final Class<?> f75544a;

    /* JADX INFO: renamed from: b */
    public final List<a> f75545b;

    /* JADX INFO: renamed from: f2.i$a */
    public static class a implements TextWatcher, SpanWatcher {

        /* JADX INFO: renamed from: a */
        public final Object f75546a;

        /* JADX INFO: renamed from: b */
        public final AtomicInteger f75547b = new AtomicInteger(0);

        public a(Object obj) {
            this.f75546a = obj;
        }

        /* JADX INFO: renamed from: a */
        public final void m72207a() {
            this.f75547b.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f75546a).afterTextChanged(editable);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m72208b(Object obj) {
            return obj instanceof AbstractC13491f;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ((TextWatcher) this.f75546a).beforeTextChanged(charSequence, i10, i11, i12);
        }

        /* JADX INFO: renamed from: c */
        public final void m72209c() {
            this.f75547b.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i10, int i11) {
            if (this.f75547b.get() <= 0 || !m72208b(obj)) {
                ((SpanWatcher) this.f75546a).onSpanAdded(spannable, obj, i10, i11);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001e A[PHI: r11
          0x001e: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0013, B:12:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i10, int i11, int i12, int i13) {
            int i14;
            int i15;
            if (this.f75547b.get() <= 0 || !m72208b(obj)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    i14 = i10;
                    i15 = i12;
                } else {
                    if (i10 > i11) {
                        i10 = 0;
                    }
                    if (i12 > i13) {
                        i14 = i10;
                        i15 = 0;
                    } else {
                        i14 = i10;
                        i15 = i12;
                    }
                }
                ((SpanWatcher) this.f75546a).onSpanChanged(spannable, obj, i14, i11, i15, i13);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i10, int i11) {
            if (this.f75547b.get() <= 0 || !m72208b(obj)) {
                ((SpanWatcher) this.f75546a).onSpanRemoved(spannable, obj, i10, i11);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ((TextWatcher) this.f75546a).onTextChanged(charSequence, i10, i11, i12);
        }
    }

    public C13494i(Class<?> cls, CharSequence charSequence) {
        super(charSequence);
        this.f75545b = new ArrayList();
        C18595i.m90008h(cls, "watcherClass cannot be null");
        this.f75544a = cls;
    }

    /* JADX INFO: renamed from: c */
    public static C13494i m72198c(Class<?> cls, CharSequence charSequence) {
        return new C13494i(cls, charSequence);
    }

    /* JADX INFO: renamed from: a */
    public void m72199a() {
        m72200b();
    }

    /* JADX INFO: renamed from: b */
    public final void m72200b() {
        for (int i10 = 0; i10 < this.f75545b.size(); i10++) {
            this.f75545b.get(i10).m72207a();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m72201d() {
        m72206i();
        m72202e();
    }

    /* JADX INFO: renamed from: e */
    public final void m72202e() {
        for (int i10 = 0; i10 < this.f75545b.size(); i10++) {
            this.f75545b.get(i10).onTextChanged(this, 0, length(), length());
        }
    }

    /* JADX INFO: renamed from: f */
    public final a m72203f(Object obj) {
        for (int i10 = 0; i10 < this.f75545b.size(); i10++) {
            a aVar = this.f75545b.get(i10);
            if (aVar.f75546a == obj) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m72204g(Class<?> cls) {
        return this.f75544a == cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        a aVarM72203f;
        if (m72205h(obj) && (aVarM72203f = m72203f(obj)) != null) {
            obj = aVarM72203f;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        a aVarM72203f;
        if (m72205h(obj) && (aVarM72203f = m72203f(obj)) != null) {
            obj = aVarM72203f;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        a aVarM72203f;
        if (m72205h(obj) && (aVarM72203f = m72203f(obj)) != null) {
            obj = aVarM72203f;
        }
        return super.getSpanStart(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    @SuppressLint({"UnknownNullness"})
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        if (!m72204g(cls)) {
            return (T[]) super.getSpans(i10, i11, cls);
        }
        a[] aVarArr = (a[]) super.getSpans(i10, i11, a.class);
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, aVarArr.length));
        for (int i12 = 0; i12 < aVarArr.length; i12++) {
            tArr[i12] = aVarArr[i12].f75546a;
        }
        return tArr;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m72205h(Object obj) {
        return obj != null && m72204g(obj.getClass());
    }

    /* JADX INFO: renamed from: i */
    public final void m72206i() {
        for (int i10 = 0; i10 < this.f75545b.size(); i10++) {
            this.f75545b.get(i10).m72209c();
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        if (cls == null || m72204g(cls)) {
            cls = a.class;
        }
        return super.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        a aVarM72203f;
        if (m72205h(obj)) {
            aVarM72203f = m72203f(obj);
            if (aVarM72203f != null) {
                obj = aVarM72203f;
            }
        } else {
            aVarM72203f = null;
        }
        super.removeSpan(obj);
        if (aVarM72203f != null) {
            this.f75545b.remove(aVarM72203f);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i10, int i11, CharSequence charSequence, int i12, int i13) {
        m72200b();
        super.replace(i10, i11, charSequence, i12, i13);
        m72206i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (m72205h(obj)) {
            a aVar = new a(obj);
            this.f75545b.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i10, i11, i12);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    @SuppressLint({"UnknownNullness"})
    public CharSequence subSequence(int i10, int i11) {
        return new C13494i(this.f75544a, this, i10, i11);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder delete(int i10, int i11) {
        super.delete(i10, i11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i10, CharSequence charSequence) {
        super.insert(i10, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i10, CharSequence charSequence, int i11, int i12) {
        super.insert(i10, charSequence, i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c10) {
        super.append(c10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11) {
        super.append(charSequence, i10, i11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i10, int i11, CharSequence charSequence) {
        m72200b();
        super.replace(i10, i11, charSequence);
        m72206i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i10) {
        super.append(charSequence, obj, i10);
        return this;
    }

    public C13494i(Class<?> cls, CharSequence charSequence, int i10, int i11) {
        super(charSequence, i10, i11);
        this.f75545b = new ArrayList();
        C18595i.m90008h(cls, "watcherClass cannot be null");
        this.f75544a = cls;
    }
}
