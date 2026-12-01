package ec;

import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p679vb.C19293e0;
import p754yb.C20605x;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: ec.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C13333i implements InterfaceC13331g {

    /* JADX INFO: renamed from: a */
    public final long f75133a;

    /* JADX INFO: renamed from: b */
    public final int f75134b;

    /* JADX INFO: renamed from: c */
    public final long f75135c;

    /* JADX INFO: renamed from: d */
    public final long f75136d;

    /* JADX INFO: renamed from: e */
    public final long f75137e;

    /* JADX INFO: renamed from: f */
    public final long[] f75138f;

    public C13333i(long j10, int i10, long j11, long j12, long[] jArr) {
        this.f75133a = j10;
        this.f75134b = i10;
        this.f75135c = j11;
        this.f75138f = jArr;
        this.f75136d = j12;
        this.f75137e = j12 != -1 ? j10 + j12 : -1L;
    }

    /* JADX INFO: renamed from: a */
    public static C13333i m71746a(long j10, long j11, C19293e0.a aVar, C15681b0 c15681b0) {
        int iM80426H;
        int i10 = aVar.f97490g;
        int i11 = aVar.f97487d;
        int iM80449n = c15681b0.m80449n();
        if ((iM80449n & 1) != 1 || (iM80426H = c15681b0.m80426H()) == 0) {
            return null;
        }
        long jM80582D0 = C15703m0.m80582D0(iM80426H, ((long) i10) * 1000000, i11);
        if ((iM80449n & 6) != 6) {
            return new C13333i(j11, aVar.f97486c, jM80582D0);
        }
        long jM80424F = c15681b0.m80424F();
        long[] jArr = new long[100];
        for (int i12 = 0; i12 < 100; i12++) {
            jArr[i12] = c15681b0.m80422D();
        }
        if (j10 != -1) {
            long j12 = j11 + jM80424F;
            if (j10 != j12) {
                StringBuilder sb2 = new StringBuilder(67);
                sb2.append("XING data size mismatch: ");
                sb2.append(j10);
                sb2.append(", ");
                sb2.append(j12);
                C15710s.m80717i("XingSeeker", sb2.toString());
            }
        }
        return new C13333i(j11, aVar.f97486c, jM80582D0, jM80424F, jArr);
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        if (!mo9218d()) {
            return new InterfaceC20604w.a(new C20605x(0L, this.f75133a + ((long) this.f75134b)));
        }
        long jM80648q = C15703m0.m80648q(j10, 0L, this.f75135c);
        double d10 = (jM80648q * 100.0d) / this.f75135c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = (long[]) C15678a.m80396h(this.f75138f);
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        return new InterfaceC20604w.a(new C20605x(jM80648q, this.f75133a + C15703m0.m80648q(Math.round((d11 / 256.0d) * this.f75136d), this.f75134b, this.f75136d - 1)));
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: c */
    public long mo71721c() {
        return this.f75137e;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return this.f75138f != null;
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: e */
    public long mo71722e(long j10) {
        long j11 = j10 - this.f75133a;
        if (!mo9218d() || j11 <= this.f75134b) {
            return 0L;
        }
        long[] jArr = (long[]) C15678a.m80396h(this.f75138f);
        double d10 = (j11 * 256.0d) / this.f75136d;
        int iM80632i = C15703m0.m80632i(jArr, (long) d10, true, true);
        long jM71747g = m71747g(iM80632i);
        long j12 = jArr[iM80632i];
        int i10 = iM80632i + 1;
        long jM71747g2 = m71747g(i10);
        long j13 = iM80632i == 99 ? 256L : jArr[i10];
        return jM71747g + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jM71747g2 - jM71747g));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f75135c;
    }

    /* JADX INFO: renamed from: g */
    public final long m71747g(int i10) {
        return (this.f75135c * ((long) i10)) / 100;
    }

    public C13333i(long j10, int i10, long j11) {
        this(j10, i10, j11, -1L, null);
    }
}
