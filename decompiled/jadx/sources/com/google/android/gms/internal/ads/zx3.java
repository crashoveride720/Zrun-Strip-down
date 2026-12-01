package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class zx3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f61345a;

    /* JADX INFO: renamed from: b */
    public final bi5 f61346b;

    /* JADX INFO: renamed from: c */
    public final bi5 f61347c;

    public zx3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f61345a = bi5Var;
        this.f61346b = bi5Var2;
        this.f61347c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static zx3 m58827a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new zx3(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Context context = (Context) this.f61345a.mo45900p();
        bi5 bi5Var = this.f61347c;
        return new ey3(context, context.getSharedPreferences("pcvmspf2", 0), rh5.m55123b(this.f61346b), (a34) bi5Var.mo45900p());
    }
}
