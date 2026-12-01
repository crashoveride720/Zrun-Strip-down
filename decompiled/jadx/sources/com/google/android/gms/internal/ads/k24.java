package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class k24 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51100a;

    /* JADX INFO: renamed from: b */
    public final bi5 f51101b;

    public k24(bi5 bi5Var, bi5 bi5Var2) {
        this.f51100a = bi5Var;
        this.f51101b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static k24 m51596a(bi5 bi5Var, bi5 bi5Var2) {
        return new k24(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new j24((Context) this.f51100a.mo45900p(), (ExecutorService) this.f51101b.mo45900p());
    }
}
