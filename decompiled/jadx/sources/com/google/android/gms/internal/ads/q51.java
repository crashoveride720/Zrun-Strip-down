package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class q51 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54816a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54817b;

    /* JADX INFO: renamed from: c */
    public final bi5 f54818c;

    /* JADX INFO: renamed from: d */
    public final bi5 f54819d;

    /* JADX INFO: renamed from: e */
    public final bi5 f54820e;

    public q51(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f54816a = bi5Var;
        this.f54817b = bi5Var2;
        this.f54818c = bi5Var3;
        this.f54819d = bi5Var4;
        this.f54820e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static q51 m54593a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new q51(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new p51((zf0) this.f54816a.mo45900p(), (l51) this.f54817b.mo45900p(), (Executor) this.f54818c.mo45900p(), (k51) this.f54819d.mo45900p(), (InterfaceC18466e) this.f54820e.mo45900p());
    }
}
