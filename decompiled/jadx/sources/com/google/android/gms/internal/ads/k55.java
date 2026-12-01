package com.google.android.gms.internal.ads;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class k55 {
    /* JADX INFO: renamed from: a */
    public static byte[] m51663a(String str) {
        if ((str.length() & 1) != 0) {
            C16412h0.m82600a("Expected a string of even length");
            return null;
        }
        int length = str.length() >> 1;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 + i10;
            int iDigit = Character.digit(str.charAt(i11), 16);
            int iDigit2 = Character.digit(str.charAt(i11 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                C16412h0.m82600a("input is not hexadecimal");
                return null;
            }
            bArr[i10] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }
}
