package p627sp;

import java.io.EOFException;
import p614rp.C18209b;
import p614rp.C18226g1;
import p614rp.C18231j;
import p614rp.C18232j0;
import p614rp.C18248r0;
import p614rp.C18250s0;

/* JADX INFO: renamed from: sp.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C18527a {

    /* JADX INFO: renamed from: a */
    public static final byte[] f94289a = C18226g1.m88591a("0123456789abcdef");

    /* JADX INFO: renamed from: b */
    public static final long[] f94290b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    /* JADX INFO: renamed from: b */
    public static final C18231j.a m89837b(C18231j c18231j, C18231j.a aVar) {
        c18231j.getClass();
        aVar.getClass();
        C18231j.a aVarM88524g = C18209b.m88524g(aVar);
        if (aVarM88524g.f93335a != null) {
            C18248r0.m88772a("already attached to a buffer");
            return null;
        }
        aVarM88524g.f93335a = c18231j;
        aVarM88524g.f93336b = true;
        return aVarM88524g;
    }

    /* JADX INFO: renamed from: c */
    public static final int m89838c(long j10) {
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j10)) * 10) >>> 5;
        return iNumberOfLeadingZeros + (j10 > f94290b[iNumberOfLeadingZeros] ? 1 : 0);
    }

    /* JADX INFO: renamed from: d */
    public static final byte[] m89839d() {
        return f94289a;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m89840e(C18250s0 c18250s0, int i10, byte[] bArr, int i11, int i12) {
        c18250s0.getClass();
        bArr.getClass();
        int i13 = c18250s0.f93395c;
        byte[] bArr2 = c18250s0.f93393a;
        while (i11 < i12) {
            if (i10 == i13) {
                c18250s0 = c18250s0.f93398f;
                c18250s0.getClass();
                byte[] bArr3 = c18250s0.f93393a;
                bArr2 = bArr3;
                i10 = c18250s0.f93394b;
                i13 = c18250s0.f93395c;
            }
            if (bArr2[i10] != bArr[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static final String m89841f(C18231j c18231j, long j10) throws EOFException {
        c18231j.getClass();
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c18231j.m88610F(j11) == 13) {
                String strMo88668y0 = c18231j.mo88668y0(j11);
                c18231j.skip(2L);
                return strMo88668y0;
            }
        }
        String strMo88668y1 = c18231j.mo88668y0(j10);
        c18231j.skip(1L);
        return strMo88668y1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009f A[LOOP:0: B:8:0x0020->B:46:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x009e A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static final int m89842g(C18231j c18231j, C18232j0 c18232j0, boolean z10) {
        int i10;
        int i11;
        C18250s0 c18250s0;
        int i12;
        int i13;
        c18231j.getClass();
        c18232j0.getClass();
        C18250s0 c18250s1 = c18231j.f93333a;
        if (c18250s1 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = c18250s1.f93393a;
        int i14 = c18250s1.f93394b;
        int i15 = c18250s1.f93395c;
        int[] iArrM88680o = c18232j0.m88680o();
        C18250s0 c18250s2 = c18250s1;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrM88680o[i17];
            int i20 = i17 + 2;
            int i21 = iArrM88680o[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (c18250s2 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrM88680o[i20]) {
                        i11 = iArrM88680o[i20 + i19];
                        if (i10 == i15) {
                            c18250s2 = c18250s2.f93398f;
                            c18250s2.getClass();
                            i10 = c18250s2.f93394b;
                            bArr = c18250s2.f93393a;
                            i15 = c18250s2.f93395c;
                            if (c18250s2 == c18250s1) {
                                c18250s2 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) == iArrM88680o[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        c18250s2.getClass();
                        C18250s0 c18250s3 = c18250s2.f93398f;
                        c18250s3.getClass();
                        i13 = c18250s3.f93394b;
                        byte[] bArr2 = c18250s3.f93393a;
                        i12 = c18250s3.f93395c;
                        if (c18250s3 != c18250s1) {
                            c18250s0 = c18250s3;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            c18250s0 = null;
                        }
                    } else {
                        c18250s0 = c18250s2;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrM88680o[i26];
                        i10 = i13;
                        i15 = i12;
                        c18250s2 = c18250s0;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    c18250s2 = c18250s0;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m89843h(C18231j c18231j, C18232j0 c18232j0, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m89842g(c18231j, c18232j0, z10);
    }
}
