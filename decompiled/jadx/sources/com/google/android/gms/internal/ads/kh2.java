package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class kh2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51414a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51415b;

    public kh2(bi5 bi5Var, bi5 bi5Var2) {
        this.f51414a = bi5Var;
        this.f51415b = bi5Var2;
    }

    /* JADX INFO: renamed from: b */
    public static kh2 m51804b(bi5 bi5Var, bi5 bi5Var2) {
        return new kh2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final jh2 mo45900p() {
        return new jh2((Context) this.f51414a.mo45900p(), (qp1) this.f51415b.mo45900p());
    }
}
