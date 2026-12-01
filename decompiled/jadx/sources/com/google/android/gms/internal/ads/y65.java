package com.google.android.gms.internal.ads;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class y65 {
    /* JADX INFO: renamed from: a */
    public static BigDecimal m58150a(String str) throws NumberFormatException {
        m58152c(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(String.valueOf(str)));
    }

    /* JADX INFO: renamed from: b */
    public static BigInteger m58151b(String str) throws NumberFormatException {
        m58152c(str);
        return new BigInteger(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m58152c(String str) {
        if (str.length() <= 10000) {
            return;
        }
        String strSubstring = str.substring(0, 30);
        StringBuilder sb2 = new StringBuilder(strSubstring.length() + 28);
        sb2.append("Number string too large: ");
        sb2.append(strSubstring);
        sb2.append("...");
        throw new NumberFormatException(sb2.toString());
    }
}
