package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9637xf {
    /* JADX INFO: renamed from: a */
    public static long m57820a(String str) {
        String str2 = m93.f52494a;
        String[] strArrSplit = str.split("\\.", 2);
        long j10 = 0;
        for (String str3 : strArrSplit[0].split(SystemInfoUtil.COLON, -1)) {
            j10 = (j10 * 60) + Long.parseLong(str3);
        }
        long j11 = j10 * 1000;
        if (strArrSplit.length == 2) {
            String strTrim = strArrSplit[1].trim();
            if (strTrim.length() != 3) {
                C16412h0.m82600a("Expected 3 decimal places, got: ".concat(strTrim));
                return 0L;
            }
            j11 += Long.parseLong(strTrim);
        }
        return j11 * 1000;
    }

    /* JADX INFO: renamed from: b */
    public static float m57821b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }
}
