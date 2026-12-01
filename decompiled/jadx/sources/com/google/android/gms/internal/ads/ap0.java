package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class ap0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f42904a;

    /* JADX INFO: renamed from: b */
    public final bi5 f42905b;

    public ap0(bi5 bi5Var, bi5 bi5Var2) {
        this.f42904a = bi5Var;
        this.f42905b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static ap0 m46398a(bi5 bi5Var, bi5 bi5Var2) {
        return new ap0(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new zo0((Context) this.f42904a.mo45900p(), ((no0) this.f42905b).mo45900p());
    }
}
