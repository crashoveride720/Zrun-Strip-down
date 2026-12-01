package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class aq2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f42916a;

    /* JADX INFO: renamed from: b */
    public final bi5 f42917b;

    /* JADX INFO: renamed from: c */
    public final bi5 f42918c;

    public aq2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f42916a = bi5Var;
        this.f42917b = bi5Var2;
        this.f42918c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static aq2 m46422a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new aq2(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new yp2(((uy0) this.f42916a).m56801a(), (wp0) this.f42917b.mo45900p(), (ScheduledExecutorService) this.f42918c.mo45900p(), x83.m57770b());
    }
}
