package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class d04 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45649a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45650b;

    /* JADX INFO: renamed from: c */
    public final bi5 f45651c;

    /* JADX INFO: renamed from: d */
    public final bi5 f45652d;

    /* JADX INFO: renamed from: e */
    public final bi5 f45653e;

    /* JADX INFO: renamed from: f */
    public final bi5 f45654f;

    public d04(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        this.f45649a = bi5Var;
        this.f45650b = bi5Var2;
        this.f45651c = bi5Var3;
        this.f45652d = bi5Var4;
        this.f45653e = bi5Var5;
        this.f45654f = bi5Var6;
    }

    /* JADX INFO: renamed from: a */
    public static d04 m48006a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        return new d04(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new c04((Context) this.f45649a.mo45900p(), (ExecutorService) this.f45650b.mo45900p(), (np3) this.f45651c.mo45900p(), (qq3) this.f45652d.mo45900p(), (a34) this.f45653e.mo45900p(), (e04) this.f45654f.mo45900p());
    }
}
