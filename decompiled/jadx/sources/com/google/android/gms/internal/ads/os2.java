package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class os2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54036a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54037b;

    public os2(bi5 bi5Var, bi5 bi5Var2) {
        this.f54036a = bi5Var;
        this.f54037b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static os2 m53989a(bi5 bi5Var, bi5 bi5Var2) {
        return new os2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((kt2) this.f54036a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43915ge)).intValue(), (ScheduledExecutorService) this.f54037b.mo45900p());
    }
}
