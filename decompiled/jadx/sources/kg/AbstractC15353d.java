package kg;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import p416jg.C14892o;
import p614rp.C18227h;
import p743y0.C20364b;

/* JADX INFO: renamed from: kg.d */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15353d<K, V> extends AbstractC15359f<K, V> implements Serializable {

    /* JADX INFO: renamed from: e */
    public transient Map<K, Collection<V>> f82946e;

    /* JADX INFO: renamed from: f */
    public transient int f82947f;

    /* JADX INFO: renamed from: kg.d$a */
    public class a extends AbstractC15353d<K, V>.d<V> {
        public a() {
            super();
        }

        @Override // kg.AbstractC15353d.d
        /* JADX INFO: renamed from: a */
        public V mo79395a(K k10, V v10) {
            return v10;
        }
    }

    /* JADX INFO: renamed from: kg.d$b */
    public class b extends AbstractC15353d<K, V>.d<Map.Entry<K, V>> {
        public b() {
            super();
        }

        @Override // kg.AbstractC15353d.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> mo79395a(K k10, V v10) {
            return C15384n0.m79635d(k10, v10);
        }
    }

    /* JADX INFO: renamed from: kg.d$c */
    public class c extends C15384n0.f<K, Collection<V>> {

        /* JADX INFO: renamed from: c */
        public final transient Map<K, Collection<V>> f82950c;

        /* JADX INFO: renamed from: kg.d$c$a */
        public class a extends C15384n0.c<K, Collection<V>> {
            public a() {
            }

            @Override // kg.C15384n0.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C15377l.m79557c(c.this.f82950c.entrySet(), obj);
            }

            @Override // kg.C15384n0.c
            /* JADX INFO: renamed from: e */
            public Map<K, Collection<V>> mo79401e() {
                return c.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC15353d.this.m79394y(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: kg.d$c$b */
        public class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a */
            public final Iterator<Map.Entry<K, Collection<V>>> f82953a;

            /* JADX INFO: renamed from: b */
            public Collection<V> f82954b;

            public b() {
                this.f82953a = c.this.f82950c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f82953a.next();
                this.f82954b = next.getValue();
                return c.this.m79400e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f82953a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                C14892o.m77300r(this.f82954b != null, "no calls to next() since the last call to remove()");
                this.f82953a.remove();
                AbstractC15353d.m79379r(AbstractC15353d.this, this.f82954b.size());
                this.f82954b.clear();
                this.f82954b = null;
            }
        }

        public c(Map<K, Collection<V>> map) {
            this.f82950c = map;
        }

        @Override // kg.C15384n0.f
        /* JADX INFO: renamed from: a */
        public Set<Map.Entry<K, Collection<V>>> mo79397a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) C15384n0.m79640i(this.f82950c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC15353d.this.mo79367A(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f82950c == AbstractC15353d.this.f82946e) {
                AbstractC15353d.this.clear();
            } else {
                C15372j0.m79528c(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return C15384n0.m79639h(this.f82950c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.f82950c.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionMo79390t = AbstractC15353d.this.mo79390t();
            collectionMo79390t.addAll(collectionRemove);
            AbstractC15353d.m79379r(AbstractC15353d.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionMo79390t;
        }

        /* JADX INFO: renamed from: e */
        public Map.Entry<K, Collection<V>> m79400e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return C15384n0.m79635d(key, AbstractC15353d.this.mo79367A(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f82950c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f82950c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet */
        public Set<K> mo79404i() {
            return AbstractC15353d.this.mo79461k();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f82950c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f82950c.toString();
        }
    }

    /* JADX INFO: renamed from: kg.d$d */
    public abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, Collection<V>>> f82956a;

        /* JADX INFO: renamed from: b */
        public K f82957b = null;

        /* JADX INFO: renamed from: c */
        public Collection<V> f82958c = null;

        /* JADX INFO: renamed from: d */
        public Iterator<V> f82959d = C15372j0.m79534i();

        public d() {
            this.f82956a = AbstractC15353d.this.f82946e.entrySet().iterator();
        }

        /* JADX INFO: renamed from: a */
        public abstract T mo79395a(K k10, V v10);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82956a.hasNext() || this.f82959d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f82959d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f82956a.next();
                this.f82957b = next.getKey();
                Collection<V> value = next.getValue();
                this.f82958c = value;
                this.f82959d = value.iterator();
            }
            return mo79395a(C15396t0.m79684a(this.f82957b), this.f82959d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f82959d.remove();
            Collection<V> collection = this.f82958c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f82956a.remove();
            }
            AbstractC15353d.m79377p(AbstractC15353d.this);
        }
    }

    /* JADX INFO: renamed from: kg.d$e */
    public class e extends C15384n0.d<K, Collection<V>> {

        /* JADX INFO: renamed from: kg.d$e$a */
        public class a implements Iterator<K> {

            /* JADX INFO: renamed from: a */
            public Map.Entry<K, Collection<V>> f82962a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Iterator f82963b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ e f82964c;

            public a(e eVar, Iterator it) {
                this.f82963b = it;
                this.f82964c = eVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f82963b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f82963b.next();
                this.f82962a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                C14892o.m77300r(this.f82962a != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.f82962a.getValue();
                this.f82963b.remove();
                AbstractC15353d.m79379r(AbstractC15353d.this, value.size());
                value.clear();
                this.f82962a = null;
            }
        }

        public e(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C15372j0.m79528c(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return m79649e().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || m79649e().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m79649e().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, m79649e().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection<V> collectionRemove = m79649e().remove(obj);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                AbstractC15353d.m79379r(AbstractC15353d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: kg.d$f */
    public final class f extends AbstractC15353d<K, V>.i implements NavigableMap<K, Collection<V>> {
        public f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = mo79405j().ceilingEntry(k10);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m79400e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k10) {
            return mo79405j().ceilingKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(mo79405j().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = mo79405j().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m79400e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, Collection<V>> entryFloorEntry = mo79405j().floorEntry(k10);
            if (entryFloorEntry == null) {
                return null;
            }
            return m79400e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k10) {
            return mo79405j().floorKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new f(mo79405j().headMap(k10, z10));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, Collection<V>> entryHigherEntry = mo79405j().higherEntry(k10);
            if (entryHigherEntry == null) {
                return null;
            }
            return m79400e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k10) {
            return mo79405j().higherKey(k10);
        }

        @Override // kg.AbstractC15353d.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> mo79403f() {
            return new g(mo79405j());
        }

        @Override // kg.AbstractC15353d.i, kg.AbstractC15353d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> mo79404i() {
            return (NavigableSet) super.mo79404i();
        }

        @Override // kg.AbstractC15353d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k10) {
            return headMap(k10, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = mo79405j().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m79400e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, Collection<V>> entryLowerEntry = mo79405j().lowerEntry(k10);
            if (entryLowerEntry == null) {
                return null;
            }
            return m79400e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k10) {
            return mo79405j().lowerKey(k10);
        }

        /* JADX INFO: renamed from: n */
        public Map.Entry<K, Collection<V>> m79408n(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionMo79390t = AbstractC15353d.this.mo79390t();
            collectionMo79390t.addAll(next.getValue());
            it.remove();
            return C15384n0.m79635d(next.getKey(), AbstractC15353d.this.mo79370z(collectionMo79390t));
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return mo79404i();
        }

        @Override // kg.AbstractC15353d.i
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> mo79405j() {
            return (NavigableMap) super.mo79405j();
        }

        @Override // kg.AbstractC15353d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k10, K k11) {
            return subMap(k10, true, k11, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m79408n(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m79408n(descendingMap().entrySet().iterator());
        }

        @Override // kg.AbstractC15353d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k10) {
            return tailMap(k10, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k10, boolean z10, K k11, boolean z11) {
            return new f(mo79405j().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k10, boolean z10) {
            return new f(mo79405j().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: kg.d$g */
    public final class g extends AbstractC15353d<K, V>.j implements NavigableSet<K> {
        public g(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k10) {
            return mo79412g().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(mo79412g().descendingMap());
        }

        @Override // java.util.NavigableSet
        public K floor(K k10) {
            return mo79412g().floorKey(k10);
        }

        @Override // kg.AbstractC15353d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k10) {
            return headSet(k10, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k10, boolean z10) {
            return new g(mo79412g().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public K higher(K k10) {
            return mo79412g().higherKey(k10);
        }

        @Override // kg.AbstractC15353d.j
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> mo79412g() {
            return (NavigableMap) super.mo79412g();
        }

        @Override // kg.AbstractC15353d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k10, K k11) {
            return subSet(k10, true, k11, false);
        }

        @Override // java.util.NavigableSet
        public K lower(K k10) {
            return mo79412g().lowerKey(k10);
        }

        @Override // kg.AbstractC15353d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k10) {
            return tailSet(k10, true);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C15372j0.m79541p(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C15372j0.m79541p(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new g(mo79412g().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k10, boolean z10) {
            return new g(mo79412g().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: kg.d$h */
    public class h extends AbstractC15353d<K, V>.l implements RandomAccess {
        public h(K k10, List<V> list, AbstractC15353d<K, V>.k kVar) {
            super(k10, list, kVar);
        }
    }

    /* JADX INFO: renamed from: kg.d$i */
    public class i extends AbstractC15353d<K, V>.c implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: e */
        public SortedSet<K> f82968e;

        public i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo79405j().comparator();
        }

        /* JADX INFO: renamed from: f */
        public SortedSet<K> mo79403f() {
            return new j(mo79405j());
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo79405j().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new i(mo79405j().headMap(k10));
        }

        @Override // kg.AbstractC15353d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: i */
        public SortedSet<K> mo79404i() {
            SortedSet<K> sortedSet = this.f82968e;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetMo79403f = mo79403f();
            this.f82968e = sortedSetMo79403f;
            return sortedSetMo79403f;
        }

        /* JADX INFO: renamed from: j */
        public SortedMap<K, Collection<V>> mo79405j() {
            return (SortedMap) this.f82950c;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo79405j().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new i(mo79405j().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new i(mo79405j().tailMap(k10));
        }
    }

    /* JADX INFO: renamed from: kg.d$j */
    public class j extends AbstractC15353d<K, V>.e implements SortedSet<K> {
        public j(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo79412g().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo79412g().firstKey();
        }

        /* JADX INFO: renamed from: g */
        public SortedMap<K, Collection<V>> mo79412g() {
            return (SortedMap) super.m79649e();
        }

        public SortedSet<K> headSet(K k10) {
            return new j(mo79412g().headMap(k10));
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo79412g().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new j(mo79412g().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new j(mo79412g().tailMap(k10));
        }
    }

    public AbstractC15353d(Map<K, Collection<V>> map) {
        C14892o.m77286d(map.isEmpty());
        this.f82946e = map;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ int m79376o(AbstractC15353d abstractC15353d) {
        int i10 = abstractC15353d.f82947f;
        abstractC15353d.f82947f = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ int m79377p(AbstractC15353d abstractC15353d) {
        int i10 = abstractC15353d.f82947f;
        abstractC15353d.f82947f = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ int m79378q(AbstractC15353d abstractC15353d, int i10) {
        int i11 = abstractC15353d.f82947f + i10;
        abstractC15353d.f82947f = i11;
        return i11;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ int m79379r(AbstractC15353d abstractC15353d, int i10) {
        int i11 = abstractC15353d.f82947f - i10;
        abstractC15353d.f82947f = i11;
        return i11;
    }

    /* JADX INFO: renamed from: x */
    public static <E> Iterator<E> m79381x(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: renamed from: A */
    public abstract Collection<V> mo79367A(K k10, Collection<V> collection);

    /* JADX INFO: renamed from: B */
    public final List<V> m79382B(K k10, List<V> list, AbstractC15353d<K, V>.k kVar) {
        return list instanceof RandomAccess ? new h(k10, list, kVar) : new l(k10, list, kVar);
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: a */
    public Collection<Map.Entry<K, V>> mo79383a() {
        return super.mo79383a();
    }

    @Override // kg.InterfaceC15386o0
    public void clear() {
        Iterator<Collection<V>> it = this.f82946e.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f82946e.clear();
        this.f82947f = 0;
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: e */
    public Map<K, Collection<V>> mo79384e() {
        return new c(this.f82946e);
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: f */
    public Collection<Map.Entry<K, V>> mo79385f() {
        return new AbstractC15359f.a();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: g */
    public Set<K> mo79386g() {
        return new e(this.f82946e);
    }

    @Override // kg.InterfaceC15386o0
    public Collection<V> get(K k10) {
        Collection<V> collectionM79391u = this.f82946e.get(k10);
        if (collectionM79391u == null) {
            collectionM79391u = m79391u(k10);
        }
        return mo79367A(k10, collectionM79391u);
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: h */
    public Collection<V> mo79387h() {
        return new AbstractC15359f.b();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: i */
    public Iterator<Map.Entry<K, V>> mo79388i() {
        return new b();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: l */
    public Iterator<V> mo79389l() {
        return new a();
    }

    @Override // kg.InterfaceC15386o0
    public boolean put(K k10, V v10) {
        Collection<V> collection = this.f82946e.get(k10);
        if (collection != null) {
            if (!collection.add(v10)) {
                return false;
            }
            this.f82947f++;
            return true;
        }
        Collection<V> collectionM79391u = m79391u(k10);
        if (!collectionM79391u.add(v10)) {
            C18227h.m88594a("New Collection violated the Collection spec");
            return false;
        }
        this.f82947f++;
        this.f82946e.put(k10, collectionM79391u);
        return true;
    }

    @Override // kg.InterfaceC15386o0
    public int size() {
        return this.f82947f;
    }

    /* JADX INFO: renamed from: t */
    public abstract Collection<V> mo79390t();

    /* JADX INFO: renamed from: u */
    public Collection<V> m79391u(K k10) {
        return mo79390t();
    }

    /* JADX INFO: renamed from: v */
    public final Map<K, Collection<V>> m79392v() {
        Map<K, Collection<V>> map = this.f82946e;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f82946e);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f82946e) : new c(this.f82946e);
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    public Collection<V> values() {
        return super.values();
    }

    /* JADX INFO: renamed from: w */
    public final Set<K> m79393w() {
        Map<K, Collection<V>> map = this.f82946e;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f82946e);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f82946e) : new e(this.f82946e);
    }

    /* JADX INFO: renamed from: y */
    public final void m79394y(Object obj) {
        Collection collection = (Collection) C15384n0.m79641j(this.f82946e, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f82947f -= size;
        }
    }

    /* JADX INFO: renamed from: z */
    public abstract <E> Collection<E> mo79370z(Collection<E> collection);

    /* JADX INFO: renamed from: kg.d$l */
    public class l extends AbstractC15353d<K, V>.k implements List<V> {
        public l(K k10, List<V> list, AbstractC15353d<K, V>.k kVar) {
            super(k10, list, kVar);
        }

        @Override // java.util.List
        public void add(int i10, V v10) {
            m79421j();
            boolean zIsEmpty = m79419h().isEmpty();
            m79425o().add(i10, v10);
            AbstractC15353d.m79376o(AbstractC15353d.this);
            if (zIsEmpty) {
                m79417e();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m79425o().addAll(i10, collection);
            if (zAddAll) {
                AbstractC15353d.m79378q(AbstractC15353d.this, m79419h().size() - size);
                if (size == 0) {
                    m79417e();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i10) {
            m79421j();
            return m79425o().get(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m79421j();
            return m79425o().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m79421j();
            return m79425o().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            m79421j();
            return new a();
        }

        /* JADX INFO: renamed from: o */
        public List<V> m79425o() {
            return (List) m79419h();
        }

        @Override // java.util.List
        public V remove(int i10) {
            m79421j();
            V vRemove = m79425o().remove(i10);
            AbstractC15353d.m79377p(AbstractC15353d.this);
            m79422m();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i10, V v10) {
            m79421j();
            return m79425o().set(i10, v10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i10, int i11) {
            m79421j();
            return AbstractC15353d.this.m79382B(m79420i(), m79425o().subList(i10, i11), m79418g() == null ? this : m79418g());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i10) {
            m79421j();
            return new a(i10);
        }

        /* JADX INFO: renamed from: kg.d$l$a */
        public class a extends AbstractC15353d<K, V>.k.a implements ListIterator<V> {
            public a(int i10) {
                super(l.this.m79425o().listIterator(i10));
            }

            @Override // java.util.ListIterator
            public void add(V v10) {
                boolean zIsEmpty = l.this.isEmpty();
                m79426c().add(v10);
                AbstractC15353d.m79376o(AbstractC15353d.this);
                if (zIsEmpty) {
                    l.this.m79417e();
                }
            }

            /* JADX INFO: renamed from: c */
            public final ListIterator<V> m79426c() {
                return (ListIterator) m79423a();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m79426c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m79426c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m79426c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m79426c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v10) {
                m79426c().set(v10);
            }

            public a() {
                super();
            }
        }
    }

    /* JADX INFO: renamed from: kg.d$k */
    public class k extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a */
        public final K f82971a;

        /* JADX INFO: renamed from: b */
        public Collection<V> f82972b;

        /* JADX INFO: renamed from: c */
        public final AbstractC15353d<K, V>.k f82973c;

        /* JADX INFO: renamed from: d */
        public final Collection<V> f82974d;

        public k(K k10, Collection<V> collection, AbstractC15353d<K, V>.k kVar) {
            this.f82971a = k10;
            this.f82972b = collection;
            this.f82973c = kVar;
            this.f82974d = kVar == null ? null : kVar.m79419h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v10) {
            m79421j();
            boolean zIsEmpty = this.f82972b.isEmpty();
            boolean zAdd = this.f82972b.add(v10);
            if (zAdd) {
                AbstractC15353d.m79376o(AbstractC15353d.this);
                if (zIsEmpty) {
                    m79417e();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f82972b.addAll(collection);
            if (zAddAll) {
                AbstractC15353d.m79378q(AbstractC15353d.this, this.f82972b.size() - size);
                if (size == 0) {
                    m79417e();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f82972b.clear();
            AbstractC15353d.m79379r(AbstractC15353d.this, size);
            m79422m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m79421j();
            return this.f82972b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            m79421j();
            return this.f82972b.containsAll(collection);
        }

        /* JADX INFO: renamed from: e */
        public void m79417e() {
            AbstractC15353d<K, V>.k kVar = this.f82973c;
            if (kVar != null) {
                kVar.m79417e();
            } else {
                AbstractC15353d.this.f82946e.put(this.f82971a, this.f82972b);
            }
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m79421j();
            return this.f82972b.equals(obj);
        }

        /* JADX INFO: renamed from: g */
        public AbstractC15353d<K, V>.k m79418g() {
            return this.f82973c;
        }

        /* JADX INFO: renamed from: h */
        public Collection<V> m79419h() {
            return this.f82972b;
        }

        @Override // java.util.Collection
        public int hashCode() {
            m79421j();
            return this.f82972b.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public K m79420i() {
            return this.f82971a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            m79421j();
            return new a();
        }

        /* JADX INFO: renamed from: j */
        public void m79421j() {
            Collection<V> collection;
            AbstractC15353d<K, V>.k kVar = this.f82973c;
            if (kVar != null) {
                kVar.m79421j();
                if (this.f82973c.m79419h() == this.f82974d) {
                    return;
                }
                C20364b.m96000a();
                return;
            }
            if (!this.f82972b.isEmpty() || (collection = (Collection) AbstractC15353d.this.f82946e.get(this.f82971a)) == null) {
                return;
            }
            this.f82972b = collection;
        }

        /* JADX INFO: renamed from: m */
        public void m79422m() {
            AbstractC15353d<K, V>.k kVar = this.f82973c;
            if (kVar != null) {
                kVar.m79422m();
            } else if (this.f82972b.isEmpty()) {
                AbstractC15353d.this.f82946e.remove(this.f82971a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m79421j();
            boolean zRemove = this.f82972b.remove(obj);
            if (zRemove) {
                AbstractC15353d.m79377p(AbstractC15353d.this);
                m79422m();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f82972b.removeAll(collection);
            if (zRemoveAll) {
                AbstractC15353d.m79378q(AbstractC15353d.this, this.f82972b.size() - size);
                m79422m();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            C14892o.m77294l(collection);
            int size = size();
            boolean zRetainAll = this.f82972b.retainAll(collection);
            if (zRetainAll) {
                AbstractC15353d.m79378q(AbstractC15353d.this, this.f82972b.size() - size);
                m79422m();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m79421j();
            return this.f82972b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m79421j();
            return this.f82972b.toString();
        }

        /* JADX INFO: renamed from: kg.d$k$a */
        public class a implements Iterator<V> {

            /* JADX INFO: renamed from: a */
            public final Iterator<V> f82976a;

            /* JADX INFO: renamed from: b */
            public final Collection<V> f82977b;

            public a() {
                Collection<V> collection = k.this.f82972b;
                this.f82977b = collection;
                this.f82976a = AbstractC15353d.m79381x(collection);
            }

            /* JADX INFO: renamed from: a */
            public Iterator<V> m79423a() {
                m79424b();
                return this.f82976a;
            }

            /* JADX INFO: renamed from: b */
            public void m79424b() {
                k.this.m79421j();
                if (k.this.f82972b == this.f82977b) {
                    return;
                }
                C20364b.m96000a();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m79424b();
                return this.f82976a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                m79424b();
                return this.f82976a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f82976a.remove();
                AbstractC15353d.m79377p(AbstractC15353d.this);
                k.this.m79422m();
            }

            public a(Iterator<V> it) {
                this.f82977b = k.this.f82972b;
                this.f82976a = it;
            }
        }
    }
}
