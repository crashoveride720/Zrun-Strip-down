package com.google.android.gms.internal.ads;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class mq3 {
    /* JADX INFO: renamed from: a */
    public static String m53070a(byte[] bArr, boolean z10) {
        return m53072c(z10).m51258h(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m53071b(String str, boolean z10) throws IllegalArgumentException {
        byte[] bArrM51259i = m53072c(z10).m51259i(str);
        if (bArrM51259i.length != 0 || str.length() <= 0) {
            return bArrM51259i;
        }
        C16412h0.m82600a("Unable to decode ".concat(str));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static jc4 m53072c(boolean z10) {
        return z10 ? jc4.m51256k().mo50672f() : jc4.m51255j();
    }
}
