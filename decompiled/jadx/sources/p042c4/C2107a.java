package p042c4;

import p631t2.C18615i0;

/* JADX INFO: renamed from: c4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2107a extends AbstractC2108b {

    /* JADX INFO: renamed from: a */
    public final long f9717a;

    /* JADX INFO: renamed from: b */
    public final long f9718b;

    /* JADX INFO: renamed from: c */
    public final byte[] f9719c;

    public C2107a(long j10, byte[] bArr, long j11) {
        this.f9717a = j11;
        this.f9718b = j10;
        this.f9719c = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static C2107a m9071b(C18615i0 c18615i0, int i10, long j10) {
        long jM90098N = c18615i0.m90098N();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        c18615i0.m90128q(bArr, 0, i11);
        return new C2107a(jM90098N, bArr, j10);
    }

    @Override // p042c4.AbstractC2108b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f9717a + ", identifier= " + this.f9718b + " }";
    }
}
