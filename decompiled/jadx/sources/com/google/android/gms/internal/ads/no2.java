package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class no2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f53444a;

    /* JADX INFO: renamed from: b */
    public final bi5 f53445b;

    public no2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f53444a = bi5Var;
        this.f53445b = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static no2 m53535a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new no2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new lo2((InterfaceFutureC16850n) this.f53444a.mo45900p(), x83.m57770b(), (ScheduledExecutorService) this.f53445b.mo45900p());
    }
}
