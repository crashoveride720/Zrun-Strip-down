package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class ur3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58053a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58054b;

    /* JADX INFO: renamed from: c */
    public final bi5 f58055c;

    /* JADX INFO: renamed from: d */
    public final bi5 f58056d;

    public ur3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f58053a = bi5Var;
        this.f58054b = bi5Var2;
        this.f58055c = bi5Var3;
        this.f58056d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static ur3 m56676a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new ur3(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new tr3(rh5.m55123b(this.f58053a), rh5.m55123b(this.f58054b), (ExecutorService) this.f58055c.mo45900p(), rh5.m55123b(this.f58056d));
    }
}
