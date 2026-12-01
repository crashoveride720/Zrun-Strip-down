package p766yo;

import bo.InterfaceC2014e;
import co.C2524c;

/* JADX INFO: renamed from: yo.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C20912w<T> extends C20855i2 implements InterfaceC20908v<T> {
    public C20912w(InterfaceC20820b2 interfaceC20820b2) {
        super(true);
        m97902h0(interfaceC20820b2);
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: T */
    public boolean mo97801T() {
        return true;
    }

    @Override // p766yo.InterfaceC20908v
    /* JADX INFO: renamed from: e0 */
    public boolean mo98055e0(Throwable th2) {
        return m97908p0(new C20813a0(th2, false, 2, null));
    }

    @Override // p766yo.InterfaceC20908v
    /* JADX INFO: renamed from: f0 */
    public boolean mo98056f0(T t10) {
        return m97908p0(t10);
    }

    @Override // p766yo.InterfaceC20905u0
    /* JADX INFO: renamed from: n */
    public T mo76750n() {
        return (T) m97891O();
    }

    @Override // p766yo.InterfaceC20905u0
    /* JADX INFO: renamed from: o0 */
    public Object mo76751o0(InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        Object objM97916z = m97916z(interfaceC2014e);
        C2524c.m10689f();
        return objM97916z;
    }
}
