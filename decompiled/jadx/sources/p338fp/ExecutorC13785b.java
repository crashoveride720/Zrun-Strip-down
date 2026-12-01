package p338fp;

import bo.C2019j;
import bo.InterfaceC2018i;
import java.util.concurrent.Executor;
import p290dp.C13187f0;
import p290dp.C13191h0;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20894r1;
import to.C18912h;

/* JADX INFO: renamed from: fp.b */
/* JADX INFO: loaded from: classes5.dex */
public final class ExecutorC13785b extends AbstractC20894r1 implements Executor {

    /* JADX INFO: renamed from: d */
    public static final ExecutorC13785b f76724d = new ExecutorC13785b();

    /* JADX INFO: renamed from: e */
    public static final AbstractC20858j0 f76725e = AbstractC20858j0.m97934B1(C13794k.f76742c, C13191h0.m70862e("kotlinx.coroutines.io.parallelism", C18912h.m91892d(64, C13187f0.m70847a()), 0, 0, 12, null), null, 2, null);

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: A1 */
    public AbstractC20858j0 mo70888A1(int i10, String str) {
        return C13794k.f76742c.mo70888A1(i10, str);
    }

    @Override // p766yo.AbstractC20894r1
    /* JADX INFO: renamed from: C1 */
    public Executor mo73219C1() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        mo70893w1(C2019j.f9277a, runnable);
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        f76725e.mo70893w1(interfaceC2018i, runnable);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: x1 */
    public void mo70894x1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        f76725e.mo70894x1(interfaceC2018i, runnable);
    }
}
