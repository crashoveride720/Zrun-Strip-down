package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class gf1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f48305a;

    /* JADX INFO: renamed from: b */
    public final bi5 f48306b;

    /* JADX INFO: renamed from: c */
    public final bi5 f48307c;

    public gf1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f48305a = bi5Var;
        this.f48306b = bi5Var2;
        this.f48307c = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static gf1 m49708a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new gf1(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ef1(((ff1) this.f48305a).mo45900p(), ((ei5) this.f48306b).mo45900p(), x83.m57770b(), (ScheduledExecutorService) this.f48307c.mo45900p());
    }
}
