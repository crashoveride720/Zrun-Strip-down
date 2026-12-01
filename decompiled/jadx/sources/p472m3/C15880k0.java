package p472m3;

/* JADX INFO: renamed from: m3.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15880k0 {

    /* JADX INFO: renamed from: c */
    public static final C15880k0 f84267c = new C15880k0(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f84268a;

    /* JADX INFO: renamed from: b */
    public final long f84269b;

    public C15880k0(long j10, long j11) {
        this.f84268a = j10;
        this.f84269b = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C15880k0.class == obj.getClass()) {
            C15880k0 c15880k0 = (C15880k0) obj;
            if (this.f84268a == c15880k0.f84268a && this.f84269b == c15880k0.f84269b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f84268a) * 31) + ((int) this.f84269b);
    }

    public String toString() {
        return "[timeUs=" + this.f84268a + ", position=" + this.f84269b + "]";
    }
}
