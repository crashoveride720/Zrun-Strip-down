package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class n93 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f53203a;

    public n93(bi5 bi5Var, bi5 bi5Var2) {
        this.f53203a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static n93 m53321a(bi5 bi5Var, bi5 bi5Var2) {
        return new n93(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new l93((ScheduledExecutorService) this.f53203a.mo45900p(), x83.m57770b());
    }
}
