package p020ap;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.concurrent.CancellationException;
import p739xn.C20221e0;
import p766yo.AbstractC20812a;
import p766yo.C20825c2;
import p766yo.C20855i2;

/* JADX INFO: renamed from: ap.h */
/* JADX INFO: loaded from: classes5.dex */
public class C1312h<E> extends AbstractC20812a<C20221e0> implements InterfaceC1311g<E> {

    /* JADX INFO: renamed from: d */
    public final InterfaceC1311g<E> f6201d;

    public C1312h(InterfaceC2018i interfaceC2018i, InterfaceC1311g<E> interfaceC1311g, boolean z10, boolean z11) {
        super(interfaceC2018i, z10, z11);
        this.f6201d = interfaceC1311g;
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: E */
    public void mo7100E(Throwable th2) {
        CancellationException cancellationExceptionM97867K0 = C20855i2.m97867K0(this, th2, null, 1, null);
        this.f6201d.mo7028e(cancellationExceptionM97867K0);
        m97873B(cancellationExceptionM97867K0);
    }

    /* JADX INFO: renamed from: V0 */
    public final InterfaceC1311g<E> m7101V0() {
        return this;
    }

    /* JADX INFO: renamed from: W0 */
    public final InterfaceC1311g<E> m7102W0() {
        return this.f6201d;
    }

    @Override // p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: a */
    public Object mo7021a(E e10) {
        return this.f6201d.mo7021a(e10);
    }

    @Override // p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: b */
    public boolean mo7023b(Throwable th2) {
        return this.f6201d.mo7023b(th2);
    }

    @Override // p766yo.C20855i2, p766yo.InterfaceC20820b2, p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: e */
    public final void mo7028e(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C20825c2(mo97754I(), null, this);
        }
        mo7100E(cancellationException);
    }

    @Override // p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: f */
    public Object mo7030f(InterfaceC2014e<? super C1315k<? extends E>> interfaceC2014e) {
        Object objMo7030f = this.f6201d.mo7030f(interfaceC2014e);
        C2524c.m10689f();
        return objMo7030f;
    }

    @Override // p020ap.InterfaceC1327w
    public InterfaceC1313i<E> iterator() {
        return this.f6201d.iterator();
    }

    @Override // p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: r */
    public Object mo7044r() {
        return this.f6201d.mo7044r();
    }

    @Override // p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: s */
    public Object mo7046s(InterfaceC2014e<? super E> interfaceC2014e) {
        return this.f6201d.mo7046s(interfaceC2014e);
    }

    @Override // p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: t */
    public Object mo7048t(E e10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return this.f6201d.mo7048t(e10, interfaceC2014e);
    }
}
