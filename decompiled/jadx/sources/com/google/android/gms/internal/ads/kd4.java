package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class kd4 extends md4 {
    public kd4(InterfaceFutureC16850n interfaceFutureC16850n, Class cls, pe4 pe4Var) {
        super(interfaceFutureC16850n, cls, pe4Var);
    }

    @Override // com.google.android.gms.internal.ads.md4
    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void mo51780D(Object obj) {
        m56107u((InterfaceFutureC16850n) obj);
    }

    @Override // com.google.android.gms.internal.ads.md4
    /* JADX INFO: renamed from: E */
    public final /* bridge */ /* synthetic */ Object mo51781E(Object obj, Throwable th2) throws Exception {
        pe4 pe4Var = (pe4) obj;
        InterfaceFutureC16850n interfaceFutureC16850nMo46697a = pe4Var.mo46697a(th2);
        g64.m49640k(interfaceFutureC16850nMo46697a, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", pe4Var);
        return interfaceFutureC16850nMo46697a;
    }
}
