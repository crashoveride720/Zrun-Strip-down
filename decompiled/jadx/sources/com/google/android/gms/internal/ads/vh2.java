package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class vh2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58493a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58494b;

    /* JADX INFO: renamed from: c */
    public final bi5 f58495c;

    public vh2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f58493a = bi5Var;
        this.f58494b = bi5Var2;
        this.f58495c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static vh2 m56977a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new vh2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new uh2((Context) this.f58493a.mo45900p(), (nq1) this.f58494b.mo45900p(), (Executor) this.f58495c.mo45900p());
    }
}
