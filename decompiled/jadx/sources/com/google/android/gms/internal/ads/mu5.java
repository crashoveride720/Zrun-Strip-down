package com.google.android.gms.internal.ads;

import com.p259uc.crashsdk.export.CrashStatKey;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class mu5 implements bu5 {
    public mu5(lu5 lu5Var) {
    }

    /* JADX INFO: renamed from: a */
    public static final int m53149a(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16;
        if (i12 == 0) {
            return fd4.m49195a(((((long) i14) * 500000) * ((long) i13)) / 1000000);
        }
        if (i12 == 1) {
            return fd4.m49195a((((long) m53150b(i11)) * 50000000) / 1000000);
        }
        if (i11 == 5) {
            i16 = 500000;
        } else if (i11 == 8) {
            i16 = CrashStatKey.STATS_REPORT_FINISHED;
            i11 = 8;
        } else {
            i16 = 250000;
        }
        return fd4.m49195a((((long) i16) * ((long) (i15 != -1 ? xc4.m57814b(i15, 8, RoundingMode.CEILING) : m53150b(i11)))) / 1000000);
    }

    /* JADX INFO: renamed from: b */
    public static int m53150b(int i10) {
        int iM49067f = C8957f6.m49067f(i10);
        g64.m49637h(iM49067f != -2147483647);
        return iM49067f;
    }
}
