package p766yo;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p687vo.C19620j0;

/* JADX INFO: renamed from: yo.c3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20826c3 extends AbstractC20845g2 {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f102029g = AtomicIntegerFieldUpdater.newUpdater(C20826c3.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: e */
    public final Thread f102030e = Thread.currentThread();

    /* JADX INFO: renamed from: f */
    public InterfaceC20844g1 f102031f;

    /* JADX INFO: renamed from: A */
    public final Void m97794A(int i10) {
        throw new IllegalStateException(("Illegal state " + i10).toString());
    }

    /* JADX INFO: renamed from: B */
    public final void m97795B(InterfaceC20820b2 interfaceC20820b2) {
        int i10;
        this.f102031f = C20840f2.m97828j(interfaceC20820b2, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102029g;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2 || i10 == 3) {
                    return;
                }
                m97794A(i10);
                C19620j0.m93943a();
                return;
            }
        } while (!f102029g.compareAndSet(this, i10, 0));
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: v */
    public boolean mo97766v() {
        return true;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: w */
    public void mo97767w(Throwable th2) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102029g;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return;
                }
                m97794A(i10);
                C19620j0.m93943a();
                return;
            }
        } while (!f102029g.compareAndSet(this, i10, 2));
        this.f102030e.interrupt();
        f102029g.set(this, 3);
    }

    /* JADX INFO: renamed from: y */
    public final void m97796y() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102029g;
        while (true) {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m97794A(i10);
                        C19620j0.m93943a();
                        return;
                    }
                }
            } else if (f102029g.compareAndSet(this, i10, 1)) {
                InterfaceC20844g1 interfaceC20844g1 = this.f102031f;
                if (interfaceC20844g1 != null) {
                    interfaceC20844g1.mo8674c();
                    return;
                }
                return;
            }
        }
    }
}
