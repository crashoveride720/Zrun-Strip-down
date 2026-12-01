package ec;

import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p679vb.C19293e0;
import p754yb.C20605x;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: ec.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C13332h implements InterfaceC13331g {

    /* JADX INFO: renamed from: a */
    public final long[] f75129a;

    /* JADX INFO: renamed from: b */
    public final long[] f75130b;

    /* JADX INFO: renamed from: c */
    public final long f75131c;

    /* JADX INFO: renamed from: d */
    public final long f75132d;

    public C13332h(long[] jArr, long[] jArr2, long j10, long j11) {
        this.f75129a = jArr;
        this.f75130b = jArr2;
        this.f75131c = j10;
        this.f75132d = j11;
    }

    /* JADX INFO: renamed from: a */
    public static C13332h m71745a(long j10, long j11, C19293e0.a aVar, C15681b0 c15681b0) {
        int iM80422D;
        c15681b0.m80435Q(10);
        int iM80449n = c15681b0.m80449n();
        C13332h c13332h = null;
        if (iM80449n <= 0) {
            return null;
        }
        int i10 = aVar.f97487d;
        long jM80582D0 = C15703m0.m80582D0(iM80449n, ((long) (i10 >= 32000 ? 1152 : 576)) * 1000000, i10);
        int iM80428J = c15681b0.m80428J();
        int iM80428J2 = c15681b0.m80428J();
        int iM80428J3 = c15681b0.m80428J();
        c15681b0.m80435Q(2);
        long j12 = j11 + ((long) aVar.f97486c);
        long[] jArr = new long[iM80428J];
        long[] jArr2 = new long[iM80428J];
        int i11 = 0;
        long j13 = j11;
        while (i11 < iM80428J) {
            C13332h c13332h2 = c13332h;
            int i12 = iM80428J2;
            long[] jArr3 = jArr;
            jArr3[i11] = (((long) i11) * jM80582D0) / ((long) iM80428J);
            jArr2[i11] = Math.max(j13, j12);
            if (iM80428J3 == 1) {
                iM80422D = c15681b0.m80422D();
            } else if (iM80428J3 == 2) {
                iM80422D = c15681b0.m80428J();
            } else if (iM80428J3 == 3) {
                iM80422D = c15681b0.m80425G();
            } else {
                if (iM80428J3 != 4) {
                    return c13332h2;
                }
                iM80422D = c15681b0.m80426H();
            }
            j13 += (long) (iM80422D * i12);
            i11++;
            c13332h = c13332h2;
            iM80428J2 = i12;
            jArr = jArr3;
        }
        long[] jArr4 = jArr;
        if (j10 != -1 && j10 != j13) {
            StringBuilder sb2 = new StringBuilder(67);
            sb2.append("VBRI data size mismatch: ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j13);
            C15710s.m80717i("VbriSeeker", sb2.toString());
        }
        return new C13332h(jArr4, jArr2, jM80582D0, j13);
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        int iM80632i = C15703m0.m80632i(this.f75129a, j10, true, true);
        C20605x c20605x = new C20605x(this.f75129a[iM80632i], this.f75130b[iM80632i]);
        if (c20605x.f101375a >= j10 || iM80632i == this.f75129a.length - 1) {
            return new InterfaceC20604w.a(c20605x);
        }
        int i10 = iM80632i + 1;
        return new InterfaceC20604w.a(c20605x, new C20605x(this.f75129a[i10], this.f75130b[i10]));
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: c */
    public long mo71721c() {
        return this.f75132d;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return true;
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: e */
    public long mo71722e(long j10) {
        return this.f75129a[C15703m0.m80632i(this.f75130b, j10, true, true)];
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f75131c;
    }
}
