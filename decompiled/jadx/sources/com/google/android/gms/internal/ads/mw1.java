package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class mw1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f52894a;

    /* JADX INFO: renamed from: b */
    public final bi5 f52895b;

    /* JADX INFO: renamed from: c */
    public final bi5 f52896c;

    /* JADX INFO: renamed from: d */
    public final bi5 f52897d;

    /* JADX INFO: renamed from: e */
    public final bi5 f52898e;

    public mw1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f52894a = bi5Var;
        this.f52895b = bi5Var2;
        this.f52896c = bi5Var3;
        this.f52897d = bi5Var4;
        this.f52898e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static mw1 m53162a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new mw1(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new dw1((Executor) this.f52894a.mo45900p(), (z51) this.f52895b.mo45900p(), (an1) this.f52896c.mo45900p(), (r41) this.f52897d.mo45900p(), (kd1) this.f52898e.mo45900p());
    }
}
