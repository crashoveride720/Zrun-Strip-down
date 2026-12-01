package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class sy0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final ny0 f56692a;

    public sy0(ny0 ny0Var) {
        this.f56692a = ny0Var;
    }

    /* JADX INFO: renamed from: b */
    public static sy0 m55919b(ny0 ny0Var) {
        return new sy0(ny0Var);
    }

    /* JADX INFO: renamed from: c */
    public static Context m55920c(ny0 ny0Var) {
        Context contextM53658b = ny0Var.m53658b();
        ai5.m46273b(contextM53658b);
        return contextM53658b;
    }

    /* JADX INFO: renamed from: a */
    public final Context m55921a() {
        return m55920c(this.f56692a);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return m55920c(this.f56692a);
    }
}
