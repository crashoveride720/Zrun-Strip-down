package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class cz2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45625a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45626b;

    public cz2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f45625a = bi5Var2;
        this.f45626b = bi5Var3;
    }

    /* JADX INFO: renamed from: b */
    public static cz2 m47991b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new cz2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final az2 mo45900p() {
        return new az2(q21.m54533a(), (ScheduledExecutorService) this.f45625a.mo45900p(), ((uy0) this.f45626b).m56801a());
    }
}
