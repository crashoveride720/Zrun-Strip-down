package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class d32 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final z22 f45697a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45698b;

    public d32(z22 z22Var, bi5 bi5Var, bi5 bi5Var2) {
        this.f45697a = z22Var;
        this.f45698b = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static d32 m48034a(z22 z22Var, bi5 bi5Var, bi5 bi5Var2) {
        return new d32(z22Var, bi5Var, bi5Var2);
    }

    /* JADX INFO: renamed from: b */
    public static Set m48035b(z22 z22Var, j32 j32Var, Executor executor) {
        Set setM58490d = z22.m58490d(j32Var, executor);
        ai5.m46273b(setM58490d);
        return setM58490d;
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return m48035b(this.f45697a, (j32) this.f45698b.mo45900p(), x83.m57770b());
    }
}
