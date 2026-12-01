package kg;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: kg.a0 */
/* JADX INFO: loaded from: classes4.dex */
public class C15345a0<K, V> extends AbstractC15354d0<K, V> implements InterfaceC15375k0<K, V> {

    /* JADX INFO: renamed from: kg.a0$a */
    public static final class a<K, V> extends AbstractC15354d0.c<K, V> {
        /* JADX INFO: renamed from: e */
        public C15345a0<K, V> m79318e() {
            return (C15345a0) super.m79438a();
        }

        /* JADX INFO: renamed from: f */
        public a<K, V> m79319f(K k10, V v10) {
            super.m79441d(k10, v10);
            return this;
        }
    }

    public C15345a0(AbstractC15348b0<K, AbstractC15407z<V>> abstractC15348b0, int i10) {
        super(abstractC15348b0, i10);
    }

    /* JADX INFO: renamed from: u */
    public static <K, V> a<K, V> m79314u() {
        return new a<>();
    }

    /* JADX INFO: renamed from: v */
    public static <K, V> C15345a0<K, V> m79315v(Collection<? extends Map.Entry<K, AbstractC15403x.b<V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m79316x();
        }
        AbstractC15348b0.a aVar = new AbstractC15348b0.a(collection.size());
        int size = 0;
        for (Map.Entry<K, AbstractC15403x.b<V>> entry : collection) {
            K key = entry.getKey();
            AbstractC15407z.a aVar2 = (AbstractC15407z.a) entry.getValue();
            AbstractC15407z abstractC15407zM79747m = comparator == null ? aVar2.m79747m() : aVar2.m79748n(comparator);
            aVar.mo79352f(key, abstractC15407zM79747m);
            size += abstractC15407zM79747m.size();
        }
        return new C15345a0<>(aVar.mo79349c(), size);
    }

    /* JADX INFO: renamed from: x */
    public static <K, V> C15345a0<K, V> m79316x() {
        return C15391r.f83092g;
    }

    @Override // kg.InterfaceC15386o0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC15407z<V> get(K k10) {
        AbstractC15407z<V> abstractC15407z = (AbstractC15407z) this.f82981e.get(k10);
        return abstractC15407z == null ? AbstractC15407z.m79719C() : abstractC15407z;
    }
}
