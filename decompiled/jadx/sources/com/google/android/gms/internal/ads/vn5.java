package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class vn5 {

    /* JADX INFO: renamed from: a */
    public final long f58658a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9653xv f58659b;

    /* JADX INFO: renamed from: c */
    public final int f58660c;

    /* JADX INFO: renamed from: d */
    public final iy5 f58661d;

    /* JADX INFO: renamed from: e */
    public final long f58662e;

    /* JADX INFO: renamed from: f */
    public final AbstractC9653xv f58663f;

    /* JADX INFO: renamed from: g */
    public final int f58664g;

    /* JADX INFO: renamed from: h */
    public final iy5 f58665h;

    /* JADX INFO: renamed from: i */
    public final long f58666i;

    /* JADX INFO: renamed from: j */
    public final long f58667j;

    public vn5(long j10, AbstractC9653xv abstractC9653xv, int i10, iy5 iy5Var, long j11, AbstractC9653xv abstractC9653xv2, int i11, iy5 iy5Var2, long j12, long j13) {
        this.f58658a = j10;
        this.f58659b = abstractC9653xv;
        this.f58660c = i10;
        this.f58661d = iy5Var;
        this.f58662e = j11;
        this.f58663f = abstractC9653xv2;
        this.f58664g = i11;
        this.f58665h = iy5Var2;
        this.f58666i = j12;
        this.f58667j = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vn5.class == obj.getClass()) {
            vn5 vn5Var = (vn5) obj;
            if (this.f58658a == vn5Var.f58658a && this.f58660c == vn5Var.f58660c && this.f58662e == vn5Var.f58662e && this.f58664g == vn5Var.f58664g && this.f58666i == vn5Var.f58666i && this.f58667j == vn5Var.f58667j && Objects.equals(this.f58659b, vn5Var.f58659b) && Objects.equals(this.f58661d, vn5Var.f58661d) && Objects.equals(this.f58663f, vn5Var.f58663f) && Objects.equals(this.f58665h, vn5Var.f58665h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f58658a), this.f58659b, Integer.valueOf(this.f58660c), this.f58661d, Long.valueOf(this.f58662e), this.f58663f, Integer.valueOf(this.f58664g), this.f58665h, Long.valueOf(this.f58666i), Long.valueOf(this.f58667j));
    }
}
