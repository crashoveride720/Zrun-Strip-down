package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ju1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f50993a;

    /* JADX INFO: renamed from: b */
    public final bi5 f50994b;

    /* JADX INFO: renamed from: c */
    public final bi5 f50995c;

    public ju1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f50993a = bi5Var;
        this.f50994b = bi5Var2;
        this.f50995c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static ju1 m51483a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new ju1(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new iu1(((ys1) this.f50993a).m58361a(), ((er1) this.f50994b).mo45900p(), (Executor) this.f50995c.mo45900p(), x83.m57770b());
    }
}
