package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class rs3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f55783a;

    /* JADX INFO: renamed from: b */
    public final bi5 f55784b;

    /* JADX INFO: renamed from: c */
    public final bi5 f55785c;

    /* JADX INFO: renamed from: d */
    public final bi5 f55786d;

    /* JADX INFO: renamed from: e */
    public final bi5 f55787e;

    public rs3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f55783a = bi5Var;
        this.f55784b = bi5Var2;
        this.f55785c = bi5Var3;
        this.f55786d = bi5Var4;
        this.f55787e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static rs3 m55295a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new rs3(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        np3 np3Var = (np3) this.f55783a.mo45900p();
        bi5 bi5Var = this.f55785c;
        return new qs3(np3Var, (ms3) this.f55784b.mo45900p(), (gs3) bi5Var.mo45900p(), (ExecutorService) this.f55786d.mo45900p(), (a34) this.f55787e.mo45900p());
    }
}
