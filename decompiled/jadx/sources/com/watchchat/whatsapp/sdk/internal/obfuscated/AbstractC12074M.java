package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaErrorCode;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.M */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12074M {
    /* JADX INFO: renamed from: a */
    public static byte[] m66460a(String str, int i10) {
        if (str == null || str.isEmpty() || str.length() > i10 || str.length() % 4 == 1) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        int length = (str.length() * 6) / 8;
        byte[] bArr = new byte[length];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < str.length(); i14++) {
            int iIndexOf = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".indexOf(str.charAt(i14));
            if (iIndexOf < 0) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                return null;
            }
            i11 = (i11 << 6) | iIndexOf;
            int i15 = i13 + 6;
            if (i15 >= 8) {
                i13 -= 2;
                bArr[i12] = (byte) (i11 >> i13);
                i11 &= (1 << i13) - 1;
                i12++;
            } else {
                i13 = i15;
            }
        }
        if (i11 == 0 && i12 == length) {
            return bArr;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
        return null;
    }
}
