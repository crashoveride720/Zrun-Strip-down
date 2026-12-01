package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class dc1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45881a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45882b;

    public dc1(bi5 bi5Var, bi5 bi5Var2) {
        this.f45881a = bi5Var;
        this.f45882b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static dc1 m48162a(bi5 bi5Var, bi5 bi5Var2) {
        return new dc1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ym1((mj1) this.f45881a.mo45900p(), (Executor) this.f45882b.mo45900p());
    }
}
