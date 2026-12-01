package p580qg;

import p490n6.C16412h0;

/* JADX INFO: renamed from: qg.o */
/* JADX INFO: loaded from: classes4.dex */
public final class C17680o extends AbstractC17675j {

    /* JADX INFO: renamed from: c */
    public final byte[] f90331c;

    /* JADX INFO: renamed from: d */
    public final int f90332d;

    /* JADX INFO: renamed from: e */
    public final int f90333e;

    /* JADX INFO: renamed from: f */
    public final int f90334f;

    /* JADX INFO: renamed from: g */
    public final int f90335g;

    public C17680o(int i10, int i11, int[] iArr) {
        super(i10, i11);
        this.f90332d = i10;
        this.f90333e = i11;
        this.f90334f = 0;
        this.f90335g = 0;
        int i12 = i10 * i11;
        this.f90331c = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = iArr[i13];
            this.f90331c[i13] = (byte) (((((i14 >> 16) & 255) + ((i14 >> 7) & 510)) + (i14 & 255)) / 4);
        }
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: b */
    public byte[] mo86241b() {
        int iM86247d = m86247d();
        int iM86246a = m86246a();
        int i10 = this.f90332d;
        if (iM86247d == i10 && iM86246a == this.f90333e) {
            return this.f90331c;
        }
        int i11 = iM86247d * iM86246a;
        byte[] bArr = new byte[i11];
        int i12 = (this.f90335g * i10) + this.f90334f;
        if (iM86247d == i10) {
            System.arraycopy(this.f90331c, i12, bArr, 0, i11);
            return bArr;
        }
        for (int i13 = 0; i13 < iM86246a; i13++) {
            System.arraycopy(this.f90331c, i12, bArr, i13 * iM86247d, iM86247d);
            i12 += this.f90332d;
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
        System.arraycopy(this.f90331c, ((i10 + this.f90335g) * this.f90332d) + this.f90334f, bArr, 0, iM86247d);
        return bArr;
    }
}
