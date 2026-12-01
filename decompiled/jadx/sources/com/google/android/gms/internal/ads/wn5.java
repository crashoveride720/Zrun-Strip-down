package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public final class wn5 {

    /* JADX INFO: renamed from: a */
    public final fs5 f59188a;

    /* JADX INFO: renamed from: b */
    public final SparseArray f59189b;

    public wn5(fs5 fs5Var, SparseArray sparseArray) {
        this.f59188a = fs5Var;
        SparseArray sparseArray2 = new SparseArray(fs5Var.m49444b());
        for (int i10 = 0; i10 < fs5Var.m49444b(); i10++) {
            int iM49445c = fs5Var.m49445c(i10);
            vn5 vn5Var = (vn5) sparseArray.get(iM49445c);
            vn5Var.getClass();
            sparseArray2.append(iM49445c, vn5Var);
        }
        this.f59189b = sparseArray2;
    }

    /* JADX INFO: renamed from: a */
    public final vn5 m57489a(int i10) {
        vn5 vn5Var = (vn5) this.f59189b.get(i10);
        vn5Var.getClass();
        return vn5Var;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m57490b(int i10) {
        return this.f59188a.m49443a(i10);
    }

    /* JADX INFO: renamed from: c */
    public final int m57491c() {
        return this.f59188a.m49444b();
    }

    /* JADX INFO: renamed from: d */
    public final int m57492d(int i10) {
        return this.f59188a.m49445c(i10);
    }
}
