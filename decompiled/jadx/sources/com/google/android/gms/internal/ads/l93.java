package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class l93 implements InterfaceC9169kx {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f51894a;

    /* JADX INFO: renamed from: b */
    public final Executor f51895b;

    /* JADX INFO: renamed from: c */
    public final Map f51896c = new HashMap();

    /* JADX INFO: renamed from: d */
    public boolean f51897d = false;

    public l93(ScheduledExecutorService scheduledExecutorService, Executor executor) {
        this.f51894a = scheduledExecutorService;
        this.f51895b = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final synchronized void m52166b() {
        Map map = this.f51896c;
        ArrayList arrayList = new ArrayList(map.keySet());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) arrayList.get(i10);
            k93 k93Var = (k93) map.get(scheduledFuture);
            if (k93Var != null && scheduledFuture != null && !scheduledFuture.isDone()) {
                scheduledFuture.cancel(false);
                map.remove(scheduledFuture);
                m52165a(k93Var.f51247a, Math.max(0L, k93Var.f51248b - C19070s.m92449o().mo89628b()), TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9169kx
    /* JADX INFO: renamed from: X */
    public final void mo46843X(boolean z10) {
        if (z10) {
            this.f51895b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.j93
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f50688a.m52166b();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m52165a(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            if (!this.f51897d) {
                C19070s.m92445k().m52517b(this);
                this.f51897d = true;
            }
            final k93 k93Var = new k93(this, runnable, C19070s.m92449o().mo89628b() + timeUnit.toMillis(j10));
            ScheduledFuture<?> scheduledFutureSchedule = this.f51894a.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.i93
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    k93 k93Var2;
                    k93 k93Var3 = k93Var;
                    l93 l93Var = k93Var3.f51250d;
                    synchronized (l93Var) {
                        try {
                            ScheduledFuture scheduledFuture = k93Var3.f51249c;
                            k93Var2 = scheduledFuture != null ? (k93) l93Var.m52168d().remove(scheduledFuture) : null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (k93Var2 != null) {
                        k93Var3.f51250d.m52167c().execute(k93Var3.f51247a);
                    }
                }
            }, j10, timeUnit);
            k93Var.f51249c = scheduledFutureSchedule;
            this.f51896c.put(scheduledFutureSchedule, k93Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Executor m52167c() {
        return this.f51895b;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map m52168d() {
        return this.f51896c;
    }
}
