package p765yn;

import java.util.Iterator;
import no.InterfaceC16556a;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: yn.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20783g0<T> implements Iterable<C20781f0<? extends T>>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a<Iterator<T>> f102005a;

    /* JADX WARN: Multi-variable type inference failed */
    public C20783g0(InterfaceC16556a<? extends Iterator<? extends T>> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f102005a = interfaceC16556a;
    }

    @Override // java.lang.Iterable
    public Iterator<C20781f0<T>> iterator() {
        return new C20785h0(this.f102005a.invoke());
    }
}
