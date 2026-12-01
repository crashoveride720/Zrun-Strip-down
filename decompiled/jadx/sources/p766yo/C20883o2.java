package p766yo;

import bo.AbstractC2010a;
import bo.InterfaceC2014e;
import java.util.concurrent.CancellationException;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.o2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20883o2 extends AbstractC2010a implements InterfaceC20820b2 {

    /* JADX INFO: renamed from: b */
    public static final C20883o2 f102108b = new C20883o2();

    public C20883o2() {
        super(InterfaceC20820b2.f102024q1);
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: D */
    public Object mo76746D(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: F */
    public CancellationException mo76747F() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p766yo.InterfaceC20820b2, p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: e */
    public void mo7028e(CancellationException cancellationException) {
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: g1 */
    public InterfaceC20896s mo76748g1(InterfaceC20904u interfaceC20904u) {
        return C20887p2.f102116a;
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: h1 */
    public InterfaceC20844g1 mo76749h1(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        return C20887p2.f102116a;
    }

    @Override // p766yo.InterfaceC20820b2
    public boolean isActive() {
        return true;
    }

    @Override // p766yo.InterfaceC20820b2
    public boolean isCancelled() {
        return false;
    }

    @Override // p766yo.InterfaceC20820b2
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: x0 */
    public InterfaceC20844g1 mo76752x0(boolean z10, boolean z11, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        return C20887p2.f102116a;
    }
}
