package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class xf2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59711a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59712b;

    public xf2(bi5 bi5Var, bi5 bi5Var2) {
        this.f59711a = bi5Var;
        this.f59712b = bi5Var2;
    }

    /* JADX INFO: renamed from: b */
    public static xf2 m57822b(bi5 bi5Var, bi5 bi5Var2) {
        return new xf2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final wf2 mo45900p() {
        return new wf2((Context) this.f59711a.mo45900p(), (j61) this.f59712b.mo45900p());
    }
}
