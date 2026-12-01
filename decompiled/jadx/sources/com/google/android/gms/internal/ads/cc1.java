package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class cc1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45250a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45251b;

    public cc1(bi5 bi5Var, bi5 bi5Var2) {
        this.f45250a = bi5Var;
        this.f45251b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static cc1 m47731a(bi5 bi5Var, bi5 bi5Var2) {
        return new cc1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ym1((mj1) this.f45250a.mo45900p(), (Executor) this.f45251b.mo45900p());
    }
}
