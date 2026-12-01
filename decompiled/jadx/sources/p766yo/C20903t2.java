package p766yo;

import bo.InterfaceC2014e;
import p739xn.C20221e0;
import p739xn.C20233o;

/* JADX INFO: renamed from: yo.t2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20903t2 extends AbstractC20845g2 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC2014e<C20221e0> f102127e;

    /* JADX WARN: Multi-variable type inference failed */
    public C20903t2(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        this.f102127e = interfaceC2014e;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: v */
    public boolean mo97766v() {
        return false;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: w */
    public void mo97767w(Throwable th2) {
        InterfaceC2014e<C20221e0> interfaceC2014e = this.f102127e;
        C20233o.a aVar = C20233o.f100018b;
        interfaceC2014e.resumeWith(C20233o.m95611b(C20221e0.f100007a));
    }
}
