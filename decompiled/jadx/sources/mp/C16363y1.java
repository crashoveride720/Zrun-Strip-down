package mp;

import kp.C15554a;
import kp.C15564k;
import kp.InterfaceC15559f;
import no.InterfaceC16567l;
import p399ip.InterfaceC14675b;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20238t;

/* JADX INFO: renamed from: mp.y1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16363y1<K, V> extends AbstractC16366z0<K, V, C20232n<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC15559f f85593c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16363y1(final InterfaceC14675b<K> interfaceC14675b, final InterfaceC14675b<V> interfaceC14675b2) {
        super(interfaceC14675b, interfaceC14675b2, null);
        interfaceC14675b.getClass();
        interfaceC14675b2.getClass();
        this.f85593c = C15564k.m80001c("kotlin.Pair", new InterfaceC15559f[0], new InterfaceC16567l() { // from class: mp.x1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16363y1.m82454g(interfaceC14675b, interfaceC14675b2, (C15554a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m82454g(InterfaceC14675b interfaceC14675b, InterfaceC14675b interfaceC14675b2, C15554a c15554a) {
        c15554a.getClass();
        C15554a.m79972b(c15554a, "first", interfaceC14675b.getDescriptor(), null, false, 12, null);
        C15554a.m79972b(c15554a, "second", interfaceC14675b2.getDescriptor(), null, false, 12, null);
        return C20221e0.f100007a;
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85593c;
    }

    @Override // mp.AbstractC16366z0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public K mo82314b(C20232n<? extends K, ? extends V> c20232n) {
        c20232n.getClass();
        return c20232n.m95608c();
    }

    @Override // mp.AbstractC16366z0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public V mo82315d(C20232n<? extends K, ? extends V> c20232n) {
        c20232n.getClass();
        return c20232n.m95609d();
    }

    @Override // mp.AbstractC16366z0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C20232n<K, V> mo82316f(K k10, V v10) {
        return C20238t.m95628a(k10, v10);
    }
}
