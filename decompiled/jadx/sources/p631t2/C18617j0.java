package p631t2;

/* JADX INFO: renamed from: t2.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18617j0 {

    /* JADX INFO: renamed from: c */
    public static final C18617j0 f94461c = new C18617j0(-1, -1);

    /* JADX INFO: renamed from: d */
    public static final C18617j0 f94462d = new C18617j0(0, 0);

    /* JADX INFO: renamed from: a */
    public final int f94463a;

    /* JADX INFO: renamed from: b */
    public final int f94464b;

    public C18617j0(int i10, int i11) {
        C18598a.m90012a((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f94463a = i10;
        this.f94464b = i11;
    }

    /* JADX INFO: renamed from: a */
    public int m90171a() {
        return this.f94464b;
    }

    /* JADX INFO: renamed from: b */
    public int m90172b() {
        return this.f94463a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18617j0) {
            C18617j0 c18617j0 = (C18617j0) obj;
            if (this.f94463a == c18617j0.f94463a && this.f94464b == c18617j0.f94464b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f94464b;
        int i11 = this.f94463a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public String toString() {
        return this.f94463a + "x" + this.f94464b;
    }
}
