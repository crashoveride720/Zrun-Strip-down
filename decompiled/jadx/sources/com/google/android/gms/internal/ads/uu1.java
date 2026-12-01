package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class uu1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58113a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58114b;

    public uu1(mu1 mu1Var, bi5 bi5Var, bi5 bi5Var2) {
        this.f58113a = bi5Var;
        this.f58114b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static uu1 m56718a(mu1 mu1Var, bi5 bi5Var, bi5 bi5Var2) {
        return new uu1(mu1Var, bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ym1(((ay1) this.f58113a).mo45900p(), (Executor) this.f58114b.mo45900p());
    }
}
