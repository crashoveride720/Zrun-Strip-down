package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class vx3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f58801a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58802b;

    /* JADX INFO: renamed from: c */
    public final bi5 f58803c;

    public vx3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f58801a = bi5Var;
        this.f58802b = bi5Var2;
        this.f58803c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static vx3 m57187a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new vx3(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new ux3((Context) this.f58801a.mo45900p(), (np3) this.f58802b.mo45900p(), (r14) this.f58803c.mo45900p());
    }
}
