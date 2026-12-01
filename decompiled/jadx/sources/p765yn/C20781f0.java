package p765yn;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: yn.f0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20781f0<T> {

    /* JADX INFO: renamed from: a */
    public final int f102003a;

    /* JADX INFO: renamed from: b */
    public final T f102004b;

    public C20781f0(int i10, T t10) {
        this.f102003a = i10;
        this.f102004b = t10;
    }

    /* JADX INFO: renamed from: a */
    public final int m97593a() {
        return this.f102003a;
    }

    /* JADX INFO: renamed from: b */
    public final T m97594b() {
        return this.f102004b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20781f0)) {
            return false;
        }
        C20781f0 c20781f0 = (C20781f0) obj;
        return this.f102003a == c20781f0.f102003a && C15526s.m79938b(this.f102004b, c20781f0.f102004b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f102003a) * 31;
        T t10 = this.f102004b;
        return iHashCode + (t10 == null ? 0 : t10.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f102003a + ", value=" + this.f102004b + ')';
    }
}
