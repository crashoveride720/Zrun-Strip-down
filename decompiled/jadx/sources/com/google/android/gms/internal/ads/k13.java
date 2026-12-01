package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class k13 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51086a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51087b;

    /* JADX INFO: renamed from: c */
    public final bi5 f51088c;

    /* JADX INFO: renamed from: d */
    public final bi5 f51089d;

    /* JADX INFO: renamed from: e */
    public final bi5 f51090e;

    /* JADX INFO: renamed from: f */
    public final bi5 f51091f;

    /* JADX INFO: renamed from: g */
    public final bi5 f51092g;

    public k13(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8) {
        this.f51086a = bi5Var;
        this.f51087b = bi5Var2;
        this.f51088c = bi5Var3;
        this.f51089d = bi5Var4;
        this.f51090e = bi5Var5;
        this.f51091f = bi5Var6;
        this.f51092g = bi5Var8;
    }

    /* JADX INFO: renamed from: a */
    public static k13 m51586a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7, bi5 bi5Var8) {
        return new k13(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7, bi5Var8);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new j13((Context) this.f51086a.mo45900p(), (Executor) this.f51087b.mo45900p(), (zzr) this.f51088c.mo45900p(), (ly0) this.f51089d.mo45900p(), (vm2) this.f51090e.mo45900p(), (zm2) this.f51091f.mo45900p(), new s53(), (ck1) this.f51092g.mo45900p());
    }
}
