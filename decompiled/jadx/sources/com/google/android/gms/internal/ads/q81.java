package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class q81 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54859a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54860b;

    public q81(bi5 bi5Var, bi5 bi5Var2) {
        this.f54859a = bi5Var;
        this.f54860b = bi5Var2;
    }

    /* JADX INFO: renamed from: b */
    public static q81 m54623b(bi5 bi5Var, bi5 bi5Var2) {
        return new q81(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final p81 mo45900p() {
        return new p81(((u71) this.f54859a).m56435a(), (Executor) this.f54860b.mo45900p());
    }
}
