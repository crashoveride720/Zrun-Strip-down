package p766yo;

import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.k */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC20862k extends InterfaceC20891q2 {

    /* JADX INFO: renamed from: yo.k$a */
    public static final class a implements InterfaceC20862k {

        /* JADX INFO: renamed from: a */
        public final InterfaceC16567l<Throwable, C20221e0> f102078a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
            this.f102078a = interfaceC16567l;
        }

        @Override // p766yo.InterfaceC20862k
        /* JADX INFO: renamed from: b */
        public void mo74045b(Throwable th2) {
            this.f102078a.invoke(th2);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + C20893r0.m98038a(this.f102078a) + '@' + C20893r0.m98039b(this) + ']';
        }
    }

    /* JADX INFO: renamed from: b */
    void mo74045b(Throwable th2);
}
