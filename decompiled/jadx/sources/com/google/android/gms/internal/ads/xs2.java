package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class xs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59873a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59874b;

    public xs2(bi5 bi5Var, bi5 bi5Var2) {
        this.f59873a = bi5Var;
        this.f59874b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static xs2 m57965a(bi5 bi5Var, bi5 bi5Var2) {
        return new xs2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((qu2) this.f59873a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44166ue)).intValue(), (ScheduledExecutorService) this.f59874b.mo45900p());
    }
}
