package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class uz3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58246a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58247b;

    /* JADX INFO: renamed from: c */
    public final bi5 f58248c;

    /* JADX INFO: renamed from: d */
    public final bi5 f58249d;

    /* JADX INFO: renamed from: e */
    public final bi5 f58250e;

    /* JADX INFO: renamed from: f */
    public final bi5 f58251f;

    /* JADX INFO: renamed from: g */
    public final bi5 f58252g;

    public uz3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f58246a = bi5Var;
        this.f58247b = bi5Var2;
        this.f58248c = bi5Var3;
        this.f58249d = bi5Var4;
        this.f58250e = bi5Var5;
        this.f58251f = bi5Var6;
        this.f58252g = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static uz3 m56809a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new uz3(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new tz3((Context) this.f58246a.mo45900p(), rh5.m55123b(this.f58247b), (h04) this.f58248c.mo45900p(), (a34) this.f58249d.mo45900p(), (ExecutorService) this.f58250e.mo45900p(), (fy3) this.f58251f.mo45900p(), (tj3) this.f58252g.mo45900p());
    }
}
