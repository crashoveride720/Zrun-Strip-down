package p322f4;

import p472m3.C15870f0;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C13570i {

    /* JADX INFO: renamed from: a */
    public final C15870f0.a f76030a;

    /* JADX INFO: renamed from: b */
    public final long f76031b;

    /* JADX INFO: renamed from: c */
    public final long f76032c;

    /* JADX INFO: renamed from: d */
    public final int f76033d;

    /* JADX INFO: renamed from: e */
    public final int f76034e;

    /* JADX INFO: renamed from: f */
    public final long[] f76035f;

    public C13570i(C15870f0.a aVar, long j10, long j11, long[] jArr, int i10, int i11) {
        this.f76030a = new C15870f0.a(aVar);
        this.f76031b = j10;
        this.f76032c = j11;
        this.f76035f = jArr;
        this.f76033d = i10;
        this.f76034e = i11;
    }

    /* JADX INFO: renamed from: b */
    public static C13570i m72654b(C15870f0.a aVar, C18615i0 c18615i0) {
        long[] jArr;
        int i10;
        int i11;
        int iM90132u = c18615i0.m90132u();
        int iM90100P = (iM90132u & 1) != 0 ? c18615i0.m90100P() : -1;
        long jM90098N = (iM90132u & 2) != 0 ? c18615i0.m90098N() : -1L;
        if ((iM90132u & 4) == 4) {
            jArr = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr[i12] = c18615i0.m90096L();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        if ((iM90132u & 8) != 0) {
            c18615i0.m90114b0(4);
        }
        if (c18615i0.m90111a() >= 24) {
            c18615i0.m90114b0(21);
            int iM90099O = c18615i0.m90099O();
            i11 = iM90099O & 4095;
            i10 = (16773120 & iM90099O) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new C13570i(aVar, iM90100P, jM90098N, jArr2, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public long m72655a() {
        long j10 = this.f76031b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        C15870f0.a aVar = this.f76030a;
        return C18643w0.m90391U0((j10 * ((long) aVar.f84240g)) - 1, aVar.f84237d);
    }
}
