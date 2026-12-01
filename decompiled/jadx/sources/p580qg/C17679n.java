package p580qg;

import p490n6.C16412h0;

/* JADX INFO: renamed from: qg.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C17679n extends AbstractC17675j {

    /* JADX INFO: renamed from: c */
    public final byte[] f90326c;

    /* JADX INFO: renamed from: d */
    public final int f90327d;

    /* JADX INFO: renamed from: e */
    public final int f90328e;

    /* JADX INFO: renamed from: f */
    public final int f90329f;

    /* JADX INFO: renamed from: g */
    public final int f90330g;

    public C17679n(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10) {
        super(i14, i15);
        if (i12 + i14 > i10 || i13 + i15 > i11) {
            C16412h0.m82600a("Crop rectangle does not fit within image data.");
            throw null;
        }
        this.f90326c = bArr;
        this.f90327d = i10;
        this.f90328e = i11;
        this.f90329f = i12;
        this.f90330g = i13;
        if (z10) {
            m86253h(i14, i15);
        }
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: b */
    public byte[] mo86241b() {
        int iM86247d = m86247d();
        int iM86246a = m86246a();
        int i10 = this.f90327d;
        if (iM86247d == i10 && iM86246a == this.f90328e) {
            return this.f90326c;
        }
        int i11 = iM86247d * iM86246a;
        byte[] bArr = new byte[i11];
        int i12 = (this.f90330g * i10) + this.f90329f;
        if (iM86247d == i10) {
            System.arraycopy(this.f90326c, i12, bArr, 0, i11);
            return bArr;
        }
        for (int i13 = 0; i13 < iM86246a; i13++) {
            System.arraycopy(this.f90326c, i12, bArr, i13 * iM86247d, iM86247d);
            i12 += this.f90327d;
        }
        return bArr;
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: c */
    public byte[] mo86242c(int i10, byte[] bArr) {
        if (i10 < 0 || i10 >= m86246a()) {
            C16412h0.m82600a("Requested row is outside the image: ".concat(String.valueOf(i10)));
            return null;
        }
        int iM86247d = m86247d();
        if (bArr == null || bArr.length < iM86247d) {
            bArr = new byte[iM86247d];
        }
        System.arraycopy(this.f90326c, ((i10 + this.f90330g) * this.f90327d) + this.f90329f, bArr, 0, iM86247d);
        return bArr;
    }

    /* JADX INFO: renamed from: h */
    public final void m86253h(int i10, int i11) {
        byte[] bArr = this.f90326c;
        int i12 = (this.f90330g * this.f90327d) + this.f90329f;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = (i10 / 2) + i12;
            int i15 = (i12 + i10) - 1;
            int i16 = i12;
            while (i16 < i14) {
                byte b10 = bArr[i16];
                bArr[i16] = bArr[i15];
                bArr[i15] = b10;
                i16++;
                i15--;
            }
            i13++;
            i12 += this.f90327d;
        }
    }
}
