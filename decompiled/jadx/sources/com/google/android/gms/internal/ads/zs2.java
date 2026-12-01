package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class zs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f61264a;

    /* JADX INFO: renamed from: b */
    public final bi5 f61265b;

    public zs2(bi5 bi5Var, bi5 bi5Var2) {
        this.f61264a = bi5Var;
        this.f61265b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static zs2 m58790a(bi5 bi5Var, bi5 bi5Var2) {
        return new zs2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((dv2) this.f61264a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43861de)).intValue(), (ScheduledExecutorService) this.f61265b.mo45900p());
    }
}
