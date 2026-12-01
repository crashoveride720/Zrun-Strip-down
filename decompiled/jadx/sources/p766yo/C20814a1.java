package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p290dp.C13177a0;
import p290dp.C13194j;
import p614rp.C18248r0;

/* JADX INFO: renamed from: yo.a1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20814a1<T> extends C13177a0<T> {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f102021e = AtomicIntegerFieldUpdater.newUpdater(C20814a1.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public C20814a1(InterfaceC2018i interfaceC2018i, InterfaceC2014e<? super T> interfaceC2014e) {
        super(interfaceC2018i, interfaceC2014e);
    }

    /* JADX INFO: renamed from: Y0 */
    private final boolean m97763Y0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102021e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                C18248r0.m88772a("Already resumed");
                return false;
            }
        } while (!f102021e.compareAndSet(this, 0, 2));
        return true;
    }

    /* JADX INFO: renamed from: Z0 */
    private final boolean m97764Z0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102021e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                C18248r0.m88772a("Already suspended");
                return false;
            }
        } while (!f102021e.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // p290dp.C13177a0, p766yo.AbstractC20812a
    /* JADX INFO: renamed from: R0 */
    public void mo70814R0(Object obj) {
        if (m97763Y0()) {
            return;
        }
        C13194j.m70876b(C2523b.m10686c(this.f74276d), C20823c0.m97784a(obj, this.f74276d));
    }

    /* JADX INFO: renamed from: W0 */
    public final Object m97765W0() {
        if (m97764Z0()) {
            return C2524c.m10689f();
        }
        Object objM97944h = C20860j2.m97944h(m97900Y());
        if (objM97944h instanceof C20813a0) {
            throw ((C20813a0) objM97944h).f102020a;
        }
        return objM97944h;
    }

    @Override // p290dp.C13177a0, p766yo.C20855i2
    /* JADX INFO: renamed from: y */
    public void mo70817y(Object obj) {
        mo70814R0(obj);
    }
}
