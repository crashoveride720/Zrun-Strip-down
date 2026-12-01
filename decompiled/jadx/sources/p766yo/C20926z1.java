package p766yo;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.z1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20926z1 extends AbstractC20845g2 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f102142f = AtomicIntegerFieldUpdater.newUpdater(C20926z1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e */
    public final InterfaceC16567l<Throwable, C20221e0> f102143e;

    /* JADX WARN: Multi-variable type inference failed */
    public C20926z1(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        this.f102143e = interfaceC16567l;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: v */
    public boolean mo97766v() {
        return true;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: w */
    public void mo97767w(Throwable th2) {
        if (f102142f.compareAndSet(this, 0, 1)) {
            this.f102143e.invoke(th2);
        }
    }
}
