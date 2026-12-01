package p766yo;

import bo.InterfaceC2018i;

/* JADX INFO: renamed from: yo.z0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20925z0 extends Exception {

    /* JADX INFO: renamed from: a */
    public final Throwable f102141a;

    public C20925z0(Throwable th2, AbstractC20858j0 abstractC20858j0, InterfaceC2018i interfaceC2018i) {
        super("Coroutine dispatcher " + abstractC20858j0 + " threw an exception, context = " + interfaceC2018i, th2);
        this.f102141a = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f102141a;
    }
}
