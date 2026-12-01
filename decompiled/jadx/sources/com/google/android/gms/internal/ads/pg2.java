package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class pg2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54476a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54477b;

    public pg2(bi5 bi5Var, bi5 bi5Var2) {
        this.f54476a = bi5Var;
        this.f54477b = bi5Var2;
    }

    /* JADX INFO: renamed from: b */
    public static pg2 m54258b(bi5 bi5Var, bi5 bi5Var2) {
        return new pg2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final og2 mo45900p() {
        return new og2((Context) this.f54476a.mo45900p(), (b81) this.f54477b.mo45900p());
    }
}
