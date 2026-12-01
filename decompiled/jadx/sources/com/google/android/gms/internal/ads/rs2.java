package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class rs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f55781a;

    /* JADX INFO: renamed from: b */
    public final bi5 f55782b;

    public rs2(bi5 bi5Var, bi5 bi5Var2) {
        this.f55781a = bi5Var;
        this.f55782b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static rs2 m55294a(bi5 bi5Var, bi5 bi5Var2) {
        return new rs2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((xt2) this.f55781a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44148te)).intValue(), (ScheduledExecutorService) this.f55782b.mo45900p());
    }
}
