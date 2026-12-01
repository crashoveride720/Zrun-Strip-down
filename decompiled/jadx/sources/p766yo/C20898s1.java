package p766yo;

import bo.InterfaceC2018i;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p290dp.C13176a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.s1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20898s1 extends AbstractC20894r1 implements InterfaceC20913w0 {

    /* JADX INFO: renamed from: d */
    public final Executor f102122d;

    public C20898s1(Executor executor) {
        this.f102122d = executor;
        C13176a.m70813a(mo73219C1());
    }

    @Override // p766yo.AbstractC20894r1
    /* JADX INFO: renamed from: C1 */
    public Executor mo73219C1() {
        return this.f102122d;
    }

    /* JADX INFO: renamed from: D1 */
    public final void m98048D1(InterfaceC2018i interfaceC2018i, RejectedExecutionException rejectedExecutionException) {
        C20835e2.m97809c(interfaceC2018i, C20886p1.m98034a("The task was rejected", rejectedExecutionException));
    }

    /* JADX INFO: renamed from: E1 */
    public final ScheduledFuture<?> m98049E1(ScheduledExecutorService scheduledExecutorService, Runnable runnable, InterfaceC2018i interfaceC2018i, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            m98048D1(interfaceC2018i, e10);
            return null;
        }
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: I0 */
    public InterfaceC20844g1 mo70890I0(long j10, Runnable runnable, InterfaceC2018i interfaceC2018i) {
        long j11;
        Runnable runnable2;
        InterfaceC2018i interfaceC2018i2;
        Executor executorMo73219C1 = mo73219C1();
        ScheduledFuture<?> scheduledFutureM98049E1 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo73219C1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo73219C1 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            runnable2 = runnable;
            interfaceC2018i2 = interfaceC2018i;
            scheduledFutureM98049E1 = m98049E1(scheduledExecutorService, runnable2, interfaceC2018i2, j11);
        } else {
            j11 = j10;
            runnable2 = runnable;
            interfaceC2018i2 = interfaceC2018i;
        }
        return scheduledFutureM98049E1 != null ? new C20839f1(scheduledFutureM98049E1) : RunnableC20897s0.f102120i.mo70890I0(j11, runnable2, interfaceC2018i2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorMo73219C1 = mo73219C1();
        ExecutorService executorService = executorMo73219C1 instanceof ExecutorService ? (ExecutorService) executorMo73219C1 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C20898s1) && ((C20898s1) obj).mo73219C1() == mo73219C1();
    }

    public int hashCode() {
        return System.identityHashCode(mo73219C1());
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: p0 */
    public void mo70892p0(long j10, InterfaceC20867l<? super C20221e0> interfaceC20867l) {
        long j11;
        Executor executorMo73219C1 = mo73219C1();
        ScheduledFuture<?> scheduledFutureM98049E1 = null;
        ScheduledExecutorService scheduledExecutorService = executorMo73219C1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorMo73219C1 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            scheduledFutureM98049E1 = m98049E1(scheduledExecutorService, new RunnableC20907u2(this, interfaceC20867l), interfaceC20867l.getContext(), j11);
        } else {
            j11 = j10;
        }
        if (scheduledFutureM98049E1 != null) {
            C20884p.m98030c(interfaceC20867l, new C20857j(scheduledFutureM98049E1));
        } else {
            RunnableC20897s0.f102120i.mo70892p0(j11, interfaceC20867l);
        }
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        return mo73219C1().toString();
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        try {
            Executor executorMo73219C1 = mo73219C1();
            C20822c.m97783a();
            executorMo73219C1.execute(runnable);
        } catch (RejectedExecutionException e10) {
            C20822c.m97783a();
            m98048D1(interfaceC2018i, e10);
            C20834e1.m97804b().mo70893w1(interfaceC2018i, runnable);
        }
    }
}
