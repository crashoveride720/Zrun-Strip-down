package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public final class jm4 {
    /* JADX INFO: renamed from: a */
    public static int m51408a(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i10 >>>= 1;
            i11++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static gj4 m51409b(rq2 rq2Var, boolean z10, boolean z11) throws C8896dj {
        if (z10) {
            m51410c(3, rq2Var, false);
        }
        String strM55267k = rq2Var.m55267k((int) rq2Var.m55257a(), StandardCharsets.UTF_8);
        int length = strM55267k.length();
        long jM55257a = rq2Var.m55257a();
        String[] strArr = new String[(int) jM55257a];
        int length2 = length + 15;
        for (int i10 = 0; i10 < jM55257a; i10++) {
            String strM55267k2 = rq2Var.m55267k((int) rq2Var.m55257a(), StandardCharsets.UTF_8);
            strArr[i10] = strM55267k2;
            length2 = length2 + 4 + strM55267k2.length();
        }
        if (z11 && (rq2Var.m55249R() & 1) == 0) {
            throw C8896dj.m48237b("framing bit expected to be set", null);
        }
        return new gj4(strM55267k, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m51410c(int i10, rq2 rq2Var, boolean z10) throws C8896dj {
        if (rq2Var.m55234C() < 7) {
            if (z10) {
                return false;
            }
            int iM55234C = rq2Var.m55234C();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM55234C).length() + 18);
            sb2.append("too short header: ");
            sb2.append(iM55234C);
            throw C8896dj.m48237b(sb2.toString(), null);
        }
        if (rq2Var.m55249R() != i10) {
            if (z10) {
                return false;
            }
            throw C8896dj.m48237b("expected header type ".concat(String.valueOf(Integer.toHexString(i10))), null);
        }
        if (rq2Var.m55249R() == 118 && rq2Var.m55249R() == 111 && rq2Var.m55249R() == 114 && rq2Var.m55249R() == 98 && rq2Var.m55249R() == 105 && rq2Var.m55249R() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw C8896dj.m48237b("expected characters 'vorbis'", null);
    }
}
