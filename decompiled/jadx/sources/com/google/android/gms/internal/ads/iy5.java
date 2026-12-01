package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class iy5 {

    /* JADX INFO: renamed from: a */
    public final Object f50140a;

    /* JADX INFO: renamed from: b */
    public final int f50141b;

    /* JADX INFO: renamed from: c */
    public final int f50142c;

    /* JADX INFO: renamed from: d */
    public final long f50143d;

    /* JADX INFO: renamed from: e */
    public final int f50144e;

    public iy5(Object obj, int i10, int i11, long j10, int i12) {
        this.f50140a = obj;
        this.f50141b = i10;
        this.f50142c = i11;
        this.f50143d = j10;
        this.f50144e = i12;
    }

    /* JADX INFO: renamed from: a */
    public final iy5 m50981a(Object obj) {
        return this.f50140a.equals(obj) ? this : new iy5(obj, this.f50141b, this.f50142c, this.f50143d, this.f50144e);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m50982b() {
        return this.f50141b != -1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m50983c(iy5 iy5Var) {
        if (iy5Var == null) {
            return false;
        }
        if (this == iy5Var) {
            return true;
        }
        return this.f50140a.equals(iy5Var.f50140a) && this.f50141b == iy5Var.f50141b && this.f50142c == iy5Var.f50142c && this.f50143d == iy5Var.f50143d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy5)) {
            return false;
        }
        iy5 iy5Var = (iy5) obj;
        return m50983c(iy5Var) && this.f50144e == iy5Var.f50144e;
    }

    public final int hashCode() {
        return ((((((((this.f50140a.hashCode() + 527) * 31) + this.f50141b) * 31) + this.f50142c) * 31) + ((int) this.f50143d)) * 31) + this.f50144e;
    }

    public iy5(Object obj, int i10, int i11, long j10) {
        this(obj, i10, i11, j10, -1);
    }

    public iy5(Object obj, long j10) {
        this(obj, -1, -1, j10, -1);
    }

    public iy5(Object obj, long j10, int i10) {
        this(obj, -1, -1, j10, i10);
    }
}
