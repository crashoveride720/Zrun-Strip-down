package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class hd4 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f49218a;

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
        f49218a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static int m50314a(char c10) {
        if (c10 < 128) {
            return f49218a[c10];
        }
        return -1;
    }
}
