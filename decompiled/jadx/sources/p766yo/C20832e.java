package p766yo;

import bo.InterfaceC2018i;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: yo.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C20832e<T> extends AbstractC20812a<T> {

    /* JADX INFO: renamed from: d */
    public final Thread f102036d;

    /* JADX INFO: renamed from: e */
    public final AbstractC20864k1 f102037e;

    public C20832e(InterfaceC2018i interfaceC2018i, Thread thread, AbstractC20864k1 abstractC20864k1) {
        super(interfaceC2018i, true, true);
        this.f102036d = thread;
        this.f102037e = abstractC20864k1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: V0 */
    public final T m97802V0() throws Throwable {
        C20822c.m97783a();
        try {
            AbstractC20864k1 abstractC20864k1 = this.f102037e;
            if (abstractC20864k1 != null) {
                AbstractC20864k1.m97946I1(abstractC20864k1, false, 1, null);
            }
            while (true) {
                try {
                    AbstractC20864k1 abstractC20864k2 = this.f102037e;
                    long jMo97954L1 = abstractC20864k2 != null ? abstractC20864k2.mo97954L1() : Long.MAX_VALUE;
                    if (mo97773g()) {
                        break;
                    }
                    C20822c.m97783a();
                    LockSupport.parkNanos(this, jMo97954L1);
                    if (Thread.interrupted()) {
                        m97873B(new InterruptedException());
                    }
                } catch (Throwable th2) {
                    AbstractC20864k1 abstractC20864k3 = this.f102037e;
                    if (abstractC20864k3 != null) {
                        AbstractC20864k1.m97945D1(abstractC20864k3, false, 1, null);
                    }
                    throw th2;
                }
            }
            AbstractC20864k1 abstractC20864k4 = this.f102037e;
            if (abstractC20864k4 != null) {
                AbstractC20864k1.m97945D1(abstractC20864k4, false, 1, null);
            }
            C20822c.m97783a();
            T t10 = (T) C20860j2.m97944h(m97900Y());
            C20813a0 c20813a0 = t10 instanceof C20813a0 ? (C20813a0) t10 : null;
            if (c20813a0 == null) {
                return t10;
            }
            throw c20813a0.f102020a;
        } catch (Throwable th3) {
            C20822c.m97783a();
            throw th3;
        }
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: k0 */
    public boolean mo70816k0() {
        return true;
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: y */
    public void mo70817y(Object obj) {
        if (C15526s.m79938b(Thread.currentThread(), this.f102036d)) {
            return;
        }
        Thread thread = this.f102036d;
        C20822c.m97783a();
        LockSupport.unpark(thread);
    }
}
