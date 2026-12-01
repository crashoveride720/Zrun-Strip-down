package p766yo;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: yo.t1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20902t1 {
    /* JADX INFO: renamed from: a */
    public static final Executor m98052a(AbstractC20858j0 abstractC20858j0) {
        Executor executorMo73219C1;
        AbstractC20894r1 abstractC20894r1 = abstractC20858j0 instanceof AbstractC20894r1 ? (AbstractC20894r1) abstractC20858j0 : null;
        return (abstractC20894r1 == null || (executorMo73219C1 = abstractC20894r1.mo73219C1()) == null) ? new ExecutorC20829d1(abstractC20858j0) : executorMo73219C1;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC20858j0 m98053b(Executor executor) {
        AbstractC20858j0 abstractC20858j0;
        ExecutorC20829d1 executorC20829d1 = executor instanceof ExecutorC20829d1 ? (ExecutorC20829d1) executor : null;
        return (executorC20829d1 == null || (abstractC20858j0 = executorC20829d1.f102033a) == null) ? new C20898s1(executor) : abstractC20858j0;
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC20894r1 m98054c(ExecutorService executorService) {
        return new C20898s1(executorService);
    }
}
