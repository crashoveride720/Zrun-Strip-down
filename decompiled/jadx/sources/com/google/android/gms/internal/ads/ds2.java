package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ds2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46150a;

    /* JADX INFO: renamed from: b */
    public final bi5 f46151b;

    public ds2(bi5 bi5Var, bi5 bi5Var2) {
        this.f46150a = bi5Var;
        this.f46151b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ds2 m48345a(bi5 bi5Var, bi5 bi5Var2) {
        return new ds2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((ho2) this.f46150a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44040ne)).intValue(), (ScheduledExecutorService) this.f46151b.mo45900p());
    }
}
