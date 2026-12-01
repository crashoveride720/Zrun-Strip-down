package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9342pi implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final C9229mi f54502a;

    /* JADX INFO: renamed from: b */
    public final int f54503b;

    /* JADX INFO: renamed from: c */
    public final long f54504c;

    /* JADX INFO: renamed from: d */
    public final long f54505d;

    /* JADX INFO: renamed from: e */
    public final long f54506e;

    public C9342pi(C9229mi c9229mi, int i10, long j10, long j11) {
        this.f54502a = c9229mi;
        this.f54503b = i10;
        this.f54504c = j10;
        long j12 = (j11 - j10) / ((long) c9229mi.f52625d);
        this.f54505d = j12;
        this.f54506e = m54284c(j12);
    }

    /* JADX INFO: renamed from: c */
    private final long m54284c(long j10) {
        return m93.m52702W(j10 * ((long) this.f54503b), 1000000L, this.f54502a.f52624c, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        long j11 = this.f54503b;
        C9229mi c9229mi = this.f54502a;
        long j12 = (((long) c9229mi.f52624c) * j10) / (j11 * 1000000);
        String str = m93.f52494a;
        long j13 = this.f54505d - 1;
        long jMax = Math.max(0L, Math.min(j12, j13));
        long j14 = c9229mi.f52625d;
        long jM54284c = m54284c(jMax);
        long j15 = this.f54504c;
        C8958f7 c8958f7 = new C8958f7(jM54284c, (jMax * j14) + j15);
        if (jM54284c >= j10 || jMax == j13) {
            return new C8846c7(c8958f7, c8958f7);
        }
        long j16 = jMax + 1;
        return new C8846c7(c8958f7, new C8958f7(m54284c(j16), j15 + (j14 * j16)));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f54506e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
