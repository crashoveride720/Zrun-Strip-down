package p020ap;

import bo.InterfaceC2018i;
import p739xn.C20221e0;
import p766yo.C20868l0;

/* JADX INFO: renamed from: ap.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C1324t<E> extends C1312h<E> implements InterfaceC1325u<E> {
    public C1324t(InterfaceC2018i interfaceC2018i, InterfaceC1311g<E> interfaceC1311g) {
        super(interfaceC2018i, interfaceC1311g, true, true);
    }

    @Override // p766yo.AbstractC20812a
    /* JADX INFO: renamed from: S0 */
    public void mo7143S0(Throwable th2, boolean z10) {
        if (m7102W0().mo7023b(th2) || z10) {
            return;
        }
        C20868l0.m97957a(getContext(), th2);
    }

    @Override // p766yo.AbstractC20812a
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public void mo7144T0(C20221e0 c20221e0) {
        InterfaceC1328x.a.m7147a(m7102W0(), null, 1, null);
    }

    @Override // p766yo.AbstractC20812a, p766yo.C20855i2, p766yo.InterfaceC20820b2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // p020ap.InterfaceC1325u
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ InterfaceC1328x mo7146k() {
        return m7101V0();
    }
}
