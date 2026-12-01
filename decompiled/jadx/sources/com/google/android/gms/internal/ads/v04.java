package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class v04 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58271a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58272b;

    /* JADX INFO: renamed from: c */
    public final bi5 f58273c;

    /* JADX INFO: renamed from: d */
    public final bi5 f58274d;

    /* JADX INFO: renamed from: e */
    public final bi5 f58275e;

    public v04(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f58271a = bi5Var;
        this.f58272b = bi5Var2;
        this.f58273c = bi5Var3;
        this.f58274d = bi5Var4;
        this.f58275e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static v04 m56817a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new v04(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new u04((gr3) this.f58271a.mo45900p(), (gr3) this.f58272b.mo45900p(), rh5.m55123b(this.f58273c), (ExecutorService) this.f58274d.mo45900p(), (a34) this.f58275e.mo45900p());
    }
}
