package p477m8;

import java.security.MessageDigest;
import p365h9.C14196k;

/* JADX INFO: renamed from: m8.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C15926h<T> {

    /* JADX INFO: renamed from: e */
    public static final b<Object> f84422e = new a();

    /* JADX INFO: renamed from: a */
    public final T f84423a;

    /* JADX INFO: renamed from: b */
    public final b<T> f84424b;

    /* JADX INFO: renamed from: c */
    public final String f84425c;

    /* JADX INFO: renamed from: d */
    public volatile byte[] f84426d;

    /* JADX INFO: renamed from: m8.h$a */
    public class a implements b<Object> {
        @Override // p477m8.C15926h.b
        /* JADX INFO: renamed from: a */
        public void mo81372a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* JADX INFO: renamed from: m8.h$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo81372a(byte[] bArr, T t10, MessageDigest messageDigest);
    }

    public C15926h(String str, T t10, b<T> bVar) {
        this.f84425c = C14196k.m74654b(str);
        this.f84423a = t10;
        this.f84424b = (b) C14196k.m74656d(bVar);
    }

    /* JADX INFO: renamed from: a */
    public static <T> C15926h<T> m81365a(String str, T t10, b<T> bVar) {
        return new C15926h<>(str, t10, bVar);
    }

    /* JADX INFO: renamed from: b */
    public static <T> b<T> m81366b() {
        return (b<T>) f84422e;
    }

    /* JADX INFO: renamed from: e */
    public static <T> C15926h<T> m81367e(String str) {
        return new C15926h<>(str, null, m81366b());
    }

    /* JADX INFO: renamed from: f */
    public static <T> C15926h<T> m81368f(String str, T t10) {
        return new C15926h<>(str, t10, m81366b());
    }

    /* JADX INFO: renamed from: c */
    public T m81369c() {
        return this.f84423a;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m81370d() {
        if (this.f84426d == null) {
            this.f84426d = this.f84425c.getBytes(InterfaceC15924f.f84420a);
        }
        return this.f84426d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C15926h) {
            return this.f84425c.equals(((C15926h) obj).f84425c);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m81371g(T t10, MessageDigest messageDigest) {
        this.f84424b.mo81372a(m81370d(), t10, messageDigest);
    }

    public int hashCode() {
        return this.f84425c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f84425c + "'}";
    }
}
