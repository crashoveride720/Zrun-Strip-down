package com.google.android.gms.internal.ads;

import com.baidu.p057b.p058a.C3531m;
import java.math.RoundingMode;
import p490n6.C16412h0;
import p643tp.C18913a;

/* JADX INFO: loaded from: classes4.dex */
public final class xc4 {
    /* JADX INFO: renamed from: a */
    public static int m57813a(int i10, RoundingMode roundingMode) {
        if (i10 <= 0) {
            C16412h0.m82600a("x (0) must be > 0");
            return 0;
        }
        switch (wc4.f59023a[roundingMode.ordinal()]) {
            case 1:
                ad4.m46202b(((i10 + (-1)) & i10) == 0);
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i10 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10);
                return (31 - iNumberOfLeadingZeros) + ((((-1257966797) >>> iNumberOfLeadingZeros) - i10) >>> 31);
            default:
                C3531m.m15300a();
                return 0;
        }
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    /* JADX INFO: renamed from: b */
    public static int m57814b(int i10, int i11, RoundingMode roundingMode) {
        roundingMode.getClass();
        if (i11 == 0) {
            C18913a.m91905a("/ by zero");
            return 0;
        }
        int i12 = i10 / i11;
        int i13 = i10 - (i11 * i12);
        if (i13 == 0) {
            return i12;
        }
        int i14 = ((i10 ^ i11) >> 31) | 1;
        switch (wc4.f59023a[roundingMode.ordinal()]) {
            case 1:
                ad4.m46202b(false);
                return i12;
            case 2:
                return i12;
            case 3:
                if (i14 >= 0) {
                    return i12;
                }
                break;
            case 4:
                break;
            case 5:
                if (i14 <= 0) {
                    return i12;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i13);
                int iAbs2 = iAbs - (Math.abs(i11) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if ((i12 & 1 & (roundingMode != RoundingMode.HALF_EVEN ? 0 : 1)) == 0) {
                            return i12;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i12;
                }
            default:
                C3531m.m15300a();
                return 0;
        }
        return i12 + i14;
    }
}
