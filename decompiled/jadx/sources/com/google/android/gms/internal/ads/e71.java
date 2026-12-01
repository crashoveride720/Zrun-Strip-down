package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class e71 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final c71 f46804a;

    public e71(c71 c71Var) {
        this.f46804a = c71Var;
    }

    /* JADX INFO: renamed from: b */
    public static e71 m48581b(c71 c71Var) {
        return new e71(c71Var);
    }

    /* JADX INFO: renamed from: c */
    public static View m48582c(c71 c71Var) {
        View viewM47663b = c71Var.m47663b();
        ai5.m46273b(viewM47663b);
        return viewM47663b;
    }

    /* JADX INFO: renamed from: a */
    public final View m48583a() {
        return m48582c(this.f46804a);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        return m48582c(this.f46804a);
    }
}
