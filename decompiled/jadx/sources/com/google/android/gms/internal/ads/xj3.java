package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class xj3 {

    /* JADX INFO: renamed from: a */
    public final String f59757a;

    public xj3(int i10, int i11, String str) {
        this.f59757a = str;
    }

    /* JADX INFO: renamed from: a */
    public static xj3 m57872a(rq2 rq2Var) {
        String str;
        rq2Var.m55241J(2);
        int iM55249R = rq2Var.m55249R();
        int i10 = iM55249R >> 1;
        int i11 = iM55249R & 1;
        int iM55249R2 = rq2Var.m55249R() >> 3;
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        int i12 = iM55249R2 | (i11 << 5);
        String str2 = i10 < 10 ? ".0" : ".";
        int length = str2.length() + 4;
        int length2 = String.valueOf(i10).length();
        int length3 = String.valueOf(i12).length();
        String str3 = i12 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(length + length2 + str3.length() + length3);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(i10);
        sb2.append(str3);
        sb2.append(i12);
        return new xj3(i10, i12, sb2.toString());
    }
}
