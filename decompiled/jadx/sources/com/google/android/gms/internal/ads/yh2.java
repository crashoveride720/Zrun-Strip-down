package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class yh2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60255a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60256b;

    /* JADX INFO: renamed from: c */
    public final bi5 f60257c;

    public yh2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f60255a = bi5Var;
        this.f60256b = bi5Var2;
        this.f60257c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static yh2 m58233a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new yh2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new xh2((Context) this.f60255a.mo45900p(), (nq1) this.f60256b.mo45900p(), ((lz0) this.f60257c).m52554a());
    }
}
