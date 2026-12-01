package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class gg2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f48313a;

    /* JADX INFO: renamed from: b */
    public final bi5 f48314b;

    /* JADX INFO: renamed from: c */
    public final bi5 f48315c;

    /* JADX INFO: renamed from: d */
    public final bi5 f48316d;

    /* JADX INFO: renamed from: e */
    public final bi5 f48317e;

    /* JADX INFO: renamed from: f */
    public final bi5 f48318f;

    /* JADX INFO: renamed from: g */
    public final bi5 f48319g;

    public gg2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        this.f48313a = bi5Var;
        this.f48314b = bi5Var2;
        this.f48315c = bi5Var3;
        this.f48316d = bi5Var4;
        this.f48317e = bi5Var5;
        this.f48318f = bi5Var6;
        this.f48319g = bi5Var7;
    }

    /* JADX INFO: renamed from: b */
    public static gg2 m49710b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6, bi5 bi5Var7) {
        return new gg2(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6, bi5Var7);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final fg2 mo45900p() {
        return new fg2((b81) this.f48313a.mo45900p(), (Context) this.f48314b.mo45900p(), (Executor) this.f48315c.mo45900p(), (bz1) this.f48316d.mo45900p(), ((he1) this.f48317e).m50317a(), (x54) this.f48318f.mo45900p(), (e22) this.f48319g.mo45900p());
    }
}
