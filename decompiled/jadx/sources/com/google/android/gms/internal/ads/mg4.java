package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes4.dex */
public final class mg4 extends ye4 implements RunnableFuture {

    /* JADX INFO: renamed from: h */
    public volatile qf4 f52598h;

    public mg4(oe4 oe4Var) {
        this.f52598h = new kg4(this, oe4Var);
    }

    /* JADX INFO: renamed from: D */
    public static mg4 m52787D(Runnable runnable, Object obj) {
        return new mg4(Executors.callable(runnable, obj));
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: m */
    public final void mo49701m() {
        qf4 qf4Var;
        if (m56106t() && (qf4Var = this.f52598h) != null) {
            qf4Var.m54688g();
        }
        this.f52598h = null;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: n */
    public final String mo49702n() {
        qf4 qf4Var = this.f52598h;
        if (qf4Var == null) {
            return super.mo49702n();
        }
        String string = qf4Var.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 7);
        sb2.append("task=[");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        qf4 qf4Var = this.f52598h;
        if (qf4Var != null) {
            qf4Var.run();
        }
        this.f52598h = null;
    }

    public mg4(Callable callable) {
        this.f52598h = new lg4(this, callable);
    }
}
