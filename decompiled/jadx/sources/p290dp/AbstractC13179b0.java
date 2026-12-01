package p290dp;

import bo.InterfaceC2018i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p290dp.AbstractC13179b0;
import p766yo.InterfaceC20891q2;

/* JADX INFO: renamed from: dp.b0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13179b0<S extends AbstractC13179b0<S>> extends AbstractC13180c<S> implements InterfaceC20891q2 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f74278d = AtomicIntegerFieldUpdater.newUpdater(AbstractC13179b0.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c */
    public final long f74279c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC13179b0(long j10, S s10, int i10) {
        super(s10);
        this.f74279c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // p290dp.AbstractC13180c
    /* JADX INFO: renamed from: k */
    public boolean mo70822k() {
        return f74278d.get(this) == mo7128r() && !m70835l();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m70823p() {
        return f74278d.addAndGet(this, -65536) == mo7128r() && !m70835l();
    }

    /* JADX INFO: renamed from: r */
    public abstract int mo7128r();

    /* JADX INFO: renamed from: s */
    public abstract void mo7129s(int i10, Throwable th2, InterfaceC2018i interfaceC2018i);

    /* JADX INFO: renamed from: t */
    public final void m70824t() {
        if (f74278d.incrementAndGet(this) == mo7128r()) {
            m70837n();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m70825u() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f74278d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == mo7128r() && !m70835l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
