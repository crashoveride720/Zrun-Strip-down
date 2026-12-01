package p338fp;

import bo.InterfaceC2018i;
import java.util.concurrent.Executor;
import p766yo.AbstractC20894r1;

/* JADX INFO: renamed from: fp.f */
/* JADX INFO: loaded from: classes5.dex */
public class C13789f extends AbstractC20894r1 {

    /* JADX INFO: renamed from: d */
    public final int f76728d;

    /* JADX INFO: renamed from: e */
    public final int f76729e;

    /* JADX INFO: renamed from: f */
    public final long f76730f;

    /* JADX INFO: renamed from: g */
    public final String f76731g;

    /* JADX INFO: renamed from: h */
    public ExecutorC13784a f76732h = m73221D1();

    public C13789f(int i10, int i11, long j10, String str) {
        this.f76728d = i10;
        this.f76729e = i11;
        this.f76730f = j10;
        this.f76731g = str;
    }

    @Override // p766yo.AbstractC20894r1
    /* JADX INFO: renamed from: C1 */
    public Executor mo73219C1() {
        return this.f76732h;
    }

    /* JADX INFO: renamed from: D1 */
    public final ExecutorC13784a m73221D1() {
        return new ExecutorC13784a(this.f76728d, this.f76729e, this.f76730f, this.f76731g);
    }

    /* JADX INFO: renamed from: E1 */
    public final void m73222E1(Runnable runnable, boolean z10, boolean z11) {
        this.f76732h.m73185F(runnable, z10, z11);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        ExecutorC13784a.m73177P(this.f76732h, runnable, false, false, 6, null);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: x1 */
    public void mo70894x1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        ExecutorC13784a.m73177P(this.f76732h, runnable, false, true, 2, null);
    }
}
