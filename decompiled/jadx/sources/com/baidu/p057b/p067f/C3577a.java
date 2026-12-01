package com.baidu.p057b.p067f;

import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.baidu.b.f.a */
/* JADX INFO: loaded from: classes.dex */
public class C3577a {

    /* JADX INFO: renamed from: a */
    private String f16439a;

    /* JADX INFO: renamed from: b */
    private boolean f16440b;

    /* JADX INFO: renamed from: c */
    private boolean f16441c;

    public C3577a(String str, boolean z10, boolean z11) {
        this.f16439a = str;
        this.f16440b = z10;
        this.f16441c = z11;
    }

    /* JADX INFO: renamed from: a */
    public String m15484a(byte[] bArr) {
        int i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i11 = 0; i11 < (bArr.length + 4) / 5; i11++) {
            short[] sArr = new short[5];
            int i12 = 5;
            for (int i13 = 0; i13 < 5; i13++) {
                int i14 = (i11 * 5) + i13;
                if (i14 < bArr.length) {
                    sArr[i13] = (short) (bArr[i14] & 255);
                } else {
                    sArr[i13] = 0;
                    i12--;
                }
            }
            int iM15483a = m15483a(i12);
            short s10 = sArr[0];
            short s11 = sArr[1];
            short s12 = sArr[2];
            short s13 = sArr[3];
            short s14 = sArr[4];
            int[] iArr = {(byte) ((s10 >> 3) & 31), (byte) (((s10 & 7) << 2) | ((s11 >> 6) & 3)), (byte) ((s11 >> 1) & 31), (byte) (((s11 & 1) << 4) | ((s12 >> 4) & 15)), (byte) (((s12 & 15) << 1) | ((s13 >> 7) & 1)), (byte) ((s13 >> 2) & 31), (byte) (((s14 >> 5) & 7) | ((s13 & 3) << 3)), (byte) (s14 & 31)};
            int i15 = 0;
            while (true) {
                i10 = 8 - iM15483a;
                if (i15 >= i10) {
                    break;
                }
                char cCharAt = this.f16439a.charAt(iArr[i15]);
                if (this.f16441c) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                byteArrayOutputStream.write(cCharAt);
                i15++;
            }
            if (this.f16440b) {
                while (i10 < 8) {
                    byteArrayOutputStream.write(61);
                    i10++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: renamed from: a */
    private static int m15483a(int i10) {
        if (i10 == 1) {
            return 6;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 == 3) {
            return 3;
        }
        if (i10 != 4) {
            return i10 != 5 ? -1 : 0;
        }
        return 1;
    }
}
