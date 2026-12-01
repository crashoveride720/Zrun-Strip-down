package p477m8;

import java.security.MessageDigest;
import p365h9.C14187b;
import p743y0.C20363a;

/* JADX INFO: renamed from: m8.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C15927i implements InterfaceC15924f {

    /* JADX INFO: renamed from: b */
    public final C20363a<C15926h<?>, Object> f84427b = new C14187b();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static <T> void m81373e(C15926h<T> c15926h, Object obj, MessageDigest messageDigest) {
        c15926h.m81371g(obj, messageDigest);
    }

    /* JADX INFO: renamed from: a */
    public <T> T m81374a(C15926h<T> c15926h) {
        return this.f84427b.containsKey(c15926h) ? (T) this.f84427b.get(c15926h) : c15926h.m81369c();
    }

    /* JADX INFO: renamed from: b */
    public void m81375b(C15927i c15927i) {
        this.f84427b.mo74627i(c15927i.f84427b);
    }

    /* JADX INFO: renamed from: c */
    public C15927i m81376c(C15926h<?> c15926h) {
        this.f84427b.remove(c15926h);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public <T> C15927i m81377d(C15926h<T> c15926h, T t10) {
        this.f84427b.put(c15926h, t10);
        return this;
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C15927i) {
            return this.f84427b.equals(((C15927i) obj).f84427b);
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return this.f84427b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f84427b + '}';
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f84427b.size(); i10++) {
            m81373e(this.f84427b.m96046f(i10), this.f84427b.m96047l(i10), messageDigest);
        }
    }
}
