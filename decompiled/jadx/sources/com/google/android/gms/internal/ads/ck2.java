package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ck2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45389a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45390b;

    /* JADX INFO: renamed from: c */
    public final bi5 f45391c;

    public ck2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f45389a = bi5Var;
        this.f45390b = bi5Var2;
        this.f45391c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static ck2 m47818a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new ck2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new bk2((Context) this.f45389a.mo45900p(), (Executor) this.f45390b.mo45900p(), (ky1) this.f45391c.mo45900p());
    }
}
