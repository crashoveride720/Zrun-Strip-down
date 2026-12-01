package p732xg;

import p580qg.AbstractC17667b;
import p580qg.AbstractC17675j;
import p580qg.C17678m;

/* JADX INFO: renamed from: xg.h */
/* JADX INFO: loaded from: classes4.dex */
public class C20171h extends AbstractC17667b {

    /* JADX INFO: renamed from: d */
    public static final byte[] f99853d = new byte[0];

    /* JADX INFO: renamed from: b */
    public byte[] f99854b;

    /* JADX INFO: renamed from: c */
    public final int[] f99855c;

    public C20171h(AbstractC17675j abstractC17675j) {
        super(abstractC17675j);
        this.f99854b = f99853d;
        this.f99855c = new int[32];
    }

    /* JADX INFO: renamed from: g */
    public static int m95453g(int[] iArr) throws C17678m {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            if (i14 > i10) {
                i12 = i13;
                i10 = i14;
            }
            if (i14 > i11) {
                i11 = i14;
            }
        }
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = i17 - i12;
            int i19 = iArr[i17] * i18 * i18;
            if (i19 > i16) {
                i15 = i17;
                i16 = i19;
            }
        }
        if (i12 <= i15) {
            int i20 = i12;
            i12 = i15;
            i15 = i20;
        }
        if (i12 - i15 <= length / 16) {
            throw C17678m.m86252a();
        }
        int i21 = i12 - 1;
        int i22 = -1;
        int i23 = i21;
        while (i21 > i15) {
            int i24 = i21 - i15;
            int i25 = i24 * i24 * (i12 - i21) * (i11 - iArr[i21]);
            if (i25 > i22) {
                i23 = i21;
                i22 = i25;
            }
            i21--;
        }
        return i23 << 3;
    }

    @Override // p580qg.AbstractC17667b
    /* JADX INFO: renamed from: a */
    public AbstractC17667b mo86223a(AbstractC17675j abstractC17675j) {
        return new C20171h(abstractC17675j);
    }

    @Override // p580qg.AbstractC17667b
    /* JADX INFO: renamed from: b */
    public C20165b mo86224b() throws C17678m {
        AbstractC17675j abstractC17675jM86227e = m86227e();
        int iM86247d = abstractC17675jM86227e.m86247d();
        int iM86246a = abstractC17675jM86227e.m86246a();
        C20165b c20165b = new C20165b(iM86247d, iM86246a);
        m95454h(iM86247d);
        int[] iArr = this.f99855c;
        for (int i10 = 1; i10 < 5; i10++) {
            byte[] bArrMo86242c = abstractC17675jM86227e.mo86242c((iM86246a * i10) / 5, this.f99854b);
            int i11 = (iM86247d << 2) / 5;
            for (int i12 = iM86247d / 5; i12 < i11; i12++) {
                int i13 = (bArrMo86242c[i12] & 255) >> 3;
                iArr[i13] = iArr[i13] + 1;
            }
        }
        int iM95453g = m95453g(iArr);
        byte[] bArrMo86241b = abstractC17675jM86227e.mo86241b();
        for (int i14 = 0; i14 < iM86246a; i14++) {
            int i15 = i14 * iM86247d;
            for (int i16 = 0; i16 < iM86247d; i16++) {
                if ((bArrMo86241b[i15 + i16] & 255) < iM95453g) {
                    c20165b.m95425n(i16, i14);
                }
            }
        }
        return c20165b;
    }

    @Override // p580qg.AbstractC17667b
    /* JADX INFO: renamed from: c */
    public C20164a mo86225c(int i10, C20164a c20164a) throws C17678m {
        AbstractC17675j abstractC17675jM86227e = m86227e();
        int iM86247d = abstractC17675jM86227e.m86247d();
        if (c20164a == null || c20164a.m95405l() < iM86247d) {
            c20164a = new C20164a(iM86247d);
        } else {
            c20164a.m95398d();
        }
        m95454h(iM86247d);
        byte[] bArrMo86242c = abstractC17675jM86227e.mo86242c(i10, this.f99854b);
        int[] iArr = this.f99855c;
        for (int i11 = 0; i11 < iM86247d; i11++) {
            int i12 = (bArrMo86242c[i11] & 255) >> 3;
            iArr[i12] = iArr[i12] + 1;
        }
        int iM95453g = m95453g(iArr);
        if (iM86247d < 3) {
            for (int i13 = 0; i13 < iM86247d; i13++) {
                if ((bArrMo86242c[i13] & 255) < iM95453g) {
                    c20164a.m95409q(i13);
                }
            }
        } else {
            int i14 = bArrMo86242c[0] & 255;
            int i15 = bArrMo86242c[1] & 255;
            int i16 = 1;
            while (i16 < iM86247d - 1) {
                int i17 = i16 + 1;
                int i18 = bArrMo86242c[i17] & 255;
                if ((((i15 << 2) - i14) - i18) / 2 < iM95453g) {
                    c20164a.m95409q(i16);
                }
                i14 = i15;
                i16 = i17;
                i15 = i18;
            }
        }
        return c20164a;
    }

    /* JADX INFO: renamed from: h */
    public final void m95454h(int i10) {
        if (this.f99854b.length < i10) {
            this.f99854b = new byte[i10];
        }
        for (int i11 = 0; i11 < 32; i11++) {
            this.f99855c[i11] = 0;
        }
    }
}
