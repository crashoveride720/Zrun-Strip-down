package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class t24 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56764a;

    /* JADX INFO: renamed from: b */
    public final bi5 f56765b;

    public t24(bi5 bi5Var, bi5 bi5Var2) {
        this.f56764a = bi5Var;
        this.f56765b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static t24 m55955a(bi5 bi5Var, bi5 bi5Var2) {
        return new t24(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new s24((Context) this.f56764a.mo45900p(), (ExecutorService) this.f56765b.mo45900p());
    }
}
