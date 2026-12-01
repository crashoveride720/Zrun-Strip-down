package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class kj2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51456a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51457b;

    public kj2(bi5 bi5Var, bi5 bi5Var2) {
        this.f51456a = bi5Var;
        this.f51457b = bi5Var2;
    }

    /* JADX INFO: renamed from: b */
    public static kj2 m51846b(bi5 bi5Var, bi5 bi5Var2) {
        return new kj2(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final jj2 mo45900p() {
        return new jj2((Context) this.f51456a.mo45900p(), (ky1) this.f51457b.mo45900p());
    }
}
