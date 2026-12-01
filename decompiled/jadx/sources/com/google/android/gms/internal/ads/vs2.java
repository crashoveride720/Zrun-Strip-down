package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class vs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58740a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58741b;

    public vs2(bi5 bi5Var, bi5 bi5Var2) {
        this.f58740a = bi5Var;
        this.f58741b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static vs2 m57146a(bi5 bi5Var, bi5 bi5Var2) {
        return new vs2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((iu2) this.f58740a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43879ee)).intValue(), (ScheduledExecutorService) this.f58741b.mo45900p());
    }
}
