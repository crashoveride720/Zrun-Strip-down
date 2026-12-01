package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class fw2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f47773a;

    /* JADX INFO: renamed from: b */
    public final bi5 f47774b;

    /* JADX INFO: renamed from: c */
    public final bi5 f47775c;

    /* JADX INFO: renamed from: d */
    public final bi5 f47776d;

    /* JADX INFO: renamed from: e */
    public final bi5 f47777e;

    /* JADX INFO: renamed from: f */
    public final bi5 f47778f;

    /* JADX INFO: renamed from: g */
    public final bi5 f47779g;

    /* JADX INFO: renamed from: h */
    public final bi5 f47780h;

    public fw2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8, bi5 bi5Var9) {
        this.f47773a = bi5Var2;
        this.f47774b = bi5Var3;
        this.f47775c = bi5Var4;
        this.f47776d = bi5Var5;
        this.f47777e = bi5Var6;
        this.f47778f = bi5Var7;
        this.f47779g = bi5Var8;
        this.f47780h = bi5Var9;
    }

    /* JADX INFO: renamed from: a */
    public static fw2 m49471a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8, bi5 bi5Var9) {
        return new fw2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7, bi5Var8, bi5Var9);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new dw2(x83.m57770b(), (ScheduledExecutorService) this.f47773a.mo45900p(), (String) this.f47774b.mo45900p(), (ol2) this.f47775c.mo45900p(), (Context) this.f47776d.mo45900p(), ((he1) this.f47777e).m50317a(), (jl2) this.f47778f.mo45900p(), (xz1) this.f47779g.mo45900p(), (z42) this.f47780h.mo45900p());
    }
}
