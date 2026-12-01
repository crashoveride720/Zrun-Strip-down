package p571q6;

import kotlin.jvm.internal.C15526s;
import p490n6.InterfaceC16420n;
import p508o6.EnumC16662f;

/* JADX INFO: renamed from: q6.n */
/* JADX INFO: loaded from: classes.dex */
public final class C17612n implements InterfaceC17609k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16420n f90010a;

    /* JADX INFO: renamed from: b */
    public final boolean f90011b;

    /* JADX INFO: renamed from: c */
    public final EnumC16662f f90012c;

    public C17612n(InterfaceC16420n interfaceC16420n, boolean z10, EnumC16662f enumC16662f) {
        this.f90010a = interfaceC16420n;
        this.f90011b = z10;
        this.f90012c = enumC16662f;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC16662f m86015a() {
        return this.f90012c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC16420n m86016b() {
        return this.f90010a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m86017c() {
        return this.f90011b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17612n)) {
            return false;
        }
        C17612n c17612n = (C17612n) obj;
        return C15526s.m79938b(this.f90010a, c17612n.f90010a) && this.f90011b == c17612n.f90011b && this.f90012c == c17612n.f90012c;
    }

    public int hashCode() {
        return (((this.f90010a.hashCode() * 31) + Boolean.hashCode(this.f90011b)) * 31) + this.f90012c.hashCode();
    }

    public String toString() {
        return "ImageFetchResult(image=" + this.f90010a + ", isSampled=" + this.f90011b + ", dataSource=" + this.f90012c + ')';
    }
}
