package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class zs3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f61266a;

    /* JADX INFO: renamed from: b */
    public final bi5 f61267b;

    /* JADX INFO: renamed from: c */
    public final bi5 f61268c;

    /* JADX INFO: renamed from: d */
    public final bi5 f61269d;

    /* JADX INFO: renamed from: e */
    public final bi5 f61270e;

    /* JADX INFO: renamed from: f */
    public final bi5 f61271f;

    /* JADX INFO: renamed from: g */
    public final bi5 f61272g;

    public zs3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f61266a = bi5Var;
        this.f61267b = bi5Var2;
        this.f61268c = bi5Var3;
        this.f61269d = bi5Var4;
        this.f61270e = bi5Var5;
        this.f61271f = bi5Var6;
        this.f61272g = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static zs3 m58791a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new zs3(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ws3((ExecutorService) this.f61266a.mo45900p(), rh5.m55123b(this.f61267b), rh5.m55123b(this.f61268c), (r14) this.f61269d.mo45900p(), rh5.m55123b(this.f61270e), this.f61271f, (np3) this.f61272g.mo45900p());
    }
}
