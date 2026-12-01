package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class p04 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54156a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54157b;

    /* JADX INFO: renamed from: c */
    public final bi5 f54158c;

    public p04(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f54156a = bi5Var;
        this.f54157b = bi5Var2;
        this.f54158c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static p04 m54070a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new p04(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new o04((ey3) this.f54156a.mo45900p(), (ExecutorService) this.f54157b.mo45900p(), (a34) this.f54158c.mo45900p());
    }
}
