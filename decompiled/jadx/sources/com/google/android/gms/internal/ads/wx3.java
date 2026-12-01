package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class wx3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59418a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59419b;

    /* JADX INFO: renamed from: c */
    public final bi5 f59420c;

    public wx3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f59418a = bi5Var;
        this.f59419b = bi5Var2;
        this.f59420c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static wx3 m57631a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new wx3(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new tx3((Context) this.f59418a.mo45900p(), (ExecutorService) this.f59419b.mo45900p(), (vr3) this.f59420c.mo45900p());
    }
}
