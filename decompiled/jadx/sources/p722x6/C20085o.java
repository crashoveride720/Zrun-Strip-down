package p722x6;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: x6.o */
/* JADX INFO: loaded from: classes.dex */
public final class C20085o {

    /* JADX INFO: renamed from: a */
    public final String f99686a;

    /* JADX INFO: renamed from: b */
    public final String f99687b;

    /* JADX INFO: renamed from: c */
    public final C20084n f99688c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20086p f99689d;

    public C20085o(String str, String str2, C20084n c20084n, InterfaceC20086p interfaceC20086p) {
        this.f99686a = str;
        this.f99687b = str2;
        this.f99688c = c20084n;
        this.f99689d = interfaceC20086p;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC20086p m95232a() {
        return this.f99689d;
    }

    /* JADX INFO: renamed from: b */
    public final C20084n m95233b() {
        return this.f99688c;
    }

    /* JADX INFO: renamed from: c */
    public final String m95234c() {
        return this.f99687b;
    }

    /* JADX INFO: renamed from: d */
    public final String m95235d() {
        return this.f99686a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20085o)) {
            return false;
        }
        C20085o c20085o = (C20085o) obj;
        return C15526s.m79938b(this.f99686a, c20085o.f99686a) && C15526s.m79938b(this.f99687b, c20085o.f99687b) && C15526s.m79938b(this.f99688c, c20085o.f99688c) && C15526s.m79938b(this.f99689d, c20085o.f99689d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f99686a.hashCode() * 31) + this.f99687b.hashCode()) * 31) + this.f99688c.hashCode()) * 31;
        InterfaceC20086p interfaceC20086p = this.f99689d;
        return iHashCode + (interfaceC20086p == null ? 0 : interfaceC20086p.hashCode());
    }

    public String toString() {
        return "NetworkRequest(url=" + this.f99686a + ", method=" + this.f99687b + ", headers=" + this.f99688c + ", body=" + this.f99689d + ')';
    }
}
