package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class k82 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51223a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51224b;

    /* JADX INFO: renamed from: c */
    public final bi5 f51225c;

    public k82(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f51223a = bi5Var;
        this.f51224b = bi5Var4;
        this.f51225c = bi5Var5;
    }

    /* JADX INFO: renamed from: b */
    public static k82 m51708b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new k82(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final j82 mo45900p() {
        return new j82((ScheduledExecutorService) this.f51223a.mo45900p(), x83.m57770b(), d93.m48122b(), ((k92) this.f51224b).mo45900p(), rh5.m55123b(this.f51225c));
    }
}
