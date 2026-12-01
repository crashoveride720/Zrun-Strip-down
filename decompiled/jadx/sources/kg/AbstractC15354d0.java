package kg;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: kg.d0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15354d0<K, V> extends AbstractC15368i<K, V> implements Serializable {

    /* JADX INFO: renamed from: e */
    public final transient AbstractC15348b0<K, ? extends AbstractC15403x<V>> f82981e;

    /* JADX INFO: renamed from: f */
    public final transient int f82982f;

    /* JADX INFO: renamed from: kg.d0$a */
    public class a extends AbstractC15379l1<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public final Iterator<? extends Map.Entry<K, ? extends AbstractC15403x<V>>> f82983a;

        /* JADX INFO: renamed from: b */
        public K f82984b = null;

        /* JADX INFO: renamed from: c */
        public Iterator<V> f82985c = C15372j0.m79532g();

        public a() {
            this.f82983a = AbstractC15354d0.this.f82981e.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.f82985c.hasNext()) {
                Map.Entry<K, ? extends AbstractC15403x<V>> next = this.f82983a.next();
                this.f82984b = next.getKey();
                this.f82985c = next.getValue().iterator();
            }
            K k10 = this.f82984b;
            Objects.requireNonNull(k10);
            return C15384n0.m79635d(k10, this.f82985c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82985c.hasNext() || this.f82983a.hasNext();
        }
    }

    /* JADX INFO: renamed from: kg.d0$b */
    public class b extends AbstractC15379l1<V> {

        /* JADX INFO: renamed from: a */
        public Iterator<? extends AbstractC15403x<V>> f82987a;

        /* JADX INFO: renamed from: b */
        public Iterator<V> f82988b = C15372j0.m79532g();

        public b() {
            this.f82987a = AbstractC15354d0.this.f82981e.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82988b.hasNext() || this.f82987a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f82988b.hasNext()) {
                this.f82988b = this.f82987a.next().iterator();
            }
            return this.f82988b.next();
        }
    }

    /* JADX INFO: renamed from: kg.d0$c */
    public static class c<K, V> {

        /* JADX INFO: renamed from: a */
        public Map<K, AbstractC15403x.b<V>> f82990a;

        /* JADX INFO: renamed from: b */
        public Comparator<? super K> f82991b;

        /* JADX INFO: renamed from: c */
        public Comparator<? super V> f82992c;

        /* JADX INFO: renamed from: d */
        public int f82993d = 4;

        /* JADX INFO: renamed from: a */
        public AbstractC15354d0<K, V> m79438a() {
            Map<K, AbstractC15403x.b<V>> map = this.f82990a;
            if (map == null) {
                return C15345a0.m79316x();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.f82991b;
            if (comparator != null) {
                collectionEntrySet = AbstractC15400v0.m79693b(comparator).m79697e().m79696c(collectionEntrySet);
            }
            return C15345a0.m79315v(collectionEntrySet, this.f82992c);
        }

        /* JADX INFO: renamed from: b */
        public Map<K, AbstractC15403x.b<V>> m79439b() {
            Map<K, AbstractC15403x.b<V>> map = this.f82990a;
            if (map != null) {
                return map;
            }
            Map<K, AbstractC15403x.b<V>> mapM79711d = C15402w0.m79711d();
            this.f82990a = mapM79711d;
            return mapM79711d;
        }

        /* JADX INFO: renamed from: c */
        public AbstractC15403x.b<V> m79440c(int i10) {
            return AbstractC15407z.m79732t(i10);
        }

        /* JADX INFO: renamed from: d */
        public c<K, V> m79441d(K k10, V v10) {
            C15374k.m79551a(k10, v10);
            AbstractC15403x.b<V> bVarM79440c = m79439b().get(k10);
            if (bVarM79440c == null) {
                bVarM79440c = m79440c(this.f82993d);
                m79439b().put(k10, bVarM79440c);
            }
            bVarM79440c.mo79454a(v10);
            return this;
        }
    }

    /* JADX INFO: renamed from: kg.d0$d */
    public static class d<K, V> extends AbstractC15403x<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        public final AbstractC15354d0<K, V> f82994b;

        public d(AbstractC15354d0<K, V> abstractC15354d0) {
            this.f82994b = abstractC15354d0;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f82994b.mo79427c(entry.getKey(), entry.getValue());
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: o */
        public AbstractC15379l1<Map.Entry<K, V>> iterator() {
            return this.f82994b.mo79388i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f82994b.size();
        }
    }

    /* JADX INFO: renamed from: kg.d0$e */
    public static final class e<K, V> extends AbstractC15403x<V> {

        /* JADX INFO: renamed from: b */
        public final transient AbstractC15354d0<K, V> f82995b;

        public e(AbstractC15354d0<K, V> abstractC15354d0) {
            this.f82995b = abstractC15354d0;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f82995b.mo79428d(obj);
        }

        @Override // kg.AbstractC15403x
        /* JADX INFO: renamed from: g */
        public int mo79320g(Object[] objArr, int i10) {
            AbstractC15379l1<? extends AbstractC15403x<V>> it = this.f82995b.f82981e.values().iterator();
            while (it.hasNext()) {
                i10 = it.next().mo79320g(objArr, i10);
            }
            return i10;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: o */
        public AbstractC15379l1<V> iterator() {
            return this.f82995b.mo79389l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f82995b.size();
        }
    }

    public AbstractC15354d0(AbstractC15348b0<K, ? extends AbstractC15403x<V>> abstractC15348b0, int i10) {
        this.f82981e = abstractC15348b0;
        this.f82982f = i10;
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo79427c(Object obj, Object obj2) {
        return super.mo79427c(obj, obj2);
    }

    @Override // kg.InterfaceC15386o0
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: d */
    public boolean mo79428d(Object obj) {
        return obj != null && super.mo79428d(obj);
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: e */
    public Map<K, Collection<V>> mo79384e() {
        throw new AssertionError("should never be called");
    }

    @Override // kg.AbstractC15359f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: g */
    public Set<K> mo79386g() {
        throw new AssertionError("unreachable");
    }

    @Override // kg.AbstractC15359f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC15348b0<K, Collection<V>> mo79369b() {
        return this.f82981e;
    }

    /* JADX INFO: renamed from: n */
    public boolean m79430n(Object obj) {
        return this.f82981e.containsKey(obj);
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC15403x<Map.Entry<K, V>> mo79385f() {
        return new d(this);
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC15403x<V> mo79387h() {
        return new e(this);
    }

    @Override // kg.InterfaceC15386o0
    @Deprecated
    public final boolean put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC15403x<Map.Entry<K, V>> mo79383a() {
        return (AbstractC15403x) super.mo79383a();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public AbstractC15379l1<Map.Entry<K, V>> mo79388i() {
        return new a();
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC15379l1<V> mo79389l() {
        return new b();
    }

    @Override // kg.InterfaceC15386o0
    public int size() {
        return this.f82982f;
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public AbstractC15403x<V> values() {
        return (AbstractC15403x) super.values();
    }

    @Override // kg.AbstractC15359f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
