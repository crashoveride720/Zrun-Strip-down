package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2276m0 {

    /* JADX INFO: renamed from: a */
    public final double f10213a;

    /* JADX INFO: renamed from: b */
    public final double f10214b;

    /* JADX INFO: renamed from: c */
    public final String f10215c;

    public C2276m0(double d10, double d11, String str) {
        this.f10213a = d10;
        this.f10214b = d11;
        this.f10215c = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m9508a() {
        return this.f10215c;
    }

    /* JADX INFO: renamed from: b */
    public final double m9509b() {
        return this.f10213a;
    }

    /* JADX INFO: renamed from: c */
    public final double m9510c() {
        return this.f10214b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2276m0)) {
            return false;
        }
        C2276m0 c2276m0 = (C2276m0) obj;
        return Double.compare(this.f10213a, c2276m0.f10213a) == 0 && Double.compare(this.f10214b, c2276m0.f10214b) == 0 && C15526s.m79938b(this.f10215c, c2276m0.f10215c);
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.f10213a) * 31) + Double.hashCode(this.f10214b)) * 31;
        String str = this.f10215c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocationInfoModel(latitude=" + this.f10213a + ", longitude=" + this.f10214b + ", address=" + this.f10215c + ")";
    }
}
