package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tm5 implements uy5, ev5 {

    /* JADX INFO: renamed from: a */
    public final vm5 f57084a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ym5 f57085b;

    public tm5(ym5 ym5Var, vm5 vm5Var) {
        Objects.requireNonNull(ym5Var);
        this.f57085b = ym5Var;
        this.f57084a = vm5Var;
    }

    /* JADX INFO: renamed from: B */
    public final Pair m56192B(int i10, iy5 iy5Var) {
        iy5 iy5VarM50981a;
        iy5 iy5Var2 = null;
        if (iy5Var != null) {
            vm5 vm5Var = this.f57084a;
            int i11 = 0;
            while (true) {
                List list = vm5Var.f58650c;
                if (i11 >= list.size()) {
                    iy5VarM50981a = null;
                    break;
                }
                if (((iy5) list.get(i11)).f50143d == iy5Var.f50143d) {
                    Object obj = iy5Var.f50140a;
                    Object obj2 = vm5Var.f58649b;
                    int i12 = gn5.f48426k;
                    iy5VarM50981a = iy5Var.m50981a(Pair.create(obj2, obj));
                    break;
                }
                i11++;
            }
            if (iy5VarM50981a == null) {
                return null;
            }
            iy5Var2 = iy5VarM50981a;
        }
        return Pair.create(Integer.valueOf(this.f57084a.f58651d), iy5Var2);
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: Z */
    public final void mo46452Z(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var, final IOException iOException, final boolean z10) {
        final Pair pairM56192B = m56192B(0, iy5Var);
        if (pairM56192B != null) {
            ym5 ym5Var = this.f57085b;
            ym5Var.m58302k().mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.qm5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM56192B;
                    this.f55054a.f57085b.m58301j().mo46452Z(((Integer) pair.first).intValue(), (iy5) pair.second, zx5Var, ey5Var, iOException, z10);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: e */
    public final void mo46461e(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var) {
        final Pair pairM56192B = m56192B(0, iy5Var);
        if (pairM56192B != null) {
            ym5 ym5Var = this.f57085b;
            ym5Var.m58302k().mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.om5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM56192B;
                    this.f53975a.f57085b.m58301j().mo46461e(((Integer) pair.first).intValue(), (iy5) pair.second, zx5Var, ey5Var);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: h */
    public final void mo46467h(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var) {
        final Pair pairM56192B = m56192B(0, iy5Var);
        if (pairM56192B != null) {
            ym5 ym5Var = this.f57085b;
            ym5Var.m58302k().mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.pm5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM56192B;
                    this.f54557a.f57085b.m58301j().mo46467h(((Integer) pair.first).intValue(), (iy5) pair.second, zx5Var, ey5Var);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: w */
    public final void mo46487w(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var, final int i11) {
        final Pair pairM56192B = m56192B(0, iy5Var);
        if (pairM56192B != null) {
            ym5 ym5Var = this.f57085b;
            ym5Var.m58302k().mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.sm5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM56192B;
                    this.f56510a.f57085b.m58301j().mo46487w(((Integer) pair.first).intValue(), (iy5) pair.second, zx5Var, ey5Var, i11);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: x */
    public final void mo46488x(int i10, iy5 iy5Var, final ey5 ey5Var) {
        final Pair pairM56192B = m56192B(0, iy5Var);
        if (pairM56192B != null) {
            ym5 ym5Var = this.f57085b;
            ym5Var.m58302k().mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.rm5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairM56192B;
                    this.f55701a.f57085b.m58301j().mo46488x(((Integer) pair.first).intValue(), (iy5) pair.second, ey5Var);
                }
            });
        }
    }
}
