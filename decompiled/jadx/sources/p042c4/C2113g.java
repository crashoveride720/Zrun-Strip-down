package p042c4;

import p631t2.C18615i0;
import p631t2.C18627o0;

/* JADX INFO: renamed from: c4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2113g extends AbstractC2108b {

    /* JADX INFO: renamed from: a */
    public final long f9753a;

    /* JADX INFO: renamed from: b */
    public final long f9754b;

    public C2113g(long j10, long j11) {
        this.f9753a = j10;
        this.f9754b = j11;
    }

    /* JADX INFO: renamed from: b */
    public static C2113g m9076b(C18615i0 c18615i0, long j10, C18627o0 c18627o0) {
        long jM9077c = m9077c(c18615i0, j10);
        return new C2113g(jM9077c, c18627o0.m90226b(jM9077c));
    }

    /* JADX INFO: renamed from: c */
    public static long m9077c(C18615i0 c18615i0, long j10) {
        long jM90096L = c18615i0.m90096L();
        if ((128 & jM90096L) != 0) {
            return 8589934591L & ((((jM90096L & 1) << 32) | c18615i0.m90098N()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // p042c4.AbstractC2108b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f9753a + ", playbackPositionUs= " + this.f9754b + " }";
    }
}
