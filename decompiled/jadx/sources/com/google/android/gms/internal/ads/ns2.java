package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ns2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f53486a;

    /* JADX INFO: renamed from: b */
    public final bi5 f53487b;

    public ns2(bi5 bi5Var, bi5 bi5Var2) {
        this.f53486a = bi5Var;
        this.f53487b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ns2 m53616a(bi5 bi5Var, bi5 bi5Var2) {
        return new ns2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((jr2) this.f53486a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44076pe)).intValue(), (ScheduledExecutorService) this.f53487b.mo45900p());
    }
}
