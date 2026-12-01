package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Optional;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cm */
/* JADX INFO: loaded from: classes4.dex */
public final class C8861cm extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public C8861cm(EnumC8825bm enumC8825bm, EnumC9717zl enumC9717zl, long j10) {
        int i10 = (((((~2143124030) & 85005376) | 430547086) + ((2143124030 & 878451808) | 1894615585)) - (-2031609844)) ^ (1747844822 % 1617876982);
        Locale locale = Locale.US;
        Object[] objArr = new Object[i10];
        objArr[0] = Long.valueOf(enumC8825bm.m47064a());
        objArr[1] = Long.valueOf(enumC9717zl.m58723a());
        int i11 = (((((~1434433518) & 1229726181) | 671269892) + ((1434433518 & 1096561121) | 546312716)) - 1772679974) ^ (1830539036 % 1290127955);
        Long lValueOf = Long.valueOf(j10);
        objArr[i11] = lValueOf;
        super(String.format(locale, C9457sm.m55742a("bk3t6gFTc30="), objArr));
        Optional.of(enumC9717zl);
        Optional.of(lValueOf);
    }

    public C8861cm(EnumC8825bm enumC8825bm, Throwable th2) {
        super(String.format(Locale.US, C9457sm.m55742a("bk0="), Long.valueOf(enumC8825bm.m47064a())), th2);
        Optional.empty();
        Optional.empty();
    }
}
