package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import p370he.C14255b;
import p370he.C14304u0;

/* JADX INFO: loaded from: classes4.dex */
public final class i50 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49760a;

    /* JADX INFO: renamed from: b */
    public final bi5 f49761b;

    /* JADX INFO: renamed from: c */
    public final bi5 f49762c;

    /* JADX INFO: renamed from: d */
    public final bi5 f49763d;

    public i50(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f49760a = bi5Var;
        this.f49761b = bi5Var2;
        this.f49762c = bi5Var3;
        this.f49763d = bi5Var4;
    }

    /* JADX INFO: renamed from: b */
    public static i50 m50607b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new i50(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final h50 mo45900p() {
        return new h50((ScheduledExecutorService) this.f49760a.mo45900p(), (C14304u0) this.f49761b.mo45900p(), (C14255b) this.f49762c.mo45900p(), (p22) this.f49763d.mo45900p());
    }
}
