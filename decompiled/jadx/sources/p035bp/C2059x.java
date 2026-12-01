package p035bp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import p020ap.EnumC1304a;
import p267cp.InterfaceC12897q;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: bp.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C2059x<T> implements InterfaceC2021a0<T>, InterfaceC2026d, InterfaceC12897q<T> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2021a0<T> f9480a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20820b2 f9481b;

    /* JADX WARN: Multi-variable type inference failed */
    public C2059x(InterfaceC2021a0<? extends T> interfaceC2021a0, InterfaceC20820b2 interfaceC20820b2) {
        this.f9480a = interfaceC2021a0;
        this.f9481b = interfaceC20820b2;
    }

    @Override // p035bp.InterfaceC2021a0, p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<?> interfaceC2014e) {
        return this.f9480a.mo1397a(interfaceC2028e, interfaceC2014e);
    }

    @Override // p267cp.InterfaceC12897q
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<T> mo8668c(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return C2025c0.m8679e(this, interfaceC2018i, i10, enumC1304a);
    }
}
