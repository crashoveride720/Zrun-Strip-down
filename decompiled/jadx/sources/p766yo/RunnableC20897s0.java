package p766yo;

import bo.InterfaceC2018i;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import to.C18912h;

/* JADX INFO: renamed from: yo.s0 */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC20897s0 extends AbstractC20869l1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: i */
    public static final RunnableC20897s0 f102120i;

    /* JADX INFO: renamed from: j */
    public static final long f102121j;

    static {
        Long l10;
        RunnableC20897s0 runnableC20897s0 = new RunnableC20897s0();
        f102120i = runnableC20897s0;
        AbstractC20864k1.m97946I1(runnableC20897s0, false, 1, null);
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f102121j = TimeUnit.MILLISECONDS.toNanos(l10.longValue());
    }

    @Override // p766yo.AbstractC20869l1, p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: I0 */
    public InterfaceC20844g1 mo70890I0(long j10, Runnable runnable, InterfaceC2018i interfaceC2018i) {
        return m97974f2(j10, runnable);
    }

    @Override // p766yo.AbstractC20874m1
    /* JADX INFO: renamed from: O1 */
    public Thread mo97818O1() {
        Thread thread = _thread;
        return thread == null ? m98043j2() : thread;
    }

    @Override // p766yo.AbstractC20874m1
    /* JADX INFO: renamed from: P1 */
    public void mo97981P1(long j10, AbstractC20869l1.c cVar) {
        m98047n2();
    }

    @Override // p766yo.AbstractC20869l1
    /* JADX INFO: renamed from: U1 */
    public void mo97966U1(Runnable runnable) {
        if (m98044k2()) {
            m98047n2();
        }
        super.mo97966U1(runnable);
    }

    /* JADX INFO: renamed from: i2 */
    public final synchronized void m98042i2() {
        if (m98045l2()) {
            debugStatus = 3;
            m97971c2();
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: j2 */
    public final synchronized Thread m98043j2() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f102120i.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* JADX INFO: renamed from: k2 */
    public final boolean m98044k2() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: l2 */
    public final boolean m98045l2() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: m2 */
    public final synchronized boolean m98046m2() {
        if (m98045l2()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: n2 */
    public final void m98047n2() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM97969a2;
        C20821b3.f102026a.m97782d(this);
        C20822c.m97783a();
        try {
            if (!m98046m2()) {
                if (zM97969a2) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo97954L1 = mo97954L1();
                if (jMo97954L1 == Long.MAX_VALUE) {
                    C20822c.m97783a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f102121j + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zM97969a2) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo97954L1 = C18912h.m91897i(jMo97954L1, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jMo97954L1 > 0) {
                    if (m98045l2()) {
                        if (zM97969a2) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        C20822c.m97783a();
                        LockSupport.parkNanos(this, jMo97954L1);
                    }
                }
            }
        } finally {
            _thread = null;
            m98042i2();
            C20822c.m97783a();
            if (!m97969a2()) {
                mo97818O1();
            }
        }
    }

    @Override // p766yo.AbstractC20869l1, p766yo.AbstractC20864k1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        return "DefaultExecutor";
    }
}
