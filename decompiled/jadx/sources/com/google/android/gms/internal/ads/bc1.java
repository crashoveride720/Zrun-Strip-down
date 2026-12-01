package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class bc1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44396a;

    /* JADX INFO: renamed from: b */
    public final bi5 f44397b;

    public bc1(bi5 bi5Var, bi5 bi5Var2) {
        this.f44396a = bi5Var;
        this.f44397b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static bc1 m46911a(bi5 bi5Var, bi5 bi5Var2) {
        return new bc1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ym1((mj1) this.f44396a.mo45900p(), (Executor) this.f44397b.mo45900p());
    }
}
