package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class jy2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51030a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51031b;

    /* JADX INFO: renamed from: c */
    public final bi5 f51032c;

    public jy2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f51030a = bi5Var;
        this.f51031b = bi5Var3;
        this.f51032c = bi5Var4;
    }

    /* JADX INFO: renamed from: b */
    public static jy2 m51535b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new jy2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final hy2 mo45900p() {
        return new hy2(((fz2) this.f51030a).m49520a(), k21.m51589a(), (wp0) this.f51031b.mo45900p(), (ScheduledExecutorService) this.f51032c.mo45900p(), x83.m57770b());
    }
}
