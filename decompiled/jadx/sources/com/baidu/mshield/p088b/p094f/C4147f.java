package com.baidu.mshield.p088b.p094f;

import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.baidu.mshield.b.f.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4147f {
    /* JADX INFO: renamed from: a */
    public static byte[] m18020a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i10 = 0; i10 < 256; i10++) {
            bArr2[i10] = (byte) i10;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            int i13 = bArr[length] & 255;
            byte b10 = bArr2[i12];
            i11 = (i13 + (b10 & 255) + i11) & 255;
            bArr2[i12] = bArr2[i11];
            bArr2[i11] = b10;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m18022b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m18023c(bArr, bArr2);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m18023c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM18020a = m18020a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            i10 = (i10 + 1) & 255;
            byte b10 = bArrM18020a[i10];
            i11 = ((b10 & 255) + i11) & 255;
            bArrM18020a[i10] = bArrM18020a[i11];
            bArrM18020a[i11] = b10;
            byte b11 = (byte) (bArrM18020a[((bArrM18020a[i10] & 255) + (b10 & 255)) & 255] ^ bArr[i12]);
            bArr3[i12] = b11;
            bArr3[i12] = (byte) (b11 ^ CommandCode.COMMAND_SEND_HEALTH_DETECT);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m18021a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m18023c(bArr, bArr2);
    }
}
