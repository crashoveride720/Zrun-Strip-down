package com.google.android.gms.internal.ads;

import android.util.Base64;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9536uq {
    /* JADX INFO: renamed from: a */
    public static String m56671a(byte[] bArr, boolean z10) {
        return Base64.encodeToString(bArr, true != z10 ? 2 : 11);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m56672b(String str, boolean z10) throws IllegalArgumentException {
        byte[] bArrDecode = Base64.decode(str, 2);
        if (bArrDecode.length != 0 || str.length() <= 0) {
            return bArrDecode;
        }
        C16412h0.m82600a("Unable to decode ".concat(str));
        return null;
    }
}
