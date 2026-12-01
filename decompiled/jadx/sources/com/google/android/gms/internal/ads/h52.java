package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h52 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49107a;

    public h52(bi5 bi5Var, bi5 bi5Var2) {
        this.f49107a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static h52 m50178a(bi5 bi5Var, bi5 bi5Var2) {
        return new h52(bi5Var, bi5Var2);
    }

    /* JADX INFO: renamed from: b */
    public static ym1 m50179b(g52 g52Var, Executor executor) {
        return new ym1(g52Var, executor);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return m50179b((g52) this.f49107a.mo45900p(), x83.m57770b());
    }
}
