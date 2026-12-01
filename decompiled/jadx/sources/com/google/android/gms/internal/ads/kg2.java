package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class kg2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51388a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51389b;

    /* JADX INFO: renamed from: c */
    public final bi5 f51390c;

    public kg2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f51388a = bi5Var;
        this.f51389b = bi5Var2;
        this.f51390c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static kg2 m51795a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new kg2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new jg2((Context) this.f51388a.mo45900p(), (b81) this.f51389b.mo45900p(), (Executor) this.f51390c.mo45900p());
    }
}
