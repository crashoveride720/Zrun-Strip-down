package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class yx2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60596a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60597b;

    /* JADX INFO: renamed from: c */
    public final bi5 f60598c;

    /* JADX INFO: renamed from: d */
    public final bi5 f60599d;

    /* JADX INFO: renamed from: e */
    public final bi5 f60600e;

    public yx2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f60596a = bi5Var2;
        this.f60597b = bi5Var3;
        this.f60598c = bi5Var5;
        this.f60599d = bi5Var6;
        this.f60600e = bi5Var7;
    }

    /* JADX INFO: renamed from: b */
    public static yx2 m58429b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new yx2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final wx2 mo45900p() {
        return new wx2(s21.m55421a(), ((uy0) this.f60596a).m56801a(), (ScheduledExecutorService) this.f60597b.mo45900p(), x83.m57770b(), ((gz2) this.f60598c).mo45900p().intValue(), ((hz2) this.f60599d).mo45900p().booleanValue(), ((iz2) this.f60600e).mo45900p().booleanValue());
    }
}
