package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bp1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final mo1 f44616a;

    /* JADX INFO: renamed from: b */
    public final bi5 f44617b;

    public bp1(mo1 mo1Var, bi5 bi5Var) {
        this.f44616a = mo1Var;
        this.f44617b = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static bp1 m47186a(mo1 mo1Var, bi5 bi5Var) {
        return new bp1(mo1Var, bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Set setMo48759e = this.f44616a.mo48759e((ed1) this.f44617b.mo45900p());
        ai5.m46273b(setMo48759e);
        return setMo48759e;
    }
}
