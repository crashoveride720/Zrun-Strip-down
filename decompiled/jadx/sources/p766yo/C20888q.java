package p766yo;

import bo.InterfaceC2014e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: yo.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C20888q extends C20813a0 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f102117c = AtomicIntegerFieldUpdater.newUpdater(C20888q.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C20888q(InterfaceC2014e<?> interfaceC2014e, Throwable th2, boolean z10) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + interfaceC2014e + " was cancelled normally");
        }
        super(th2, z10);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m98037e() {
        return f102117c.compareAndSet(this, 0, 1);
    }
}
