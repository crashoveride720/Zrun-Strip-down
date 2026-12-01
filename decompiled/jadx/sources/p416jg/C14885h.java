package p416jg;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import p614rp.C18227h;

/* JADX INFO: renamed from: jg.h */
/* JADX INFO: loaded from: classes4.dex */
public class C14885h {

    /* JADX INFO: renamed from: a */
    public final String f81054a;

    /* JADX INFO: renamed from: jg.h$a */
    public class a extends C14885h {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f81055b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C14885h f81056c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C14885h c14885h, C14885h c14885h2, String str) {
            super(c14885h2, null);
            this.f81055b = str;
            this.f81056c = c14885h;
        }

        @Override // p416jg.C14885h
        /* JADX INFO: renamed from: h */
        public CharSequence mo77267h(Object obj) {
            return obj == null ? this.f81055b : this.f81056c.mo77267h(obj);
        }

        @Override // p416jg.C14885h
        /* JADX INFO: renamed from: i */
        public C14885h mo77268i(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    public C14885h(String str) {
        this.f81054a = (String) C14892o.m77294l(str);
    }

    /* JADX INFO: renamed from: f */
    public static C14885h m77260f(char c10) {
        return new C14885h(String.valueOf(c10));
    }

    /* JADX INFO: renamed from: g */
    public static C14885h m77261g(String str) {
        return new C14885h(str);
    }

    /* JADX INFO: renamed from: a */
    public <A extends Appendable> A m77262a(A a10, Iterator<? extends Object> it) throws IOException {
        C14892o.m77294l(a10);
        if (it.hasNext()) {
            a10.append(mo77267h(it.next()));
            while (it.hasNext()) {
                a10.append(this.f81054a);
                a10.append(mo77267h(it.next()));
            }
        }
        return a10;
    }

    /* JADX INFO: renamed from: b */
    public final StringBuilder m77263b(StringBuilder sb2, Iterable<? extends Object> iterable) {
        return m77264c(sb2, iterable.iterator());
    }

    /* JADX INFO: renamed from: c */
    public final StringBuilder m77264c(StringBuilder sb2, Iterator<? extends Object> it) {
        try {
            m77262a(sb2, it);
            return sb2;
        } catch (IOException e10) {
            C18227h.m88594a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m77265d(Iterable<? extends Object> iterable) {
        return m77266e(iterable.iterator());
    }

    /* JADX INFO: renamed from: e */
    public final String m77266e(Iterator<? extends Object> it) {
        return m77264c(new StringBuilder(), it).toString();
    }

    /* JADX INFO: renamed from: h */
    public CharSequence mo77267h(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: i */
    public C14885h mo77268i(String str) {
        C14892o.m77294l(str);
        return new a(this, this, str);
    }

    public /* synthetic */ C14885h(C14885h c14885h, a aVar) {
        this(c14885h);
    }

    public C14885h(C14885h c14885h) {
        this.f81054a = c14885h.f81054a;
    }
}
