package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ls5 {

    /* JADX INFO: renamed from: a */
    public final lv5 f52170a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public final int f52171b = 0;

    /* JADX INFO: renamed from: c */
    public final bd4 f52172c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9653xv f52173d;

    /* JADX INFO: renamed from: e */
    public final iy5 f52174e;

    public /* synthetic */ ls5(ks5 ks5Var, byte[] bArr) {
        this.f52170a = ks5Var.m51945e();
        this.f52172c = ks5Var.m51946f();
        this.f52173d = ks5Var.m51947g();
        this.f52174e = ks5Var.m51948h();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls5)) {
            return false;
        }
        ls5 ls5Var = (ls5) obj;
        return this.f52170a.equals(ls5Var.f52170a) && Objects.equals(this.f52172c, ls5Var.f52172c) && this.f52173d.equals(ls5Var.f52173d) && Objects.equals(this.f52174e, ls5Var.f52174e);
    }

    public final int hashCode() {
        int iHashCode = this.f52170a.hashCode() * 961;
        bd4 bd4Var = this.f52172c;
        int iHashCode2 = ((iHashCode + (bd4Var == null ? 0 : bd4Var.hashCode())) * 31) + this.f52173d.hashCode();
        iy5 iy5Var = this.f52174e;
        return (iHashCode2 * 31) + (iy5Var != null ? iy5Var.hashCode() : 0);
    }
}
