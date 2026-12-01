package mp;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.InterfaceC15538d;
import mo.C16245a;
import no.InterfaceC16567l;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C16361y<T> implements InterfaceC16344t2<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16567l<InterfaceC15538d<?>, InterfaceC14675b<T>> f85590a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<Class<?>, C16307m<T>> f85591b;

    /* JADX WARN: Multi-variable type inference failed */
    public C16361y(InterfaceC16567l<? super InterfaceC15538d<?>, ? extends InterfaceC14675b<T>> interfaceC16567l) {
        interfaceC16567l.getClass();
        this.f85590a = interfaceC16567l;
        this.f85591b = new ConcurrentHashMap<>();
    }

    @Override // mp.InterfaceC16344t2
    /* JADX INFO: renamed from: a */
    public InterfaceC14675b<T> mo82423a(InterfaceC15538d<Object> interfaceC15538d) {
        C16307m<T> c16307mPutIfAbsent;
        interfaceC15538d.getClass();
        ConcurrentHashMap<Class<?>, C16307m<T>> concurrentHashMap = this.f85591b;
        Class<?> clsM82145a = C16245a.m82145a(interfaceC15538d);
        C16307m<T> c16307m = concurrentHashMap.get(clsM82145a);
        if (c16307m == null && (c16307mPutIfAbsent = concurrentHashMap.putIfAbsent(clsM82145a, (c16307m = new C16307m<>(this.f85590a.invoke(interfaceC15538d))))) != null) {
            c16307m = c16307mPutIfAbsent;
        }
        return c16307m.f85517a;
    }
}
