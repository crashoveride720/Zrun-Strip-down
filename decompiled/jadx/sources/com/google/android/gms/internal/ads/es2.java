package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class es2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f47109a;

    /* JADX INFO: renamed from: b */
    public final bi5 f47110b;

    public es2(bi5 bi5Var, bi5 bi5Var2) {
        this.f47109a = bi5Var;
        this.f47110b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static es2 m48834a(bi5 bi5Var, bi5 bi5Var2) {
        return new es2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((xo2) this.f47109a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44022me)).intValue(), (ScheduledExecutorService) this.f47110b.mo45900p());
    }
}
