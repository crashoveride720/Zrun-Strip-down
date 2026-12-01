package p267cp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import p314eo.InterfaceC13434e;

/* JADX INFO: renamed from: cp.a0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12879a0<T> implements InterfaceC2014e<T>, InterfaceC13434e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2014e<T> f73062a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2018i f73063b;

    /* JADX WARN: Multi-variable type inference failed */
    public C12879a0(InterfaceC2014e<? super T> interfaceC2014e, InterfaceC2018i interfaceC2018i) {
        this.f73062a = interfaceC2014e;
        this.f73063b = interfaceC2018i;
    }

    @Override // p314eo.InterfaceC13434e
    public InterfaceC13434e getCallerFrame() {
        InterfaceC2014e<T> interfaceC2014e = this.f73062a;
        if (interfaceC2014e instanceof InterfaceC13434e) {
            return (InterfaceC13434e) interfaceC2014e;
        }
        return null;
    }

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        return this.f73063b;
    }

    @Override // bo.InterfaceC2014e
    public void resumeWith(Object obj) {
        this.f73062a.resumeWith(obj);
    }
}
