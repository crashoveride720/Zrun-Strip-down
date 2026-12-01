package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ps2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54629a;

    public ps2(bi5 bi5Var, bi5 bi5Var2) {
        this.f54629a = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ps2 m54377a(bi5 bi5Var, bi5 bi5Var2) {
        return new ps2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(ot2.m54006b(), ((Integer) C19327a0.m93451c().m58502d(b40.f43897fe)).intValue(), (ScheduledExecutorService) this.f54629a.mo45900p());
    }
}
