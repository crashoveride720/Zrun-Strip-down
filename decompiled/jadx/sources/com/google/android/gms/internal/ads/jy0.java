package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class jy0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51028a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51029b;

    public jy0(bi5 bi5Var, bi5 bi5Var2) {
        this.f51028a = bi5Var;
        this.f51029b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static jy0 m51534a(bi5 bi5Var, bi5 bi5Var2) {
        return new jy0(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new iy0((ux0) this.f51028a.mo45900p(), (ScheduledExecutorService) this.f51029b.mo45900p());
    }
}
