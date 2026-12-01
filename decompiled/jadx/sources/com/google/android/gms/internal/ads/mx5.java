package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class mx5 implements uy5, ev5 {

    /* JADX INFO: renamed from: a */
    public final Object f52915a;

    /* JADX INFO: renamed from: b */
    public ty5 f52916b;

    /* JADX INFO: renamed from: c */
    public dv5 f52917c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ px5 f52918d;

    public mx5(px5 px5Var, Object obj) {
        Objects.requireNonNull(px5Var);
        this.f52918d = px5Var;
        this.f52916b = px5Var.m50960u(null);
        this.f52917c = px5Var.m50962w(null);
        this.f52915a = obj;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m53180B(int i10, iy5 iy5Var) {
        iy5 iy5VarMo46742F;
        if (iy5Var != null) {
            iy5VarMo46742F = this.f52918d.mo46742F(this.f52915a, iy5Var);
            if (iy5VarMo46742F == null) {
                return false;
            }
        } else {
            iy5VarMo46742F = null;
        }
        px5 px5Var = this.f52918d;
        px5Var.mo54071E(this.f52915a, 0);
        ty5 ty5Var = this.f52916b;
        int i11 = ty5Var.f57462a;
        if (!Objects.equals(ty5Var.f57463b, iy5VarMo46742F)) {
            this.f52916b = px5Var.m50961v(0, iy5VarMo46742F);
        }
        dv5 dv5Var = this.f52917c;
        int i12 = dv5Var.f46226a;
        if (Objects.equals(dv5Var.f46227b, iy5VarMo46742F)) {
            return true;
        }
        this.f52917c = px5Var.m50963x(0, iy5VarMo46742F);
        return true;
    }

    /* JADX INFO: renamed from: C */
    public final ey5 m53181C(ey5 ey5Var, iy5 iy5Var) {
        px5 px5Var = this.f52918d;
        Object obj = this.f52915a;
        px5Var.mo54072G(obj, ey5Var.f47239c, iy5Var);
        px5Var.mo54072G(obj, ey5Var.f47240d, iy5Var);
        return ey5Var;
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: Z */
    public final void mo46452Z(int i10, iy5 iy5Var, zx5 zx5Var, ey5 ey5Var, IOException iOException, boolean z10) {
        if (m53180B(0, iy5Var)) {
            ty5 ty5Var = this.f52916b;
            m53181C(ey5Var, iy5Var);
            ty5Var.m56371g(zx5Var, ey5Var, iOException, z10);
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: e */
    public final void mo46461e(int i10, iy5 iy5Var, zx5 zx5Var, ey5 ey5Var) {
        if (m53180B(0, iy5Var)) {
            ty5 ty5Var = this.f52916b;
            m53181C(ey5Var, iy5Var);
            ty5Var.m56369e(zx5Var, ey5Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: h */
    public final void mo46467h(int i10, iy5 iy5Var, zx5 zx5Var, ey5 ey5Var) {
        if (m53180B(0, iy5Var)) {
            ty5 ty5Var = this.f52916b;
            m53181C(ey5Var, iy5Var);
            ty5Var.m56370f(zx5Var, ey5Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: w */
    public final void mo46487w(int i10, iy5 iy5Var, zx5 zx5Var, ey5 ey5Var, int i11) {
        if (m53180B(0, iy5Var)) {
            ty5 ty5Var = this.f52916b;
            m53181C(ey5Var, iy5Var);
            ty5Var.m56368d(zx5Var, ey5Var, i11);
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: x */
    public final void mo46488x(int i10, iy5 iy5Var, ey5 ey5Var) {
        if (m53180B(0, iy5Var)) {
            ty5 ty5Var = this.f52916b;
            m53181C(ey5Var, iy5Var);
            ty5Var.m56372h(ey5Var);
        }
    }
}
