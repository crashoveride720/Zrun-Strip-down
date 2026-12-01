package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class x71 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59626a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59627b;

    public x71(bi5 bi5Var, bi5 bi5Var2) {
        this.f59626a = bi5Var;
        this.f59627b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static x71 m57747a(bi5 bi5Var, bi5 bi5Var2) {
        return new x71(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((bu2) this.f59626a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44112re)).intValue(), (ScheduledExecutorService) this.f59627b.mo45900p());
    }
}
