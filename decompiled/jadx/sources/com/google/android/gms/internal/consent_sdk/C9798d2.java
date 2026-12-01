package com.google.android.gms.internal.consent_sdk;

import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.d2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9798d2 extends C9777c2 {
    public C9798d2(char c10) {
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i10 = 44;
        for (int i11 = 0; i11 < 4; i11++) {
            cArr[5 - i11] = CHexConver.f65630a.charAt(i10 & 15);
            i10 >>= 4;
        }
        return "CharMatcher.is('" + String.copyValueOf(cArr) + "')";
    }
}
