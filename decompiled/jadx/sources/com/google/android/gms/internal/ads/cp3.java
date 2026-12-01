package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class cp3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45443a;

    public cp3(bi5 bi5Var) {
        this.f45443a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static cp3 m47880a(bi5 bi5Var) {
        return new cp3(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        tf4 tf4VarM46228c = ag4.m46228c((ExecutorService) this.f45443a.mo45900p());
        ai5.m46273b(tf4VarM46228c);
        return tf4VarM46228c;
    }
}
