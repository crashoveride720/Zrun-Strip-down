package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class rq3 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final long f55756a;

    /* JADX INFO: renamed from: b */
    public final long f55757b;

    /* JADX INFO: renamed from: c */
    public final long f55758c;

    public rq3(long j10, long j11, long j12) {
        this.f55756a = j10;
        this.f55757b = j11;
        this.f55758c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq3)) {
            return false;
        }
        rq3 rq3Var = (rq3) obj;
        return this.f55756a == rq3Var.f55756a && this.f55757b == rq3Var.f55757b && this.f55758c == rq3Var.f55758c;
    }

    public final int hashCode() {
        return ((((Long.hashCode(this.f55756a) + 527) * 31) + Long.hashCode(this.f55757b)) * 31) + Long.hashCode(this.f55758c);
    }

    public final String toString() {
        long j10 = this.f55756a;
        int length = String.valueOf(j10).length();
        long j11 = this.f55757b;
        int length2 = String.valueOf(j11).length();
        long j12 = this.f55758c;
        StringBuilder sb2 = new StringBuilder(length + 48 + length2 + 12 + String.valueOf(j12).length());
        sb2.append("Mp4Timestamp: creation time=");
        sb2.append(j10);
        sb2.append(", modification time=");
        sb2.append(j11);
        sb2.append(", timescale=");
        sb2.append(j12);
        return sb2.toString();
    }
}
