package ng;

import com.baidu.p055ar.C3091e0;
import java.util.Arrays;
import p416jg.C14892o;

/* JADX INFO: renamed from: ng.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C16477h {

    /* JADX INFO: renamed from: ng.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final byte[] f85952a;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i10 = 0; i10 < 10; i10++) {
                bArr[i10 + 48] = (byte) i10;
            }
            for (int i11 = 0; i11 < 26; i11++) {
                byte b10 = (byte) (i11 + 10);
                bArr[i11 + 65] = b10;
                bArr[i11 + 97] = b10;
            }
            f85952a = bArr;
        }

        /* JADX INFO: renamed from: a */
        public static int m82802a(char c10) {
            if (c10 < 128) {
                return f85952a[c10];
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m82797a(long j10) {
        int i10 = (int) j10;
        C14892o.m77289g(j10 == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", j10);
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static long[] m82798b(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        long[] jArr3 = new long[m82797a(length)];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    /* JADX INFO: renamed from: c */
    public static int m82799c(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX INFO: renamed from: d */
    public static long m82800d(long... jArr) {
        C14892o.m77286d(jArr.length > 0);
        long j10 = jArr[0];
        for (int i10 = 1; i10 < jArr.length; i10++) {
            long j11 = jArr[i10];
            if (j11 > j10) {
                j10 = j11;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public static Long m82801e(String str, int i10) {
        if (((String) C14892o.m77294l(str)).isEmpty()) {
            return null;
        }
        if (i10 < 2 || i10 > 36) {
            C3091e0.m13616a("radix must be between MIN_RADIX and MAX_RADIX but was ", i10);
            return null;
        }
        int i11 = str.charAt(0) == '-' ? 1 : 0;
        if (i11 == str.length()) {
            return null;
        }
        int i12 = i11 + 1;
        int iM82802a = a.m82802a(str.charAt(i11));
        if (iM82802a < 0 || iM82802a >= i10) {
            return null;
        }
        long j10 = -iM82802a;
        long j11 = i10;
        long j12 = Long.MIN_VALUE / j11;
        while (i12 < str.length()) {
            int i13 = i12 + 1;
            int iM82802a2 = a.m82802a(str.charAt(i12));
            if (iM82802a2 < 0 || iM82802a2 >= i10 || j10 < j12) {
                return null;
            }
            long j13 = j10 * j11;
            long j14 = iM82802a2;
            if (j13 < j14 - Long.MIN_VALUE) {
                return null;
            }
            j10 = j13 - j14;
            i12 = i13;
        }
        if (i11 != 0) {
            return Long.valueOf(j10);
        }
        if (j10 == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(-j10);
    }
}
