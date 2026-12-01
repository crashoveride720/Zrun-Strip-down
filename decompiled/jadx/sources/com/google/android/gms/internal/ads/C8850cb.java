package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cb */
/* JADX INFO: loaded from: classes4.dex */
public final class C8850cb {
    /* JADX INFO: renamed from: a */
    public static int m47707a(long j10, long j11) {
        if (j10 <= 0 || j11 <= 0) {
            return -2147483647;
        }
        long jM52702W = m93.m52702W(j10, 8000000L, j11, RoundingMode.HALF_UP);
        if (jM52702W <= 0 || jM52702W > 2147483647L) {
            return -2147483647;
        }
        return (int) jM52702W;
    }
}
