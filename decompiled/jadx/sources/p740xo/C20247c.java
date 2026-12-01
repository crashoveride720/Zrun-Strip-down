package p740xo;

import p687vo.C19609e;

/* JADX INFO: renamed from: xo.c */
/* JADX INFO: loaded from: classes5.dex */
public class C20247c extends C20246b {
    /* JADX INFO: renamed from: e */
    public static final void m95708e(String str, int i10) {
        str.getClass();
        if (str.charAt(i10) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index " + i10 + ", but was '" + str.charAt(i10) + '\'').toString());
    }

    /* JADX INFO: renamed from: f */
    public static final void m95709f(long j10, byte[] bArr, int i10, int i11, int i12) {
        bArr.getClass();
        int i13 = 7 - i11;
        int i14 = 8 - i12;
        if (i14 > i13) {
            return;
        }
        while (true) {
            int i15 = C19609e.m93840d()[(int) ((j10 >> (i13 << 3)) & 255)];
            int i16 = i10 + 1;
            bArr[i10] = (byte) (i15 >> 8);
            i10 += 2;
            bArr[i16] = (byte) i15;
            if (i13 == i14) {
                return;
            } else {
                i13--;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final String m95710g(String str, int i10) {
        return str.length() <= i10 ? str : str.substring(0, i10).concat("...");
    }

    /* JADX INFO: renamed from: h */
    public static final C20245a m95711h(String str) {
        str.getClass();
        return C20245a.f100047c.m95701a(C19609e.m93842f(str, 0, 16, null, 4, null), C19609e.m93842f(str, 16, 32, null, 4, null));
    }

    /* JADX INFO: renamed from: i */
    public static final C20245a m95712i(String str) {
        str.getClass();
        long jM93842f = C19609e.m93842f(str, 0, 8, null, 4, null);
        m95708e(str, 8);
        long jM93842f2 = C19609e.m93842f(str, 9, 13, null, 4, null);
        m95708e(str, 13);
        long jM93842f3 = C19609e.m93842f(str, 14, 18, null, 4, null);
        m95708e(str, 18);
        long jM93842f4 = C19609e.m93842f(str, 19, 23, null, 4, null);
        m95708e(str, 23);
        return C20245a.f100047c.m95701a((jM93842f << 32) | (jM93842f2 << 16) | jM93842f3, (jM93842f4 << 48) | C19609e.m93842f(str, 24, 36, null, 4, null));
    }
}
