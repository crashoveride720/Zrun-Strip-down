package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class r75 {

    /* JADX INFO: renamed from: a */
    public static volatile int f55391a = 100;

    /* JADX INFO: renamed from: a */
    public static int m54983a(byte[] bArr, int i10, p75 p75Var) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return m54984b(b10, bArr, i11, p75Var);
        }
        p75Var.f54266a = b10;
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m54984b(int i10, byte[] bArr, int i11, p75 p75Var) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            p75Var.f54266a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            p75Var.f54266a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            p75Var.f54266a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            p75Var.f54266a = i18 | (b13 << CommandCode.COMMAND_SET_PUSH_DIAL);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                p75Var.f54266a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m54985c(byte[] bArr, int i10, int i11, p75 p75Var) throws ca5 {
        int iM54983a = m54983a(bArr, i10, p75Var);
        int i12 = p75Var.f54266a;
        if (i12 < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i12 <= i11 - iM54983a) {
            return iM54983a;
        }
        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static int m54986d(byte[] bArr, int i10, p75 p75Var) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            p75Var.f54267b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        p75Var.f54267b = j11;
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public static int m54987e(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    /* JADX INFO: renamed from: f */
    public static long m54988f(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: g */
    public static int m54989g(byte[] bArr, int i10, p75 p75Var) throws ca5 {
        int iM54985c = m54985c(bArr, i10, bArr.length, p75Var);
        int i11 = p75Var.f54266a;
        if (i11 == 0) {
            p75Var.f54268c = "";
            return iM54985c;
        }
        p75Var.f54268c = ec5.m48660d(bArr, iM54985c, i11);
        return iM54985c + i11;
    }

    /* JADX INFO: renamed from: h */
    public static int m54990h(byte[] bArr, int i10, p75 p75Var) throws ca5 {
        int iM54985c = m54985c(bArr, i10, bArr.length, p75Var);
        int i11 = p75Var.f54266a;
        if (i11 == 0) {
            p75Var.f54268c = c85.f45180b;
            return iM54985c;
        }
        p75Var.f54268c = c85.m47680F(bArr, iM54985c, i11);
        return iM54985c + i11;
    }

    /* JADX INFO: renamed from: i */
    public static int m54991i(hb5 hb5Var, byte[] bArr, int i10, int i11, p75 p75Var) throws IOException {
        Object objMo50310k = hb5Var.mo50310k();
        int iM54993k = m54993k(objMo50310k, hb5Var, bArr, i10, i11, p75Var);
        hb5Var.mo50307g(objMo50310k);
        p75Var.f54268c = objMo50310k;
        return iM54993k;
    }

    /* JADX INFO: renamed from: j */
    public static int m54992j(hb5 hb5Var, byte[] bArr, int i10, int i11, int i12, p75 p75Var) throws IOException {
        Object objMo50310k = hb5Var.mo50310k();
        int iM54994l = m54994l(objMo50310k, hb5Var, bArr, i10, i11, i12, p75Var);
        hb5Var.mo50307g(objMo50310k);
        p75Var.f54268c = objMo50310k;
        return iM54994l;
    }

    /* JADX INFO: renamed from: k */
    public static int m54993k(Object obj, hb5 hb5Var, byte[] bArr, int i10, int i11, p75 p75Var) throws IOException {
        int iM54985c = m54985c(bArr, i10, i11, p75Var);
        int i12 = p75Var.f54266a;
        int i13 = p75Var.f54270e + 1;
        p75Var.f54270e = i13;
        m55000r(i13);
        int i14 = i12 + iM54985c;
        hb5Var.mo50302b(obj, bArr, iM54985c, i14, p75Var);
        p75Var.f54270e--;
        p75Var.f54268c = obj;
        return i14;
    }

    /* JADX INFO: renamed from: l */
    public static int m54994l(Object obj, hb5 hb5Var, byte[] bArr, int i10, int i11, int i12, p75 p75Var) throws IOException {
        int i13 = p75Var.f54270e + 1;
        p75Var.f54270e = i13;
        m55000r(i13);
        int iM56468E = ((ua5) hb5Var).m56468E(obj, bArr, i10, i11, i12, p75Var);
        p75Var.f54270e--;
        p75Var.f54268c = obj;
        return iM56468E;
    }

    /* JADX INFO: renamed from: m */
    public static int m54995m(int i10, byte[] bArr, int i11, int i12, w95 w95Var, p75 p75Var) {
        m95 m95Var = (m95) w95Var;
        int iM54983a = m54983a(bArr, i11, p75Var);
        m95Var.mo52746B(p75Var.f54266a);
        while (iM54983a < i12) {
            int iM54983a2 = m54983a(bArr, iM54983a, p75Var);
            if (i10 != p75Var.f54266a) {
                break;
            }
            iM54983a = m54983a(bArr, iM54983a2, p75Var);
            m95Var.mo52746B(p75Var.f54266a);
        }
        return iM54983a;
    }

    /* JADX INFO: renamed from: n */
    public static int m54996n(byte[] bArr, int i10, w95 w95Var, p75 p75Var) throws IOException {
        m95 m95Var = (m95) w95Var;
        int iM54985c = m54985c(bArr, i10, bArr.length, p75Var);
        int i11 = p75Var.f54266a + iM54985c;
        while (iM54985c < i11) {
            iM54985c = m54983a(bArr, iM54985c, p75Var);
            m95Var.mo52746B(p75Var.f54266a);
        }
        if (iM54985c == i11) {
            return iM54985c;
        }
        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public static int m54997o(hb5 hb5Var, int i10, byte[] bArr, int i11, int i12, w95 w95Var, p75 p75Var) throws IOException {
        int iM54991i = m54991i(hb5Var, bArr, i11, i12, p75Var);
        w95Var.add(p75Var.f54268c);
        while (iM54991i < i12) {
            int iM54983a = m54983a(bArr, iM54991i, p75Var);
            if (i10 != p75Var.f54266a) {
                break;
            }
            iM54991i = m54991i(hb5Var, bArr, iM54983a, i12, p75Var);
            w95Var.add(p75Var.f54268c);
        }
        return iM54991i;
    }

    /* JADX INFO: renamed from: p */
    public static int m54998p(int i10, byte[] bArr, int i11, int i12, ub5 ub5Var, p75 p75Var) throws ca5 {
        if ((i10 >>> 3) == 0) {
            q75.m54621a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM54986d = m54986d(bArr, i11, p75Var);
            ub5Var.m56508k(i10, Long.valueOf(p75Var.f54267b));
            return iM54986d;
        }
        if (i13 == 1) {
            ub5Var.m56508k(i10, Long.valueOf(m54988f(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iM54985c = m54985c(bArr, i11, bArr.length, p75Var);
            int i14 = p75Var.f54266a;
            if (i14 == 0) {
                ub5Var.m56508k(i10, c85.f45180b);
            } else {
                ub5Var.m56508k(i10, c85.m47680F(bArr, iM54985c, i14));
            }
            return iM54985c + i14;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                ub5Var.m56508k(i10, Integer.valueOf(m54987e(bArr, i11)));
                return i11 + 4;
            }
            q75.m54621a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i15 = (i10 & (-8)) | 4;
        ub5 ub5VarM56499b = ub5.m56499b();
        int i16 = p75Var.f54270e + 1;
        p75Var.f54270e = i16;
        m55000r(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iM54983a = m54983a(bArr, i11, p75Var);
            int i18 = p75Var.f54266a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iM54983a;
                break;
            }
            i11 = m54998p(i18, bArr, iM54983a, i12, ub5VarM56499b, p75Var);
            i17 = i18;
        }
        p75Var.f54270e--;
        if (i11 > i12 || i17 != i15) {
            q75.m54621a("Failed to parse the message.");
            return 0;
        }
        ub5Var.m56508k(i10, ub5VarM56499b);
        return i11;
    }

    /* JADX INFO: renamed from: q */
    public static int m54999q(int i10, byte[] bArr, int i11, int i12, p75 p75Var) throws ca5 {
        if ((i10 >>> 3) == 0) {
            q75.m54621a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m54986d(bArr, i11, p75Var);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return m54985c(bArr, i11, bArr.length, p75Var) + p75Var.f54266a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            q75.m54621a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = p75Var.f54270e + 1;
        p75Var.f54270e = i15;
        m55000r(i15);
        int i16 = 0;
        while (i11 < i12) {
            i11 = m54983a(bArr, i11, p75Var);
            i16 = p75Var.f54266a;
            if (i16 == i14) {
                break;
            }
            i11 = m54999q(i16, bArr, i11, i12, p75Var);
        }
        p75Var.f54270e--;
        if (i11 <= i12 && i16 == i14) {
            return i11;
        }
        q75.m54621a("Failed to parse the message.");
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m55000r(int i10) throws ca5 {
        if (i10 < f55391a) {
            return;
        }
        q75.m54621a("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
