package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class gs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f48549a;

    /* JADX INFO: renamed from: b */
    public final bi5 f48550b;

    public gs2(bi5 bi5Var, bi5 bi5Var2) {
        this.f48549a = bi5Var;
        this.f48550b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static gs2 m49933a(bi5 bi5Var, bi5 bi5Var2) {
        return new gs2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((lp2) this.f48549a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f44202we)).intValue(), (ScheduledExecutorService) this.f48550b.mo45900p());
    }
}
