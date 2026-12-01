package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ec1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46869a;

    /* JADX INFO: renamed from: b */
    public final bi5 f46870b;

    public ec1(bi5 bi5Var, bi5 bi5Var2) {
        this.f46869a = bi5Var;
        this.f46870b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ec1 m48650a(bi5 bi5Var, bi5 bi5Var2) {
        return new ec1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ym1((mj1) this.f46869a.mo45900p(), (Executor) this.f46870b.mo45900p());
    }
}
