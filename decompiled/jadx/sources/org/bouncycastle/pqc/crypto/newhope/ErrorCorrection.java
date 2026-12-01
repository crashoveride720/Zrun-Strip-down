package org.bouncycastle.pqc.crypto.newhope;

import com.p259uc.crashsdk.export.LogType;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
class ErrorCorrection {
    public static short LDDecode(int i10, int i11, int i12, int i13) {
        return (short) (((((m84798g(i10) + m84798g(i11)) + m84798g(i12)) + m84798g(i13)) - 98312) >>> 31);
    }

    public static int abs(int i10) {
        int i11 = i10 >> 31;
        return (i10 ^ i11) - i11;
    }

    /* JADX INFO: renamed from: f */
    public static int m84797f(int[] iArr, int i10, int i11, int i12) {
        int i13 = (i12 * 2730) >> 25;
        int i14 = i13 - ((12288 - (i12 - (i13 * 12289))) >> 31);
        iArr[i10] = (i14 >> 1) + (i14 & 1);
        int i15 = i14 - 1;
        iArr[i11] = (i15 >> 1) + (i15 & 1);
        return abs(i12 - (iArr[i10] * 24578));
    }

    /* JADX INFO: renamed from: g */
    public static int m84798g(int i10) {
        int i11 = (i10 * 2730) >> 27;
        int i12 = i11 - ((49155 - (i10 - (49156 * i11))) >> 31);
        return abs((((i12 >> 1) + (i12 & 1)) * 98312) - i10);
    }

    public static void helpRec(short[] sArr, short[] sArr2, byte[] bArr, byte b10) {
        short s10 = 8;
        byte[] bArr2 = new byte[8];
        bArr2[0] = b10;
        byte[] bArr3 = new byte[32];
        ChaCha20.process(bArr, bArr2, bArr3, 0, 32);
        int[] iArr = new int[8];
        int i10 = 0;
        while (i10 < 256) {
            int i11 = ((bArr3[i10 >>> 3] >>> (i10 & 7)) & 1) * 4;
            int i12 = i10 + 256;
            int i13 = i10 + 512;
            int iM84797f = m84797f(iArr, 0, 4, (sArr2[i10] * s10) + i11) + m84797f(iArr, 1, 5, (sArr2[i12] * s10) + i11) + m84797f(iArr, 2, 6, (sArr2[i13] * s10) + i11);
            int i14 = i10 + LogType.UNEXP_OTHER;
            int iM84797f2 = (24577 - (iM84797f + m84797f(iArr, 3, 7, (sArr2[i14] * s10) + i11))) >> 31;
            int i15 = ~iM84797f2;
            int[] iArr2 = {(i15 & iArr[0]) ^ (iArr[4] & iM84797f2), (i15 & iArr[1]) ^ (iArr[5] & iM84797f2), (i15 & iArr[2]) ^ (iArr[6] & iM84797f2), (iArr[7] & iM84797f2) ^ (i15 & iArr[3])};
            int i16 = iArr2[0];
            int i17 = iArr2[3];
            sArr[i10] = (short) ((i16 - i17) & 3);
            sArr[i12] = (short) ((iArr2[1] - i17) & 3);
            sArr[i13] = (short) ((iArr2[2] - i17) & 3);
            sArr[i14] = (short) (((-iM84797f2) + (i17 * 2)) & 3);
            i10++;
            s10 = 8;
        }
    }

    public static void rec(byte[] bArr, short[] sArr, short[] sArr2) {
        Arrays.fill(bArr, (byte) 0);
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = (sArr[i10] * 8) + 196624;
            int i12 = sArr2[i10] * 2;
            int i13 = i10 + LogType.UNEXP_OTHER;
            short s10 = sArr2[i13];
            int i14 = i11 - ((i12 + s10) * 12289);
            int i15 = i10 + 256;
            int i16 = ((sArr[i15] * 8) + 196624) - (((sArr2[i15] * 2) + s10) * 12289);
            int i17 = i10 + 512;
            int[] iArr = {i14, i16, ((sArr[i17] * 8) + 196624) - (((sArr2[i17] * 2) + s10) * 12289), ((sArr[i13] * 8) + 196624) - (s10 * 12289)};
            int i18 = i10 >>> 3;
            bArr[i18] = (byte) ((LDDecode(iArr[0], iArr[1], iArr[2], iArr[3]) << (i10 & 7)) | bArr[i18]);
        }
    }
}
