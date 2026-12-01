package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gm */
/* JADX INFO: loaded from: classes4.dex */
public final class C9011gm {

    /* JADX INFO: renamed from: a */
    public final er5 f48412a = new er5();

    static {
        er5 er5Var = new er5();
        er5Var.m48823b(16, 17, 18, 21, 22, 23, 28, 30);
        er5Var.m48824c();
        er5 er5Var2 = new er5();
        er5Var2.m48823b(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32);
        er5Var2.m48824c();
    }

    /* JADX INFO: renamed from: a */
    public final C9011gm m49779a(int i10) {
        this.f48412a.m48822a(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C9011gm m49780b(int i10, boolean z10) {
        if (z10) {
            this.f48412a.m48822a(i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C9011gm m49781c(int... iArr) {
        this.f48412a.m48823b(iArr);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final C9011gm m49782d(C9049hn c9049hn) {
        fs5 fs5VarM50396a = c9049hn.m50396a();
        for (int i10 = 0; i10 < fs5VarM50396a.m49444b(); i10++) {
            this.f48412a.m48822a(fs5VarM50396a.m49445c(i10));
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C9049hn m49783e() {
        return new C9049hn(this.f48412a.m48824c(), null);
    }
}
