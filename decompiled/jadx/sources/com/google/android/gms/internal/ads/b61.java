package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p657ud.C19070s;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class b61 implements InterfaceC9169kx {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f44312a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18466e f44313b;

    /* JADX INFO: renamed from: c */
    public ScheduledFuture f44314c;

    /* JADX INFO: renamed from: d */
    public long f44315d = -1;

    /* JADX INFO: renamed from: e */
    public long f44316e = -1;

    /* JADX INFO: renamed from: f */
    public Runnable f44317f = null;

    /* JADX INFO: renamed from: g */
    public boolean f44318g = false;

    public b61(ScheduledExecutorService scheduledExecutorService, InterfaceC18466e interfaceC18466e) {
        this.f44312a = scheduledExecutorService;
        this.f44313b = interfaceC18466e;
        C19070s.m92445k().m52517b(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9169kx
    /* JADX INFO: renamed from: X */
    public final void mo46843X(boolean z10) {
        if (z10) {
            m46846c();
        } else {
            m46845b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m46844a(int i10, Runnable runnable) {
        this.f44317f = runnable;
        long j10 = i10;
        this.f44315d = this.f44313b.mo89627a() + j10;
        this.f44314c = this.f44312a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m46845b() {
        try {
            if (this.f44318g) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f44314c;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                this.f44316e = -1L;
            } else {
                this.f44314c.cancel(true);
                this.f44316e = this.f44315d - this.f44313b.mo89627a();
            }
            this.f44318g = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m46846c() {
        ScheduledFuture scheduledFuture;
        try {
            if (this.f44318g) {
                if (this.f44316e > 0 && (scheduledFuture = this.f44314c) != null && scheduledFuture.isCancelled()) {
                    this.f44314c = this.f44312a.schedule(this.f44317f, this.f44316e, TimeUnit.MILLISECONDS);
                }
                this.f44318g = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
