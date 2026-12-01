package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class p82 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54277a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54278b;

    /* JADX INFO: renamed from: c */
    public final bi5 f54279c;

    /* JADX INFO: renamed from: d */
    public final bi5 f54280d;

    /* JADX INFO: renamed from: e */
    public final bi5 f54281e;

    /* JADX INFO: renamed from: f */
    public final bi5 f54282f;

    public p82(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f54277a = bi5Var;
        this.f54278b = bi5Var2;
        this.f54279c = bi5Var3;
        this.f54280d = bi5Var5;
        this.f54281e = bi5Var6;
        this.f54282f = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static p82 m54142a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new p82(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new o82(((uy0) this.f54277a).m56801a(), ((he1) this.f54278b).m50317a(), ((p72) this.f54279c).mo45900p(), x83.m57770b(), (ScheduledExecutorService) this.f54280d.mo45900p(), (mc2) this.f54281e.mo45900p(), (hb3) this.f54282f.mo45900p());
    }
}
