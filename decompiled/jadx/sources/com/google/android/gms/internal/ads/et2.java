package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class et2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f47124a;

    /* JADX INFO: renamed from: b */
    public final bi5 f47125b;

    public et2(bi5 bi5Var, bi5 bi5Var2) {
        this.f47124a = bi5Var;
        this.f47125b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static et2 m48854a(bi5 bi5Var, bi5 bi5Var2) {
        return new et2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((uw2) this.f47124a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43738Wd)).intValue(), (ScheduledExecutorService) this.f47125b.mo45900p());
    }
}
