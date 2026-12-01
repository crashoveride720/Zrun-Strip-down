package p766yo;

import p290dp.C13200m;
import p614rp.C18237m;
import p765yn.C20786i;

/* JADX INFO: renamed from: yo.k1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20864k1 extends AbstractC20858j0 {

    /* JADX INFO: renamed from: c */
    public long f102081c;

    /* JADX INFO: renamed from: d */
    public boolean f102082d;

    /* JADX INFO: renamed from: e */
    public C20786i<AbstractC20819b1<?>> f102083e;

    /* JADX INFO: renamed from: D1 */
    public static /* synthetic */ void m97945D1(AbstractC20864k1 abstractC20864k1, boolean z10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: decrementUseCount");
            return;
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC20864k1.m97947C1(z10);
    }

    /* JADX INFO: renamed from: I1 */
    public static /* synthetic */ void m97946I1(AbstractC20864k1 abstractC20864k1, boolean z10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: incrementUseCount");
            return;
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC20864k1.m97951H1(z10);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: A1 */
    public final AbstractC20858j0 mo70888A1(int i10, String str) {
        C13200m.m70901a(i10);
        return C13200m.m70902b(this, str);
    }

    /* JADX INFO: renamed from: C1 */
    public final void m97947C1(boolean z10) {
        long jM97948E1 = this.f102081c - m97948E1(z10);
        this.f102081c = jM97948E1;
        if (jM97948E1 <= 0 && this.f102082d) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: E1 */
    public final long m97948E1(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    /* JADX INFO: renamed from: F1 */
    public final void m97949F1(AbstractC20819b1<?> abstractC20819b1) {
        C20786i<AbstractC20819b1<?>> c20786i = this.f102083e;
        if (c20786i == null) {
            c20786i = new C20786i<>();
            this.f102083e = c20786i;
        }
        c20786i.addLast(abstractC20819b1);
    }

    /* JADX INFO: renamed from: G1 */
    public long mo97950G1() {
        C20786i<AbstractC20819b1<?>> c20786i = this.f102083e;
        return (c20786i == null || c20786i.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m97951H1(boolean z10) {
        this.f102081c += m97948E1(z10);
        if (z10) {
            return;
        }
        this.f102082d = true;
    }

    /* JADX INFO: renamed from: J1 */
    public final boolean m97952J1() {
        return this.f102081c >= m97948E1(true);
    }

    /* JADX INFO: renamed from: K1 */
    public final boolean m97953K1() {
        C20786i<AbstractC20819b1<?>> c20786i = this.f102083e;
        if (c20786i != null) {
            return c20786i.isEmpty();
        }
        return true;
    }

    /* JADX INFO: renamed from: L1 */
    public long mo97954L1() {
        return !m97955M1() ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: M1 */
    public final boolean m97955M1() {
        AbstractC20819b1<?> abstractC20819b1M97608w;
        C20786i<AbstractC20819b1<?>> c20786i = this.f102083e;
        if (c20786i == null || (abstractC20819b1M97608w = c20786i.m97608w()) == null) {
            return false;
        }
        abstractC20819b1M97608w.run();
        return true;
    }

    /* JADX INFO: renamed from: N1 */
    public boolean m97956N1() {
        return false;
    }

    public void shutdown() {
    }
}
