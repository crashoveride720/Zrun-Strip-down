package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ks2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51593a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51594b;

    public ks2(bi5 bi5Var, bi5 bi5Var2) {
        this.f51593a = bi5Var;
        this.f51594b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ks2 m51940a(bi5 bi5Var, bi5 bi5Var2) {
        return new ks2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2((br2) this.f51593a.mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43951ie)).intValue(), (ScheduledExecutorService) this.f51594b.mo45900p());
    }
}
