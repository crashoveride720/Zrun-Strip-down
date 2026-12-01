package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class v71 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58367a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58368b;

    public v71(bi5 bi5Var, bi5 bi5Var2) {
        this.f58367a = bi5Var;
        this.f58368b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static v71 m56860a(bi5 bi5Var, bi5 bi5Var2) {
        return new v71(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((ao2) this.f58367a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44094qe)).intValue(), (ScheduledExecutorService) this.f58368b.mo45900p());
    }
}
