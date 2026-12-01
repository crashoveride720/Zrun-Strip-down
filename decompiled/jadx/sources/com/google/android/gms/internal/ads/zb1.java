package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class zb1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60976a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60977b;

    public zb1(bi5 bi5Var, bi5 bi5Var2) {
        this.f60976a = bi5Var;
        this.f60977b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static zb1 m58611a(bi5 bi5Var, bi5 bi5Var2) {
        return new zb1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ym1((mj1) this.f60976a.mo45900p(), (Executor) this.f60977b.mo45900p());
    }
}
