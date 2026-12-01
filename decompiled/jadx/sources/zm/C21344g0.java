package zm;

/* JADX INFO: renamed from: zm.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21344g0 {

    /* JADX INFO: renamed from: a */
    public final int f103333a;

    /* JADX INFO: renamed from: b */
    public final int f103334b;

    public C21344g0(int i10, int i11) {
        this.f103333a = i10;
        this.f103334b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m99473a() {
        return this.f103334b;
    }

    /* JADX INFO: renamed from: b */
    public final int m99474b() {
        return this.f103333a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21344g0)) {
            return false;
        }
        C21344g0 c21344g0 = (C21344g0) obj;
        return this.f103333a == c21344g0.f103333a && this.f103334b == c21344g0.f103334b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f103333a) * 31) + Integer.hashCode(this.f103334b);
    }

    public String toString() {
        return "PeriodLabel(textRes=" + this.f103333a + ", colorRes=" + this.f103334b + ")";
    }
}
