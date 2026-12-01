package p323f5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: f5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13572a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a<C20221e0> f76043a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f76044b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f76045c;

    public C13572a(InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f76043a = interfaceC16556a;
        this.f76044b = new AtomicInteger(0);
        this.f76045c = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72658a() {
        synchronized (this) {
            if (m72660c()) {
                return false;
            }
            this.f76044b.incrementAndGet();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72659b() {
        synchronized (this) {
            if (this.f76045c.compareAndSet(false, true)) {
                C20221e0 c20221e0 = C20221e0.f100007a;
                while (this.f76044b.get() != 0) {
                }
                this.f76043a.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m72660c() {
        return this.f76045c.get();
    }

    /* JADX INFO: renamed from: d */
    public final void m72661d() {
        synchronized (this) {
            this.f76044b.decrementAndGet();
            if (this.f76044b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }
}
