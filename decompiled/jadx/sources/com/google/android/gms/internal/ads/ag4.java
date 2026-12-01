package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class ag4 {
    /* JADX INFO: renamed from: a */
    public static Executor m46226a() {
        return we4.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m46227b(Executor executor) {
        return new fg4(executor);
    }

    /* JADX INFO: renamed from: c */
    public static tf4 m46228c(ExecutorService executorService) {
        if (executorService instanceof tf4) {
            return (tf4) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zf4((ScheduledExecutorService) executorService) : new vf4(executorService);
    }

    /* JADX INFO: renamed from: d */
    public static uf4 m46229d(ScheduledExecutorService scheduledExecutorService) {
        return new zf4(scheduledExecutorService);
    }

    /* JADX INFO: renamed from: e */
    public static Executor m46230e(final Executor executor, final td4 td4Var) {
        executor.getClass();
        return executor == we4.INSTANCE ? executor : new Executor() { // from class: com.google.android.gms.internal.ads.wf4
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                ag4.m46232g(executor, td4Var, runnable);
            }
        };
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m46232g(Executor executor, td4 td4Var, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RejectedExecutionException e10) {
            td4Var.mo49720l(e10);
        }
    }
}
