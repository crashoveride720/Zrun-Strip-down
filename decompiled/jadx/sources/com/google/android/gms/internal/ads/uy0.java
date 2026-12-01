package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class uy0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final ny0 f58236a;

    public uy0(ny0 ny0Var) {
        this.f58236a = ny0Var;
    }

    /* JADX INFO: renamed from: b */
    public static uy0 m56799b(ny0 ny0Var) {
        return new uy0(ny0Var);
    }

    /* JADX INFO: renamed from: c */
    public static Context m56800c(ny0 ny0Var) {
        Context contextM53657a = ny0Var.m53657a();
        ai5.m46273b(contextM53657a);
        return contextM53657a;
    }

    /* JADX INFO: renamed from: a */
    public final Context m56801a() {
        return m56800c(this.f58236a);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return m56800c(this.f58236a);
    }
}
