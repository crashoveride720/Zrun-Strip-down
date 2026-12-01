package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class km5 {

    /* JADX INFO: renamed from: a */
    public final iy5 f51484a;

    /* JADX INFO: renamed from: b */
    public final long f51485b;

    /* JADX INFO: renamed from: c */
    public final long f51486c;

    /* JADX INFO: renamed from: d */
    public final long f51487d;

    /* JADX INFO: renamed from: e */
    public final long f51488e;

    /* JADX INFO: renamed from: f */
    public final boolean f51489f;

    /* JADX INFO: renamed from: g */
    public final boolean f51490g;

    /* JADX INFO: renamed from: h */
    public final boolean f51491h;

    /* JADX INFO: renamed from: i */
    public final boolean f51492i;

    public km5(iy5 iy5Var, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        g64.m49630a(!z13 || z11);
        if (z12 && !z11) {
            z14 = false;
        }
        g64.m49630a(z14);
        this.f51484a = iy5Var;
        this.f51485b = j10;
        this.f51486c = j11;
        this.f51487d = j12;
        this.f51488e = j13;
        this.f51489f = false;
        this.f51490g = z11;
        this.f51491h = z12;
        this.f51492i = z13;
    }

    /* JADX INFO: renamed from: a */
    public final km5 m51864a(long j10, long j11) {
        return (j10 == this.f51485b && j11 == this.f51486c) ? this : new km5(this.f51484a, j10, j11, this.f51487d, this.f51488e, false, this.f51490g, this.f51491h, this.f51492i);
    }

    /* JADX INFO: renamed from: b */
    public final km5 m51865b(long j10) {
        return j10 == this.f51487d ? this : new km5(this.f51484a, this.f51485b, this.f51486c, j10, this.f51488e, false, this.f51490g, this.f51491h, this.f51492i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && km5.class == obj.getClass()) {
            km5 km5Var = (km5) obj;
            if (this.f51485b == km5Var.f51485b && this.f51487d == km5Var.f51487d && this.f51488e == km5Var.f51488e && this.f51490g == km5Var.f51490g && this.f51491h == km5Var.f51491h && this.f51492i == km5Var.f51492i && Objects.equals(this.f51484a, km5Var.f51484a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f51484a.hashCode() + 527;
        long j10 = this.f51488e;
        return (((((((((((iHashCode * 31) + ((int) this.f51485b)) * 31) + ((int) this.f51487d)) * 31) + ((int) j10)) * 961) + (this.f51490g ? 1 : 0)) * 31) + (this.f51491h ? 1 : 0)) * 31) + (this.f51492i ? 1 : 0);
    }
}
