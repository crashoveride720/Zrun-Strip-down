package p290dp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import p314eo.InterfaceC13434e;
import p766yo.AbstractC20812a;
import p766yo.C20823c0;

/* JADX INFO: renamed from: dp.a0 */
/* JADX INFO: loaded from: classes5.dex */
public class C13177a0<T> extends AbstractC20812a<T> implements InterfaceC13434e {

    /* JADX INFO: renamed from: d */
    public final InterfaceC2014e<T> f74276d;

    /* JADX WARN: Multi-variable type inference failed */
    public C13177a0(InterfaceC2018i interfaceC2018i, InterfaceC2014e<? super T> interfaceC2014e) {
        super(interfaceC2018i, true, true);
        this.f74276d = interfaceC2014e;
    }

    @Override // p766yo.AbstractC20812a
    /* JADX INFO: renamed from: R0 */
    public void mo70814R0(Object obj) {
        InterfaceC2014e<T> interfaceC2014e = this.f74276d;
        interfaceC2014e.resumeWith(C20823c0.m97784a(obj, interfaceC2014e));
    }

    /* JADX INFO: renamed from: V0 */
    public void mo70815V0() {
    }

    @Override // p314eo.InterfaceC13434e
    public final InterfaceC13434e getCallerFrame() {
        InterfaceC2014e<T> interfaceC2014e = this.f74276d;
        if (interfaceC2014e instanceof InterfaceC13434e) {
            return (InterfaceC13434e) interfaceC2014e;
        }
        return null;
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: k0 */
    public final boolean mo70816k0() {
        return true;
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: y */
    public void mo70817y(Object obj) {
        C13194j.m70876b(C2523b.m10686c(this.f74276d), C20823c0.m97784a(obj, this.f74276d));
    }
}
