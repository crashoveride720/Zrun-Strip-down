package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractCallableC8402c<C> extends C8374b<C> implements Callable<a> {

    /* JADX INFO: renamed from: b */
    private volatile boolean f40878b = true;

    /* JADX INFO: renamed from: c */
    private final Runnable f40879c = new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.c.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AbstractCallableC8402c.this.call() == a.Terminate || AbstractCallableC8402c.this.f40878b) {
                    return;
                }
                Handler handlerM44576a = C8429d.m44576a();
                handlerM44576a.removeCallbacks(this);
                handlerM44576a.postDelayed(this, AbstractCallableC8402c.this.mo44429b());
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.c$a */
    public enum a {
        Continue,
        Terminate
    }

    /* JADX INFO: renamed from: a */
    public void mo44428a(long j10) {
        Handler handlerM44576a = C8429d.m44576a();
        handlerM44576a.removeCallbacks(this.f40879c);
        handlerM44576a.postDelayed(this.f40879c, j10);
        this.f40878b = false;
    }

    /* JADX INFO: renamed from: b */
    public long mo44429b() {
        return 1000L;
    }

    /* JADX INFO: renamed from: c */
    public void mo44430c() {
        this.f40878b = true;
        C8429d.m44576a().removeCallbacks(this.f40879c);
    }
}
