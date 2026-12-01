package p766yo;

import bo.C2019j;
import java.util.concurrent.Executor;
import p290dp.C13194j;

/* JADX INFO: renamed from: yo.d1 */
/* JADX INFO: loaded from: classes5.dex */
public final class ExecutorC20829d1 implements Executor {

    /* JADX INFO: renamed from: a */
    public final AbstractC20858j0 f102033a;

    public ExecutorC20829d1(AbstractC20858j0 abstractC20858j0) {
        this.f102033a = abstractC20858j0;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        AbstractC20858j0 abstractC20858j0 = this.f102033a;
        C2019j c2019j = C2019j.f9277a;
        if (C13194j.m70878d(abstractC20858j0, c2019j)) {
            C13194j.m70877c(this.f102033a, c2019j, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f102033a.toString();
    }
}
