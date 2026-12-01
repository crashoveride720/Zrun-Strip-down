package com.google.android.gms.internal.ads;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class wt4 {
    /* JADX INFO: renamed from: a */
    public static byte[] m57591a(byte[] bArr) {
        if (bArr.length != 16) {
            C16412h0.m82600a("value must be a block.");
            return null;
        }
        byte[] bArr2 = new byte[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            byte b10 = bArr[i10];
            byte b11 = (byte) ((b10 + b10) & 254);
            bArr2[i10] = b11;
            if (i10 < 15) {
                bArr2[i10] = (byte) (((bArr[i11] >> 7) & 1) | b11);
            }
            i10 = i11;
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }
}
