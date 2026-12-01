package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class ns3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f53488a;

    /* JADX INFO: renamed from: b */
    public final bi5 f53489b;

    /* JADX INFO: renamed from: c */
    public final bi5 f53490c;

    /* JADX INFO: renamed from: d */
    public final bi5 f53491d;

    /* JADX INFO: renamed from: e */
    public final bi5 f53492e;

    /* JADX INFO: renamed from: f */
    public final bi5 f53493f;

    /* JADX INFO: renamed from: g */
    public final bi5 f53494g;

    public ns3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f53488a = bi5Var;
        this.f53489b = bi5Var2;
        this.f53490c = bi5Var3;
        this.f53491d = bi5Var4;
        this.f53492e = bi5Var5;
        this.f53493f = bi5Var6;
        this.f53494g = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static ns3 m53617a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new ns3(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ms3(rh5.m55123b(this.f53488a), rh5.m55123b(this.f53489b), rh5.m55123b(this.f53490c), rh5.m55123b(this.f53491d), (np3) this.f53492e.mo45900p(), (ExecutorService) this.f53493f.mo45900p(), (a34) this.f53494g.mo45900p());
    }
}
