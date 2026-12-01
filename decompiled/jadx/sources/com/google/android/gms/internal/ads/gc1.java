package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class gc1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f48262a;

    /* JADX INFO: renamed from: b */
    public final bi5 f48263b;

    public gc1(bi5 bi5Var, bi5 bi5Var2) {
        this.f48262a = bi5Var;
        this.f48263b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static gc1 m49689a(bi5 bi5Var, bi5 bi5Var2) {
        return new gc1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ym1((mj1) this.f48262a.mo45900p(), (Executor) this.f48263b.mo45900p());
    }
}
