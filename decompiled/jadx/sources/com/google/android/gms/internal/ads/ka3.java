package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class ka3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51272a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51273b;

    public ka3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f51272a = bi5Var2;
        this.f51273b = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static ka3 m51757a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new ka3(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ia3(x83.m57770b(), (ScheduledExecutorService) this.f51272a.mo45900p(), ((la3) this.f51273b).mo45900p());
    }
}
