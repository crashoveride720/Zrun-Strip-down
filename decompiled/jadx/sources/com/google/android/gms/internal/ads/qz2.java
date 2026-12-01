package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class qz2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f55262a;

    /* JADX INFO: renamed from: b */
    public final bi5 f55263b;

    /* JADX INFO: renamed from: c */
    public final bi5 f55264c;

    /* JADX INFO: renamed from: d */
    public final bi5 f55265d;

    /* JADX INFO: renamed from: e */
    public final bi5 f55266e;

    public qz2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f55262a = bi5Var;
        this.f55263b = bi5Var2;
        this.f55264c = bi5Var5;
        this.f55265d = bi5Var6;
        this.f55266e = bi5Var7;
    }

    /* JADX INFO: renamed from: b */
    public static qz2 m54897b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new qz2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final oz2 mo45900p() {
        return new oz2((wp0) this.f55262a.mo45900p(), ((iz2) this.f55263b).mo45900p().booleanValue(), u21.m56409a(), x83.m57770b(), ((fz2) this.f55264c).m49520a(), (ScheduledExecutorService) this.f55265d.mo45900p(), ((kz2) this.f55266e).mo45900p().intValue());
    }
}
