package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public final class q54 extends p54 {

    /* JADX INFO: renamed from: a */
    public final char f54825a;

    public q54(char c10) {
        this.f54825a = c10;
    }

    @Override // com.google.android.gms.internal.ads.u54
    /* JADX INFO: renamed from: b */
    public final boolean mo54594b(char c10) {
        return c10 == this.f54825a;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i10 = this.f54825a;
        for (int i11 = 0; i11 < 4; i11++) {
            cArr[5 - i11] = CHexConver.f65630a.charAt(i10 & 15);
            i10 >>= 4;
        }
        String strCopyValueOf = String.copyValueOf(cArr);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strCopyValueOf).length() + 18);
        sb2.append("CharMatcher.is('");
        sb2.append(strCopyValueOf);
        sb2.append("')");
        return sb2.toString();
    }
}
