package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class br3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44663a;

    /* JADX INFO: renamed from: b */
    public final bi5 f44664b;

    public br3(bi5 bi5Var, bi5 bi5Var2) {
        this.f44663a = bi5Var;
        this.f44664b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static br3 m47228a(bi5 bi5Var, bi5 bi5Var2) {
        return new br3(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ar3((Executor) this.f44663a.mo45900p(), (vo3) this.f44664b.mo45900p());
    }
}
