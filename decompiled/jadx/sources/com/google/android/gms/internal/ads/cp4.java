package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class cp4 {
    /* JADX INFO: renamed from: a */
    public static byte[] m47881a(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        C16412h0.m82600a("n must not be negative");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m47882b(BigInteger bigInteger, int i10) throws GeneralSecurityException {
        if (bigInteger.signum() == -1) {
            C16412h0.m82600a("integer must be nonnegative");
            return null;
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i10) {
            return byteArray;
        }
        int i11 = i10 + 1;
        if (length > i11) {
            C3558d.m15416a("integer too large");
            return null;
        }
        if (length != i11) {
            byte[] bArr = new byte[i10];
            System.arraycopy(byteArray, 0, bArr, i10 - length, length);
            return bArr;
        }
        if (byteArray[0] == 0) {
            return Arrays.copyOfRange(byteArray, 1, length);
        }
        C3558d.m15416a("integer too large");
        return null;
    }
}
