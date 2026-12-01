package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class k50 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51158a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51159b;

    /* JADX INFO: renamed from: c */
    public final bi5 f51160c;

    public k50(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f51158a = bi5Var;
        this.f51159b = bi5Var2;
        this.f51160c = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static k50 m51653a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new k50(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new j50(((uy0) this.f51158a).m56801a(), (ScheduledExecutorService) this.f51159b.mo45900p(), m11.m52569b(), (hb3) this.f51160c.mo45900p());
    }
}
