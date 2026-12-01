package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class gb1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f48250a;

    public gb1(bi5 bi5Var, bi5 bi5Var2) {
        this.f48250a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static gb1 m49670a(bi5 bi5Var, bi5 bi5Var2) {
        return new gb1(bi5Var, bi5Var2);
    }

    /* JADX INFO: renamed from: b */
    public static ym1 m49671b(e51 e51Var, Executor executor) {
        return new ym1(e51Var, executor);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return m49671b((e51) this.f48250a.mo45900p(), x83.m57770b());
    }
}
