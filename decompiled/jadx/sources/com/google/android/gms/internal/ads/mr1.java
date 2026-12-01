package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class mr1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f52798a;

    /* JADX INFO: renamed from: b */
    public final bi5 f52799b;

    /* JADX INFO: renamed from: c */
    public final bi5 f52800c;

    /* JADX INFO: renamed from: d */
    public final bi5 f52801d;

    public mr1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f52798a = bi5Var;
        this.f52799b = bi5Var2;
        this.f52800c = bi5Var3;
        this.f52801d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static mr1 m53084a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new mr1(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        C9243mw c9243mw = (C9243mw) this.f52798a.mo45900p();
        Executor executor = (Executor) this.f52799b.mo45900p();
        Context context = (Context) this.f52800c.mo45900p();
        return new z51(executor, new l51(context, c9243mw), (InterfaceC18466e) this.f52801d.mo45900p());
    }
}
