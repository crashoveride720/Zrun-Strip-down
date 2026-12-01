package p322f4;

import p472m3.C15870f0;
import p472m3.C15880k0;
import p472m3.InterfaceC15878j0;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13569h implements InterfaceC13568g {

    /* JADX INFO: renamed from: a */
    public final long[] f76024a;

    /* JADX INFO: renamed from: b */
    public final long[] f76025b;

    /* JADX INFO: renamed from: c */
    public final long f76026c;

    /* JADX INFO: renamed from: d */
    public final long f76027d;

    /* JADX INFO: renamed from: e */
    public final long f76028e;

    /* JADX INFO: renamed from: f */
    public final int f76029f;

    public C13569h(long[] jArr, long[] jArr2, long j10, long j11, long j12, int i10) {
        this.f76024a = jArr;
        this.f76025b = jArr2;
        this.f76026c = j10;
        this.f76027d = j11;
        this.f76028e = j12;
        this.f76029f = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C13569h m72653a(long j10, long j11, C15870f0.a aVar, C18615i0 c18615i0) {
        int iM90096L;
        c18615i0.m90114b0(6);
        int iM90132u = c18615i0.m90132u();
        long j12 = j11 + ((long) aVar.f84236c);
        long jMax = ((long) iM90132u) + j12;
        int iM90132u2 = c18615i0.m90132u();
        if (iM90132u2 <= 0) {
            return null;
        }
        long jM90391U0 = C18643w0.m90391U0((((long) iM90132u2) * ((long) aVar.f84240g)) - 1, aVar.f84237d);
        int iM90104T = c18615i0.m90104T();
        int iM90104T2 = c18615i0.m90104T();
        int iM90104T3 = c18615i0.m90104T();
        c18615i0.m90114b0(2);
        int i10 = iM90104T2;
        long[] jArr = new long[iM90104T];
        long[] jArr2 = new long[iM90104T];
        int i11 = 0;
        long j13 = j11 + ((long) aVar.f84236c);
        while (i11 < iM90104T) {
            long[] jArr3 = jArr2;
            long[] jArr4 = jArr;
            jArr4[i11] = (((long) i11) * jM90391U0) / ((long) iM90104T);
            jArr3[i11] = j13;
            if (iM90104T3 == 1) {
                iM90096L = c18615i0.m90096L();
            } else if (iM90104T3 == 2) {
                iM90096L = c18615i0.m90104T();
            } else if (iM90104T3 == 3) {
                iM90096L = c18615i0.m90099O();
            } else {
                if (iM90104T3 != 4) {
                    return null;
                }
                iM90096L = c18615i0.m90100P();
            }
            int i12 = i11;
            int i13 = i10;
            j13 += ((long) iM90096L) * ((long) i13);
            i10 = i13;
            i11 = i12 + 1;
            iM90104T = iM90104T;
            jArr = jArr4;
            jArr2 = jArr3;
        }
        long[] jArr5 = jArr2;
        long[] jArr6 = jArr;
        if (j10 != -1 && j10 != jMax) {
            C18642w.m90344i("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + jMax);
        }
        if (jMax != j13) {
            C18642w.m90344i("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j13 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j13);
        }
        return new C13569h(jArr6, jArr5, jM90391U0, j12, jMax, aVar.f84239f);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        int iM90420g = C18643w0.m90420g(this.f76024a, j10, true, true);
        C15880k0 c15880k0 = new C15880k0(this.f76024a[iM90420g], this.f76025b[iM90420g]);
        if (c15880k0.f84268a >= j10 || iM90420g == this.f76024a.length - 1) {
            return new InterfaceC15878j0.a(c15880k0);
        }
        int i10 = iM90420g + 1;
        return new InterfaceC15878j0.a(c15880k0, new C15880k0(this.f76024a[i10], this.f76025b[i10]));
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: c */
    public long mo72622c() {
        return this.f76028e;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return true;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: e */
    public long mo72623e(long j10) {
        return this.f76024a[C18643w0.m90420g(this.f76025b, j10, true, true)];
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f76026c;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: h */
    public long mo72624h() {
        return this.f76027d;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: m */
    public int mo72626m() {
        return this.f76029f;
    }
}
