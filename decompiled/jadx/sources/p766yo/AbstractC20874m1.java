package p766yo;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: yo.m1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20874m1 extends AbstractC20864k1 {
    /* JADX INFO: renamed from: O1 */
    public abstract Thread mo97818O1();

    /* JADX INFO: renamed from: P1 */
    public void mo97981P1(long j10, AbstractC20869l1.c cVar) {
        RunnableC20897s0.f102120i.m97972d2(j10, cVar);
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m97982Q1() {
        Thread threadMo97818O1 = mo97818O1();
        if (Thread.currentThread() != threadMo97818O1) {
            C20822c.m97783a();
            LockSupport.unpark(threadMo97818O1);
        }
    }
}
