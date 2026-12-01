package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.bs */
/* JADX INFO: loaded from: classes.dex */
class C2998bs {
    private static final String TAG = "bs";

    /* JADX INFO: renamed from: a */
    public static void m13210a(byte[] bArr, double d10) {
        for (int i10 = 0; i10 < bArr.length; i10 += 2) {
            int i11 = i10 + 1;
            int iM13209a = m13209a(bArr[i10], bArr[i11]);
            int i12 = (int) (((double) iM13209a) * d10);
            if (i12 < 32767 && i12 > -32768) {
                iM13209a = (short) i12;
            } else if (i12 > 32767) {
                iM13209a = 32767;
            } else if (i12 < -32768) {
                iM13209a = -32768;
            }
            bArr[i10] = (byte) (iM13209a & 255);
            bArr[i11] = (byte) ((iM13209a >> 8) & 255);
        }
    }

    /* JADX INFO: renamed from: b */
    public static double m13211b(byte[] bArr) {
        double dAbs = 0.0d;
        for (int i10 = 0; i10 < bArr.length; i10 += 2) {
            dAbs += (double) Math.abs(m13209a(bArr[i10], bArr[i10 + 1]));
        }
        return Math.log10(((dAbs / ((double) bArr.length)) / 2.0d) + 1.0d) * 10.0d;
    }

    /* JADX INFO: renamed from: c */
    public static double m13212c(byte[] bArr) {
        double d10 = 0.0d;
        for (int i10 = 0; i10 < bArr.length; i10 += 2) {
            int iM13209a = m13209a(bArr[i10], bArr[i10 + 1]);
            d10 += (double) (iM13209a * iM13209a);
        }
        return Math.min(5000.0d, Math.sqrt((d10 / ((double) bArr.length)) / 2.0d)) / 50.0d;
    }

    /* JADX INFO: renamed from: a */
    private static int m13209a(byte b10, byte b11) {
        int i10 = (b10 & 255) + ((b11 & 255) << 8);
        return i10 >= 32768 ? i10 - 65535 : i10;
    }
}
