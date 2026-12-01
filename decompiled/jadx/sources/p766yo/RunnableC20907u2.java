package p766yo;

import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.u2 */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC20907u2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final AbstractC20858j0 f102129a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20867l<C20221e0> f102130b;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC20907u2(AbstractC20858j0 abstractC20858j0, InterfaceC20867l<? super C20221e0> interfaceC20867l) {
        this.f102129a = abstractC20858j0;
        this.f102130b = interfaceC20867l;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f102130b.mo75286p(this.f102129a, C20221e0.f100007a);
    }
}
