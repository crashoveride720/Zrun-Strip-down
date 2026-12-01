package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ue4 extends qf4 {

    /* JADX INFO: renamed from: c */
    public final Executor f57918c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ve4 f57919d;

    public ue4(ve4 ve4Var, Executor executor) {
        Objects.requireNonNull(ve4Var);
        this.f57919d = ve4Var;
        executor.getClass();
        this.f57918c = executor;
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: d */
    public final boolean mo51798d() {
        return this.f57919d.isDone();
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: e */
    public final void mo51799e(Object obj) {
        this.f57919d.m56954R(null);
        mo56113h(obj);
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: f */
    public final void mo51800f(Throwable th2) {
        ve4 ve4Var = this.f57919d;
        ve4Var.m56954R(null);
        if (th2 instanceof ExecutionException) {
            ve4Var.mo49720l(((ExecutionException) th2).getCause());
        } else if (th2 instanceof CancellationException) {
            ve4Var.cancel(false);
        } else {
            ve4Var.mo49720l(th2);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo56113h(Object obj);

    /* JADX INFO: renamed from: i */
    public final void m56566i() {
        try {
            this.f57918c.execute(this);
        } catch (RejectedExecutionException e10) {
            this.f57919d.mo49720l(e10);
        }
    }
}
