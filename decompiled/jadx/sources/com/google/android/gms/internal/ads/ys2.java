package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ys2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60492a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60493b;

    public ys2(bi5 bi5Var, bi5 bi5Var2) {
        this.f60492a = bi5Var;
        this.f60493b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ys2 m58362a(bi5 bi5Var, bi5 bi5Var2) {
        return new ys2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((zu2) this.f60492a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43825be)).intValue(), (ScheduledExecutorService) this.f60493b.mo45900p());
    }
}
