package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class hj2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49307a;

    /* JADX INFO: renamed from: b */
    public final bi5 f49308b;

    /* JADX INFO: renamed from: c */
    public final bi5 f49309c;

    public hj2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f49307a = bi5Var;
        this.f49308b = bi5Var2;
        this.f49309c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static hj2 m50366a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new hj2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new gj2((Context) this.f49307a.mo45900p(), (Executor) this.f49308b.mo45900p(), (ky1) this.f49309c.mo45900p());
    }
}
