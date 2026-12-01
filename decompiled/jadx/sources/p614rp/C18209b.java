package p614rp;

import p627sp.C18528b;
import p687vo.C19606c0;

/* JADX INFO: renamed from: rp.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C18209b {

    /* JADX INFO: renamed from: a */
    public static final C18231j.a f93320a = new C18231j.a();

    /* JADX INFO: renamed from: b */
    public static final int f93321b = -1234567890;

    /* JADX INFO: renamed from: a */
    public static final boolean m88518a(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        bArr.getClass();
        bArr2.getClass();
        for (int i13 = 0; i13 < i12; i13++) {
            if (bArr[i13 + i10] != bArr2[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m88519b(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m88520c() {
        return f93321b;
    }

    /* JADX INFO: renamed from: d */
    public static final C18231j.a m88521d() {
        return f93320a;
    }

    /* JADX INFO: renamed from: e */
    public static final int m88522e(C18241o c18241o, int i10) {
        c18241o.getClass();
        return i10 == f93321b ? c18241o.m88719F() : i10;
    }

    /* JADX INFO: renamed from: f */
    public static final int m88523f(byte[] bArr, int i10) {
        bArr.getClass();
        return i10 == f93321b ? bArr.length : i10;
    }

    /* JADX INFO: renamed from: g */
    public static final C18231j.a m88524g(C18231j.a aVar) {
        aVar.getClass();
        return aVar == f93320a ? new C18231j.a() : aVar;
    }

    /* JADX INFO: renamed from: h */
    public static final int m88525h(int i10) {
        return ((i10 & 255) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    /* JADX INFO: renamed from: i */
    public static final long m88526i(long j10) {
        return ((j10 & 255) << 56) | (((-72057594037927936L) & j10) >>> 56) | ((71776119061217280L & j10) >>> 40) | ((280375465082880L & j10) >>> 24) | ((1095216660480L & j10) >>> 8) | ((4278190080L & j10) << 8) | ((16711680 & j10) << 24) | ((65280 & j10) << 40);
    }

    /* JADX INFO: renamed from: j */
    public static final short m88527j(short s10) {
        return (short) (((s10 & 255) << 8) | ((65280 & s10) >>> 8));
    }

    /* JADX INFO: renamed from: k */
    public static final String m88528k(byte b10) {
        return C19606c0.m93829z(new char[]{C18528b.m89847d()[(b10 >> 4) & 15], C18528b.m89847d()[b10 & 15]});
    }

    /* JADX INFO: renamed from: l */
    public static final String m88529l(int i10) {
        if (i10 == 0) {
            return "0";
        }
        int i11 = 0;
        char[] cArr = {C18528b.m89847d()[(i10 >> 28) & 15], C18528b.m89847d()[(i10 >> 24) & 15], C18528b.m89847d()[(i10 >> 20) & 15], C18528b.m89847d()[(i10 >> 16) & 15], C18528b.m89847d()[(i10 >> 12) & 15], C18528b.m89847d()[(i10 >> 8) & 15], C18528b.m89847d()[(i10 >> 4) & 15], C18528b.m89847d()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        return C19606c0.m93808A(cArr, i11, 8);
    }
}
