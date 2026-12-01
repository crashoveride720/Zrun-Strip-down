package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class bn1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44599a;

    /* JADX INFO: renamed from: b */
    public final bi5 f44600b;

    /* JADX INFO: renamed from: c */
    public final bi5 f44601c;

    public bn1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f44599a = bi5Var;
        this.f44600b = bi5Var2;
        this.f44601c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static bn1 m47161a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new bn1(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new an1((Context) this.f44599a.mo45900p(), ((ei5) this.f44600b).mo45900p(), ((x91) this.f44601c).m57774a());
    }
}
