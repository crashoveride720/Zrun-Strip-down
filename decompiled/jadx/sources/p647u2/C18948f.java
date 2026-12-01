package p647u2;

import ng.C16477h;
import p567q2.C17593z;

/* JADX INFO: renamed from: u2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C18948f implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final long f96219a;

    /* JADX INFO: renamed from: b */
    public final long f96220b;

    /* JADX INFO: renamed from: c */
    public final long f96221c;

    public C18948f(long j10, long j11, long j12) {
        this.f96219a = j10;
        this.f96220b = j11;
        this.f96221c = j12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18948f)) {
            return false;
        }
        C18948f c18948f = (C18948f) obj;
        return this.f96219a == c18948f.f96219a && this.f96220b == c18948f.f96220b && this.f96221c == c18948f.f96221c;
    }

    public int hashCode() {
        return ((((527 + C16477h.m82799c(this.f96219a)) * 31) + C16477h.m82799c(this.f96220b)) * 31) + C16477h.m82799c(this.f96221c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f96219a + ", modification time=" + this.f96220b + ", timescale=" + this.f96221c;
    }
}
