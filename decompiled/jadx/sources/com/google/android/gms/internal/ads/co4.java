package com.google.android.gms.internal.ads;

import com.qix.library.sdk.BTConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class co4 {
    /* JADX INFO: renamed from: a */
    public static byte[] m47872a(byte[] bArr, byte[] bArr2) {
        long jM47873b = m47873b(bArr, 0) & 67108863;
        int i10 = 3;
        long jM47873b2 = m47873b(bArr, 3) >> 2;
        long jM47873b3 = m47873b(bArr, 6) >> 4;
        long jM47873b4 = m47873b(bArr, 9) >> 6;
        long jM47873b5 = m47873b(bArr, 12) >> 8;
        byte[] bArr3 = new byte[17];
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        int i11 = 0;
        while (true) {
            int length = bArr2.length;
            if (i11 >= length) {
                long j15 = j10 + (j11 >> 26);
                long j16 = j15 & 67108863;
                long j17 = j12 + (j15 >> 26);
                long j18 = j17 & 67108863;
                long j19 = j13 + (j17 >> 26);
                long j20 = j19 & 67108863;
                long j21 = j14 + ((j19 >> 26) * 5);
                long j22 = j21 & 67108863;
                long j23 = j22 + 5;
                long j24 = (j11 & 67108863) + (j21 >> 26);
                long j25 = j24 + (j23 >> 26);
                long j26 = (j25 >> 26) + j16;
                long j27 = j18 + (j26 >> 26);
                long j28 = (j20 + (j27 >> 26)) - 67108864;
                long j29 = j28 >> 63;
                long j30 = ~j29;
                long j31 = (j24 & j29) | (j25 & 67108863 & j30);
                long j32 = (j16 & j29) | (j26 & 67108863 & j30);
                long j33 = (j18 & j29) | (j27 & 67108863 & j30);
                long j34 = (j20 & j29) | (j28 & j30);
                long jM47873b6 = (((j23 & 67108863 & j30) | (j22 & j29) | (j31 << 26)) & 4294967295L) + m47873b(bArr, 16);
                long jM47873b7 = (((j31 >> 6) | (j32 << 20)) & 4294967295L) + m47873b(bArr, 20);
                long jM47873b8 = (((j33 << 14) | (j32 >> 12)) & 4294967295L) + m47873b(bArr, 24);
                long jM47873b9 = (((j33 >> 18) | (j34 << 8)) & 4294967295L) + m47873b(bArr, 28);
                byte[] bArr4 = new byte[16];
                m47874c(bArr4, jM47873b6 & 4294967295L, 0);
                long j35 = jM47873b7 + (jM47873b6 >> 32);
                m47874c(bArr4, j35 & 4294967295L, 4);
                long j36 = jM47873b8 + (j35 >> 32);
                m47874c(bArr4, j36 & 4294967295L, 8);
                m47874c(bArr4, (jM47873b9 + (j36 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i11);
            System.arraycopy(bArr2, i11, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long j37 = jM47873b5 & 1048575;
            long j38 = jM47873b4 & 66076671;
            long j39 = jM47873b3 & 67092735;
            long j40 = jM47873b2 & 67108611;
            long j41 = j37 * 5;
            long j42 = j38 * 5;
            long j43 = j39 * 5;
            long jM47873b10 = j14 + (m47873b(bArr3, 0) & 67108863);
            long jM47873b11 = j11 + ((m47873b(bArr3, i10) >> 2) & 67108863);
            long jM47873b12 = j10 + ((m47873b(bArr3, 6) >> 4) & 67108863);
            long jM47873b13 = j12 + (m47873b(bArr3, 9) >> 6);
            long jM47873b14 = j13 + ((m47873b(bArr3, 12) >> 8) | ((long) (bArr3[16] << BTConstants.NOTIFY_TYPE_MEITUAN)));
            long j44 = (jM47873b10 * jM47873b) + (jM47873b11 * j41) + (jM47873b12 * j42) + (jM47873b13 * j43) + (j40 * 5 * jM47873b14);
            long j45 = (jM47873b10 * j40) + (jM47873b11 * jM47873b) + (jM47873b12 * j41) + (jM47873b13 * j42) + (j43 * jM47873b14) + (j44 >> 26);
            long j46 = (jM47873b10 * j39) + (jM47873b11 * j40) + (jM47873b12 * jM47873b) + (jM47873b13 * j41) + (j42 * jM47873b14) + (j45 >> 26);
            long j47 = j46 & 67108863;
            long j48 = (jM47873b10 * j38) + (jM47873b11 * j39) + (jM47873b12 * j40) + (jM47873b13 * jM47873b) + (jM47873b14 * j41) + (j46 >> 26);
            long j49 = (jM47873b10 * j37) + (jM47873b11 * j38) + (jM47873b12 * j39) + (jM47873b13 * j40) + (jM47873b14 * jM47873b) + (j48 >> 26);
            j13 = j49 & 67108863;
            long j50 = (j44 & 67108863) + ((j49 >> 26) * 5);
            j14 = j50 & 67108863;
            j11 = (j45 & 67108863) + (j50 >> 26);
            i11 += 16;
            j12 = j48 & 67108863;
            j10 = j47;
            jM47873b2 = jM47873b2;
            i10 = 3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m47873b(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((long) (((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16))) & 4294967295L;
    }

    /* JADX INFO: renamed from: c */
    public static void m47874c(byte[] bArr, long j10, int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            bArr[i10 + i11] = (byte) (255 & j10);
            j10 >>= 8;
        }
    }
}
