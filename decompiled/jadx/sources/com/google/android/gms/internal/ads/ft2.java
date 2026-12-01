package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ft2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f47737a;

    /* JADX INFO: renamed from: b */
    public final bi5 f47738b;

    public ft2(bi5 bi5Var, bi5 bi5Var2) {
        this.f47737a = bi5Var;
        this.f47738b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ft2 m49447a(bi5 bi5Var, bi5 bi5Var2) {
        return new ft2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2((br2) this.f47737a.mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43721Vd)).intValue(), (ScheduledExecutorService) this.f47738b.mo45900p());
    }
}
