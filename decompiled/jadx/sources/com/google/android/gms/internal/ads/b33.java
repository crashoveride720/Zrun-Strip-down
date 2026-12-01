package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b33 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f43335a;

    /* JADX INFO: renamed from: b */
    public final bi5 f43336b;

    /* JADX INFO: renamed from: c */
    public final bi5 f43337c;

    /* JADX INFO: renamed from: d */
    public final bi5 f43338d;

    /* JADX INFO: renamed from: e */
    public final bi5 f43339e;

    public b33(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        this.f43335a = bi5Var;
        this.f43336b = bi5Var2;
        this.f43337c = bi5Var3;
        this.f43338d = bi5Var4;
        this.f43339e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static b33 m46810a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        return new b33(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new a33((Context) this.f43335a.mo45900p(), (Executor) this.f43336b.mo45900p(), (ly0) this.f43337c.mo45900p(), (vm2) this.f43338d.mo45900p(), (c43) this.f43339e.mo45900p(), new s53());
    }
}
