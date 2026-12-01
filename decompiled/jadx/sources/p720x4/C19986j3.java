package p720x4;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: x4.j3 */
/* JADX INFO: loaded from: classes.dex */
public final class C19986j3 {

    /* JADX INFO: renamed from: a */
    public final long f99140a;

    /* JADX INFO: renamed from: b */
    public final a f99141b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f99142c = C18643w0.m90375M0("WatchdogTimer");

    /* JADX INFO: renamed from: d */
    public ScheduledFuture<?> f99143d;

    /* JADX INFO: renamed from: x4.j3$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo94854a();
    }

    public C19986j3(long j10, a aVar) {
        this.f99140a = j10;
        this.f99141b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m94849a() {
        ((ScheduledFuture) C18598a.m90016e(this.f99143d)).cancel(false);
    }

    /* JADX INFO: renamed from: b */
    public void m94850b() {
        m94849a();
        m94851c();
    }

    /* JADX INFO: renamed from: c */
    public final void m94851c() {
        ScheduledExecutorService scheduledExecutorService = this.f99142c;
        final a aVar = this.f99141b;
        Objects.requireNonNull(aVar);
        this.f99143d = scheduledExecutorService.schedule(new Runnable() { // from class: x4.i3
            @Override // java.lang.Runnable
            public final void run() {
                aVar.mo94854a();
            }
        }, this.f99140a, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: d */
    public void m94852d() {
        m94851c();
    }

    /* JADX INFO: renamed from: e */
    public void m94853e() {
        m94849a();
        this.f99142c.shutdownNow();
    }
}
