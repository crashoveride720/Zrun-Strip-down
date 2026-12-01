package com.google.android.gms.internal.ads;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class eu2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f47134a;

    /* JADX INFO: renamed from: b */
    public final bi5 f47135b;

    public eu2(bi5 bi5Var, bi5 bi5Var2) {
        this.f47134a = bi5Var;
        this.f47135b = bi5Var2;
    }

    /* JADX INFO: renamed from: b */
    public static eu2 m48862b(bi5 bi5Var, bi5 bi5Var2) {
        return new eu2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cu2 mo45900p() {
        return new cu2(((uy0) this.f47134a).m56801a(), (Intent) this.f47135b.mo45900p());
    }
}
