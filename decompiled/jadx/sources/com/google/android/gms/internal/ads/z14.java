package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class z14 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60657a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60658b;

    /* JADX INFO: renamed from: c */
    public final bi5 f60659c;

    /* JADX INFO: renamed from: d */
    public final bi5 f60660d;

    public z14(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f60657a = bi5Var;
        this.f60658b = bi5Var2;
        this.f60659c = bi5Var3;
        this.f60660d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static z14 m58462a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new z14(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new y14((Context) this.f60657a.mo45900p(), (a34) this.f60658b.mo45900p(), (np3) this.f60659c.mo45900p(), (tf4) this.f60660d.mo45900p());
    }
}
