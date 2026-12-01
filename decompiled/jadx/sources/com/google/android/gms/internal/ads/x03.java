package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class x03 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59459a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59460b;

    /* JADX INFO: renamed from: c */
    public final bi5 f59461c;

    /* JADX INFO: renamed from: d */
    public final bi5 f59462d;

    /* JADX INFO: renamed from: e */
    public final bi5 f59463e;

    /* JADX INFO: renamed from: f */
    public final bi5 f59464f;

    public x03(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f59459a = bi5Var;
        this.f59460b = bi5Var2;
        this.f59461c = bi5Var3;
        this.f59462d = bi5Var4;
        this.f59463e = bi5Var5;
        this.f59464f = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static x03 m57669a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new x03(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new w03((Context) this.f59459a.mo45900p(), (Executor) this.f59460b.mo45900p(), (ly0) this.f59461c.mo45900p(), ((q23) this.f59462d).mo45900p(), (u03) this.f59463e.mo45900p(), new s53(), ((lz0) this.f59464f).m52554a());
    }
}
