package p766yo;

import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.a2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20815a2 extends AbstractC20845g2 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC16567l<Throwable, C20221e0> f102022e;

    /* JADX WARN: Multi-variable type inference failed */
    public C20815a2(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        this.f102022e = interfaceC16567l;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: v */
    public boolean mo97766v() {
        return false;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: w */
    public void mo97767w(Throwable th2) {
        this.f102022e.invoke(th2);
    }
}
