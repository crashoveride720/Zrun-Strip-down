package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cz */
/* JADX INFO: loaded from: classes3.dex */
public final class C8428cz {

    /* JADX INFO: renamed from: a */
    public final long f41084a;

    /* JADX INFO: renamed from: b */
    public final long f41085b;

    public C8428cz(long j10, long j11) {
        this.f41084a = j10;
        this.f41085b = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8428cz)) {
            return false;
        }
        C8428cz c8428cz = (C8428cz) obj;
        return this.f41084a == c8428cz.f41084a && this.f41085b == c8428cz.f41085b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f41084a) * 31) + Long.hashCode(this.f41085b);
    }

    public String toString() {
        return "LongLongPair(first=" + this.f41084a + ", second=" + this.f41085b + ")";
    }
}
