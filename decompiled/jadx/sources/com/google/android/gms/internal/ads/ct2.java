package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ct2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45523a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45524b;

    public ct2(bi5 bi5Var, bi5 bi5Var2) {
        this.f45523a = bi5Var;
        this.f45524b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ct2 m47932a(bi5 bi5Var, bi5 bi5Var2) {
        return new ct2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fv2(((jw2) this.f45523a).mo45900p(), ((Integer) C19327a0.m93451c().m58502d(b40.f43772Yd)).intValue(), (ScheduledExecutorService) this.f45524b.mo45900p());
    }
}
