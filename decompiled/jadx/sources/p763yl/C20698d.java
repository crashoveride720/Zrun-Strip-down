package p763yl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: yl.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C20698d {

    /* JADX INFO: renamed from: a */
    public final double f101611a;

    /* JADX INFO: renamed from: b */
    public final double f101612b;

    /* JADX INFO: renamed from: c */
    public final Double f101613c;

    public /* synthetic */ C20698d(double d10, double d11, Double d12, int i10, C15509j c15509j) {
        this(d10, d11, (i10 & 4) != 0 ? null : d12);
    }

    /* JADX INFO: renamed from: a */
    public final double m97313a() {
        return this.f101611a;
    }

    /* JADX INFO: renamed from: b */
    public final double m97314b() {
        return this.f101612b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20698d)) {
            return false;
        }
        C20698d c20698d = (C20698d) obj;
        return Double.compare(this.f101611a, c20698d.f101611a) == 0 && Double.compare(this.f101612b, c20698d.f101612b) == 0 && C15526s.m79938b(this.f101613c, c20698d.f101613c);
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.f101611a) * 31) + Double.hashCode(this.f101612b)) * 31;
        Double d10 = this.f101613c;
        return iHashCode + (d10 == null ? 0 : d10.hashCode());
    }

    public String toString() {
        return "TrackPoint(latitude=" + this.f101611a + ", longitude=" + this.f101612b + ", elevation=" + this.f101613c + ")";
    }

    public C20698d(double d10, double d11, Double d12) {
        this.f101611a = d10;
        this.f101612b = d11;
        this.f101613c = d12;
    }
}
