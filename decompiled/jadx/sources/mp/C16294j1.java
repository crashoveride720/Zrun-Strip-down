package mp;

import java.util.Map;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15566m;
import kp.C15554a;
import kp.C15564k;
import kp.InterfaceC15559f;
import no.InterfaceC16567l;
import p399ip.InterfaceC14675b;
import p527oo.InterfaceC16999a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: mp.j1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16294j1<K, V> extends AbstractC16366z0<K, V, Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC15559f f85498c;

    /* JADX INFO: renamed from: mp.j1$a */
    public static final class a<K, V> implements Map.Entry<K, V>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final K f85499a;

        /* JADX INFO: renamed from: b */
        public final V f85500b;

        public a(K k10, V v10) {
            this.f85499a = k10;
            this.f85500b = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f85499a, aVar.f85499a) && C15526s.m79938b(this.f85500b, aVar.f85500b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f85499a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f85500b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f85499a;
            int iHashCode = (k10 == null ? 0 : k10.hashCode()) * 31;
            V v10 = this.f85500b;
            return iHashCode + (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + this.f85499a + ", value=" + this.f85500b + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16294j1(final InterfaceC14675b<K> interfaceC14675b, final InterfaceC14675b<V> interfaceC14675b2) {
        super(interfaceC14675b, interfaceC14675b2, null);
        interfaceC14675b.getClass();
        interfaceC14675b2.getClass();
        this.f85498c = C15564k.m80002d("kotlin.collections.Map.Entry", AbstractC15566m.c.f83420a, new InterfaceC15559f[0], new InterfaceC16567l() { // from class: mp.i1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16294j1.m82313g(interfaceC14675b, interfaceC14675b2, (C15554a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m82313g(InterfaceC14675b interfaceC14675b, InterfaceC14675b interfaceC14675b2, C15554a c15554a) {
        c15554a.getClass();
        C15554a.m79972b(c15554a, "key", interfaceC14675b.getDescriptor(), null, false, 12, null);
        C15554a.m79972b(c15554a, "value", interfaceC14675b2.getDescriptor(), null, false, 12, null);
        return C20221e0.f100007a;
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85498c;
    }

    @Override // mp.AbstractC16366z0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public K mo82314b(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        return entry.getKey();
    }

    @Override // mp.AbstractC16366z0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public V mo82315d(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        return entry.getValue();
    }

    @Override // mp.AbstractC16366z0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> mo82316f(K k10, V v10) {
        return new a(k10, v10);
    }
}
