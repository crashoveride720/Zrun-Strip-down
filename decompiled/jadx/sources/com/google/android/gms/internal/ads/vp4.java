package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.StringReader;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class vp4 {
    /* JADX INFO: renamed from: a */
    public static boolean m57138a(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 != length) {
            char cCharAt = str.charAt(i10);
            int i11 = i10 + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i10 = i11;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i11 == length || !Character.isLowSurrogate(str.charAt(i11))) {
                    return false;
                }
                i10 += 2;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static i65 m57139b(String str) throws IOException {
        try {
            f75 f75Var = new f75(new StringReader(str));
            f75Var.m49099c(n65.LEGACY_STRICT);
            return tp4.m56317a(f75Var);
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m57140c(Number number) {
        if (number instanceof up4) {
            return Long.parseLong(number.toString());
        }
        C16412h0.m82600a("does not contain a parsed number.");
        return 0L;
    }
}
