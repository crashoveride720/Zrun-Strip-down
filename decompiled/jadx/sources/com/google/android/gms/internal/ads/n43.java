package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class n43 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f53114a;

    /* JADX INFO: renamed from: b */
    public final bi5 f53115b;

    /* JADX INFO: renamed from: c */
    public final bi5 f53116c;

    /* JADX INFO: renamed from: d */
    public final bi5 f53117d;

    /* JADX INFO: renamed from: e */
    public final bi5 f53118e;

    /* JADX INFO: renamed from: f */
    public final bi5 f53119f;

    public n43(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f53114a = bi5Var;
        this.f53115b = bi5Var2;
        this.f53116c = bi5Var3;
        this.f53117d = bi5Var4;
        this.f53118e = bi5Var5;
        this.f53119f = bi5Var7;
    }

    /* JADX INFO: renamed from: a */
    public static n43 m53265a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new n43(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new m43((Context) this.f53114a.mo45900p(), (Executor) this.f53115b.mo45900p(), (ly0) this.f53116c.mo45900p(), ((r23) this.f53117d).mo45900p(), (c43) this.f53118e.mo45900p(), new s53(), (m53) this.f53119f.mo45900p());
    }
}
