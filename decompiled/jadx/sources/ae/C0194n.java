package ae;

/* JADX INFO: renamed from: ae.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C0194n extends AbstractC0204x {

    /* JADX INFO: renamed from: a */
    public final int f787a;

    /* JADX INFO: renamed from: b */
    public final int f788b;

    /* JADX INFO: renamed from: c */
    public final double f789c;

    /* JADX INFO: renamed from: d */
    public final boolean f790d;

    public C0194n(int i10, int i11, double d10, boolean z10) {
        this.f787a = i10;
        this.f788b = i11;
        this.f789c = d10;
        this.f790d = z10;
    }

    @Override // ae.AbstractC0204x
    /* JADX INFO: renamed from: a */
    public final int mo898a() {
        return this.f787a;
    }

    @Override // ae.AbstractC0204x
    /* JADX INFO: renamed from: b */
    public final int mo899b() {
        return this.f788b;
    }

    @Override // ae.AbstractC0204x
    /* JADX INFO: renamed from: c */
    public final double mo900c() {
        return this.f789c;
    }

    @Override // ae.AbstractC0204x
    /* JADX INFO: renamed from: d */
    public final boolean mo901d() {
        return this.f790d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0204x) {
            AbstractC0204x abstractC0204x = (AbstractC0204x) obj;
            if (this.f787a == abstractC0204x.mo898a() && this.f788b == abstractC0204x.mo899b() && Double.doubleToLongBits(this.f789c) == Double.doubleToLongBits(abstractC0204x.mo900c()) && this.f790d == abstractC0204x.mo901d()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        double d10 = this.f789c;
        return ((((int) (Double.doubleToLongBits(d10) ^ (Double.doubleToLongBits(d10) >>> 32))) ^ ((((this.f787a ^ 1000003) * 1000003) ^ this.f788b) * 1000003)) * 1000003) ^ (true != this.f790d ? 1237 : 1231);
    }

    public final String toString() {
        int i10 = this.f787a;
        int length = String.valueOf(i10).length();
        int i11 = this.f788b;
        int length2 = String.valueOf(i11).length();
        double d10 = this.f789c;
        int length3 = String.valueOf(d10).length();
        boolean z10 = this.f790d;
        StringBuilder sb2 = new StringBuilder(length + 44 + length2 + 20 + length3 + 25 + String.valueOf(z10).length() + 1);
        sb2.append("PingStrategy{maxAttempts=");
        sb2.append(i10);
        sb2.append(", initialBackoffMs=");
        sb2.append(i11);
        sb2.append(", backoffMultiplier=");
        sb2.append(d10);
        sb2.append(", bufferAfterMaxAttempts=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }
}
