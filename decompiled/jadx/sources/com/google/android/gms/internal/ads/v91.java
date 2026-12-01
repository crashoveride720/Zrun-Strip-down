package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class v91 {

    /* JADX INFO: renamed from: a */
    public final Executor f58379a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f58380b;

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n f58381c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f58382d = true;

    public v91(Executor executor, ScheduledExecutorService scheduledExecutorService, InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f58379a = executor;
        this.f58380b = scheduledExecutorService;
        this.f58381c = interfaceFutureC16850n;
    }

    /* JADX INFO: renamed from: a */
    public final void m56880a(ff4 ff4Var) {
        jf4.m51336s(this.f58381c, new p91(this, ff4Var), this.f58379a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m56881b() {
        return this.f58382d;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m56882c(ff4 ff4Var, InterfaceFutureC16850n interfaceFutureC16850n, f91 f91Var) {
        if (f91Var != null) {
            ff4Var.mo46077b(f91Var);
        }
        return jf4.m51326i(interfaceFutureC16850n, ((Long) t60.f56851a.m53280e()).longValue(), TimeUnit.MILLISECONDS, this.f58380b);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m56883d() {
        this.f58382d = false;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m56884e(List list, final ff4 ff4Var) {
        if (list == null || list.isEmpty()) {
            this.f58379a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.u91
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    ff4Var.mo46076a(new g72(3));
                }
            });
            return;
        }
        InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) it.next();
            pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.r91
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    ff4Var.mo46076a((Throwable) obj);
                    return jf4.m51318a(null);
                }
            };
            Executor executor = this.f58379a;
            interfaceFutureC16850nM51318a = jf4.m51327j(jf4.m51325h(interfaceFutureC16850nM51318a, Throwable.class, pe4Var, executor), new pe4() { // from class: com.google.android.gms.internal.ads.s91
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return this.f56311a.m56882c(ff4Var, interfaceFutureC16850n, (f91) obj);
                }
            }, executor);
        }
        jf4.m51336s(interfaceFutureC16850nM51318a, new q91(this, ff4Var), this.f58379a);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m56885f() {
        kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.t91
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f56900a.m56883d();
            }
        });
    }
}
