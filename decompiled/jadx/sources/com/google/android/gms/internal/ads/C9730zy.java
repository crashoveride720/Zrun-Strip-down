package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zy */
/* JADX INFO: loaded from: classes4.dex */
public final class C9730zy {

    /* JADX INFO: renamed from: a */
    public ScheduledFuture f61349a = null;

    /* JADX INFO: renamed from: b */
    public final Runnable f61350b = new RunnableC9581vy(this);

    /* JADX INFO: renamed from: c */
    public final Object f61351c = new Object();

    /* JADX INFO: renamed from: d */
    public C8874cz f61352d;

    /* JADX INFO: renamed from: e */
    public Context f61353e;

    /* JADX INFO: renamed from: f */
    public C8948ez f61354f;

    /* JADX INFO: renamed from: a */
    public final void m58830a(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.f61351c) {
            try {
                if (this.f61353e != null) {
                    return;
                }
                this.f61353e = context.getApplicationContext();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44175v5)).booleanValue()) {
                    m58835f();
                } else {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44157u5)).booleanValue()) {
                        C19070s.m92445k().m52517b(new C9619wy(this));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m58831b() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44193w5)).booleanValue()) {
            synchronized (this.f61351c) {
                try {
                    m58835f();
                    ScheduledFuture scheduledFuture = this.f61349a;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f61349a = kq0.f51520d.schedule(this.f61350b, ((Long) C19327a0.m93451c().m58502d(b40.f44211x5)).longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final zzbhz m58832c(zzbic zzbicVar) {
        synchronized (this.f61351c) {
            if (this.f61354f == null) {
                return new zzbhz(null, false, false, 0L, false);
            }
            try {
                boolean zM47987e0 = this.f61352d.m47987e0();
                C8948ez c8948ez = this.f61354f;
                if (zM47987e0) {
                    return c8948ez.m48987b2(zzbicVar);
                }
                return c8948ez.m48986R1(zzbicVar);
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Unable to call into cache service.", e10);
                return new zzbhz(null, false, false, 0L, false);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m58833d(zzbic zzbicVar) {
        synchronized (this.f61351c) {
            try {
                if (this.f61354f == null) {
                    return -2L;
                }
                if (this.f61352d.m47987e0()) {
                    try {
                        return this.f61354f.m48988o2(zzbicVar);
                    } catch (RemoteException e10) {
                        int i10 = C21183m1.f102850b;
                        C0195o.m905d("Unable to call into cache service.", e10);
                    }
                }
                return -2L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized C8874cz m58834e(AbstractC8669c.a aVar, AbstractC8669c.b bVar) {
        return new C8874cz(this.f61353e, C19070s.m92457w().m98966a(), aVar, bVar);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m58836g() {
        synchronized (this.f61351c) {
            try {
                C8874cz c8874cz = this.f61352d;
                if (c8874cz == null) {
                    return;
                }
                if (c8874cz.isConnected() || this.f61352d.isConnecting()) {
                    this.f61352d.disconnect();
                }
                this.f61352d = null;
                this.f61354f = null;
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object m58837h() {
        return this.f61351c;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C8874cz m58838i() {
        return this.f61352d;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m58839j(C8874cz c8874cz) {
        this.f61352d = null;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m58840k(C8948ez c8948ez) {
        this.f61354f = c8948ez;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void m58835f() {
        synchronized (this.f61351c) {
            try {
                if (this.f61353e != null && this.f61352d == null) {
                    C8874cz c8874czM58834e = m58834e(new C9656xy(this), new C9693yy(this));
                    this.f61352d = c8874czM58834e;
                    c8874czM58834e.m45729l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
