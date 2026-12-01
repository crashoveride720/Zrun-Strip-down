package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class y42 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60081a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60082b;

    /* JADX INFO: renamed from: c */
    public final bi5 f60083c;

    /* JADX INFO: renamed from: d */
    public final bi5 f60084d;

    /* JADX INFO: renamed from: e */
    public final bi5 f60085e;

    /* JADX INFO: renamed from: f */
    public final bi5 f60086f;

    /* JADX INFO: renamed from: g */
    public final bi5 f60087g;

    /* JADX INFO: renamed from: h */
    public final bi5 f60088h;

    /* JADX INFO: renamed from: i */
    public final bi5 f60089i;

    public y42(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8, bi5 bi5Var9, bi5 bi5Var10) {
        this.f60081a = bi5Var;
        this.f60082b = bi5Var2;
        this.f60083c = bi5Var3;
        this.f60084d = bi5Var5;
        this.f60085e = bi5Var6;
        this.f60086f = bi5Var7;
        this.f60087g = bi5Var8;
        this.f60088h = bi5Var9;
        this.f60089i = bi5Var10;
    }

    /* JADX INFO: renamed from: a */
    public static y42 m58125a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8, bi5 bi5Var9, bi5 bi5Var10) {
        return new y42(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7, bi5Var8, bi5Var9, bi5Var10);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new x42((Executor) this.f60081a.mo45900p(), ((uy0) this.f60082b).m56801a(), ((vy0) this.f60083c).m57196a(), x83.m57770b(), (xz1) this.f60084d.mo45900p(), (ScheduledExecutorService) this.f60085e.mo45900p(), (v22) this.f60086f.mo45900p(), ((lz0) this.f60087g).m52554a(), ((fm1) this.f60088h).mo45900p(), (kb3) this.f60089i.mo45900p());
    }
}
