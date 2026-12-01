package p754yb;

/* JADX INFO: renamed from: yb.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C20605x {

    /* JADX INFO: renamed from: c */
    public static final C20605x f101374c = new C20605x(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f101375a;

    /* JADX INFO: renamed from: b */
    public final long f101376b;

    public C20605x(long j10, long j11) {
        this.f101375a = j10;
        this.f101376b = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20605x.class == obj.getClass()) {
            C20605x c20605x = (C20605x) obj;
            if (this.f101375a == c20605x.f101375a && this.f101376b == c20605x.f101376b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f101375a) * 31) + ((int) this.f101376b);
    }

    public String toString() {
        long j10 = this.f101375a;
        long j11 = this.f101376b;
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("[timeUs=");
        sb2.append(j10);
        sb2.append(", position=");
        sb2.append(j11);
        sb2.append("]");
        return sb2.toString();
    }
}
