package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class ei2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46957a;

    /* JADX INFO: renamed from: b */
    public final bi5 f46958b;

    /* JADX INFO: renamed from: c */
    public final bi5 f46959c;

    /* JADX INFO: renamed from: d */
    public final bi5 f46960d;

    /* JADX INFO: renamed from: e */
    public final bi5 f46961e;

    /* JADX INFO: renamed from: f */
    public final bi5 f46962f;

    public ei2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f46957a = bi5Var;
        this.f46958b = bi5Var2;
        this.f46959c = bi5Var4;
        this.f46960d = bi5Var5;
        this.f46961e = bi5Var6;
        this.f46962f = bi5Var7;
    }

    /* JADX INFO: renamed from: b */
    public static ei2 m48736b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new ei2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bi2 mo45900p() {
        return new bi2(((uy0) this.f46957a).m56801a(), (hb3) this.f46958b.mo45900p(), x83.m57770b(), (ScheduledExecutorService) this.f46959c.mo45900p(), (j91) this.f46960d.mo45900p(), (si2) this.f46961e.mo45900p(), (jd3) this.f46962f.mo45900p());
    }
}
