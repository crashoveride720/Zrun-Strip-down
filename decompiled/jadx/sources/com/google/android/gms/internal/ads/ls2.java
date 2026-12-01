package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ls2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f52163a;

    /* JADX INFO: renamed from: b */
    public final bi5 f52164b;

    public ls2(bi5 bi5Var, bi5 bi5Var2) {
        this.f52163a = bi5Var;
        this.f52164b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ls2 m52434a(bi5 bi5Var, bi5 bi5Var2) {
        return new ls2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((xq2) this.f52163a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43933he)).intValue(), (ScheduledExecutorService) this.f52164b.mo45900p());
    }
}
