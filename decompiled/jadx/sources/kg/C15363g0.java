package kg;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.SortedMap;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.g0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15363g0<K, V> extends AbstractC15348b0<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: renamed from: h */
    public static final Comparator<?> f83012h = AbstractC15400v0.m79694d();

    /* JADX INFO: renamed from: i */
    public static final C15363g0<Comparable<?>, Object> f83013i = new C15363g0<>(AbstractC15366h0.m79498H(AbstractC15400v0.m79694d()), AbstractC15407z.m79719C());

    /* JADX INFO: renamed from: e */
    public final transient C15349b1<K> f83014e;

    /* JADX INFO: renamed from: f */
    public final transient AbstractC15407z<V> f83015f;

    /* JADX INFO: renamed from: g */
    public transient C15363g0<K, V> f83016g;

    /* JADX INFO: renamed from: kg.g0$a */
    public class a extends AbstractC15351c0<K, V> {

        /* JADX INFO: renamed from: kg.g0$a$a, reason: collision with other inner class name */
        public class C21735a extends AbstractC15407z<Map.Entry<K, V>> {
            public C21735a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i10) {
                return new AbstractMap.SimpleImmutableEntry(C15363g0.this.f83014e.mo79366e().get(i10), C15363g0.this.f83015f.get(i10));
            }

            @Override // kg.AbstractC15403x
            /* JADX INFO: renamed from: m */
            public boolean mo79324m() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C15363g0.this.size();
            }
        }

        public a() {
        }

        @Override // kg.AbstractC15351c0
        /* JADX INFO: renamed from: F */
        public AbstractC15348b0<K, V> mo79371F() {
            return C15363g0.this;
        }

        @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: o */
        public AbstractC15379l1<Map.Entry<K, V>> iterator() {
            return mo79366e().iterator();
        }

        @Override // kg.AbstractC15357e0
        /* JADX INFO: renamed from: w */
        public AbstractC15407z<Map.Entry<K, V>> mo79326w() {
            return new C21735a();
        }
    }

    public C15363g0(C15349b1<K> c15349b1, AbstractC15407z<V> abstractC15407z, C15363g0<K, V> c15363g0) {
        this.f83014e = c15349b1;
        this.f83015f = abstractC15407z;
        this.f83016g = c15363g0;
    }

    /* JADX INFO: renamed from: A */
    public static <K, V> C15363g0<K, V> m79476A(final Comparator<? super K> comparator, boolean z10, Map.Entry<K, V>[] entryArr, int i10) {
        if (i10 == 0) {
            return m79484y(comparator);
        }
        if (i10 == 1) {
            Map.Entry<K, V> entry = entryArr[0];
            Objects.requireNonNull(entry);
            Map.Entry<K, V> entry2 = entry;
            return m79478H(comparator, entry2.getKey(), entry2.getValue());
        }
        Object[] objArr = new Object[i10];
        Object[] objArr2 = new Object[i10];
        if (z10) {
            for (int i11 = 0; i11 < i10; i11++) {
                Map.Entry<K, V> entry3 = entryArr[i11];
                Objects.requireNonNull(entry3);
                Map.Entry<K, V> entry4 = entry3;
                K key = entry4.getKey();
                V value = entry4.getValue();
                C15374k.m79551a(key, value);
                objArr[i11] = key;
                objArr2[i11] = value;
            }
        } else {
            Arrays.sort(entryArr, 0, i10, new Comparator() { // from class: kg.f0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C15363g0.m79479r(comparator, (Map.Entry) obj, (Map.Entry) obj2);
                }
            });
            Map.Entry<K, V> entry5 = entryArr[0];
            Objects.requireNonNull(entry5);
            Map.Entry<K, V> entry6 = entry5;
            Object key2 = entry6.getKey();
            objArr[0] = key2;
            V value2 = entry6.getValue();
            objArr2[0] = value2;
            C15374k.m79551a(objArr[0], value2);
            int i12 = 1;
            while (i12 < i10) {
                Map.Entry<K, V> entry7 = entryArr[i12 - 1];
                Objects.requireNonNull(entry7);
                Map.Entry<K, V> entry8 = entry7;
                Map.Entry<K, V> entry9 = entryArr[i12];
                Objects.requireNonNull(entry9);
                Map.Entry<K, V> entry10 = entry9;
                Object key3 = entry10.getKey();
                V value3 = entry10.getValue();
                C15374k.m79551a(key3, value3);
                objArr[i12] = key3;
                objArr2[i12] = value3;
                AbstractC15348b0.m79333b(comparator.compare(key2, key3) != 0, "key", entry8, entry10);
                i12++;
                key2 = key3;
            }
        }
        return new C15363g0<>(new C15349b1(AbstractC15407z.m79729q(objArr), comparator), AbstractC15407z.m79729q(objArr2));
    }

    /* JADX INFO: renamed from: G */
    public static <K, V> C15363g0<K, V> m79477G() {
        return (C15363g0<K, V>) f83013i;
    }

    /* JADX INFO: renamed from: H */
    public static <K, V> C15363g0<K, V> m79478H(Comparator<? super K> comparator, K k10, V v10) {
        return new C15363g0<>(new C15349b1(AbstractC15407z.m79720D(k10), (Comparator) C14892o.m77294l(comparator)), AbstractC15407z.m79720D(v10));
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ int m79479r(Comparator comparator, Map.Entry entry, Map.Entry entry2) {
        Objects.requireNonNull(entry);
        Objects.requireNonNull(entry2);
        return comparator.compare(entry.getKey(), entry2.getKey());
    }

    /* JADX INFO: renamed from: u */
    public static <K, V> C15363g0<K, V> m79482u(Map<? extends K, ? extends V> map) {
        return m79483v(map, (AbstractC15400v0) f83012h);
    }

    /* JADX INFO: renamed from: v */
    public static <K, V> C15363g0<K, V> m79483v(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        boolean zEquals = false;
        if (map instanceof SortedMap) {
            Comparator<? super K> comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                zEquals = comparator.equals(comparator2);
            } else if (comparator == f83012h) {
                zEquals = true;
            }
        }
        if (zEquals && (map instanceof C15363g0)) {
            C15363g0<K, V> c15363g0 = (C15363g0) map;
            if (!c15363g0.mo79343n()) {
                return c15363g0;
            }
        }
        return m79485z(comparator, zEquals, map.entrySet());
    }

    /* JADX INFO: renamed from: y */
    public static <K, V> C15363g0<K, V> m79484y(Comparator<? super K> comparator) {
        return AbstractC15400v0.m79694d().equals(comparator) ? m79477G() : new C15363g0<>(AbstractC15366h0.m79498H(comparator), AbstractC15407z.m79719C());
    }

    /* JADX INFO: renamed from: z */
    public static <K, V> C15363g0<K, V> m79485z(Comparator<? super K> comparator, boolean z10, Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        Map.Entry[] entryArr = (Map.Entry[]) C15369i0.m79521n(iterable, AbstractC15348b0.f82931d);
        return m79476A(comparator, z10, entryArr, entryArr.length);
    }

    /* JADX INFO: renamed from: B */
    public final C15363g0<K, V> m79486B(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        return i10 == i11 ? m79484y(comparator()) : new C15363g0<>(this.f83014e.m79361U(i10, i11), this.f83015f.subList(i10, i11));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C15363g0<K, V> headMap(K k10) {
        return headMap(k10, false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C15363g0<K, V> headMap(K k10, boolean z10) {
        return m79486B(0, this.f83014e.m79362V((K) C14892o.m77294l(k10), z10));
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<K> keySet() {
        return this.f83014e;
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<K> navigableKeySet() {
        return this.f83014e;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public C15363g0<K, V> subMap(K k10, K k11) {
        return subMap(k10, true, k11, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C15363g0<K, V> subMap(K k10, boolean z10, K k11, boolean z11) {
        C14892o.m77294l(k10);
        C14892o.m77294l(k11);
        C14892o.m77291i(comparator().compare(k10, k11) <= 0, "expected fromKey <= toKey but %s > %s", k10, k11);
        return headMap(k11, z11).tailMap(k10, z10);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public C15363g0<K, V> tailMap(K k10) {
        return tailMap(k10, true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C15363g0<K, V> tailMap(K k10, boolean z10) {
        return m79486B(this.f83014e.m79363W((K) C14892o.m77294l(k10), z10), size());
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K k10) {
        return tailMap(k10, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k10) {
        return (K) C15384n0.m79637f(ceilingEntry(k10));
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return keySet().comparator();
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: f */
    public AbstractC15357e0<Map.Entry<K, V>> mo79338f() {
        return isEmpty() ? AbstractC15357e0.m79452y() : new a();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().mo79366e().get(0);
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K k10) {
        return headMap(k10, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k10) {
        return (K) C15384n0.m79637f(floorEntry(k10));
    }

    @Override // kg.AbstractC15348b0, java.util.Map
    public V get(Object obj) {
        int iIndexOf = this.f83014e.indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        return this.f83015f.get(iIndexOf);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K k10) {
        return tailMap(k10, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k10) {
        return (K) C15384n0.m79637f(higherEntry(k10));
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: i */
    public AbstractC15357e0<K> mo79339i() {
        throw new AssertionError("should never be called");
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: j */
    public AbstractC15403x<V> mo79340j() {
        throw new AssertionError("should never be called");
    }

    @Override // kg.AbstractC15348b0, java.util.Map
    /* JADX INFO: renamed from: k */
    public AbstractC15357e0<Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().mo79366e().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K k10) {
        return headMap(k10, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k10) {
        return (K) C15384n0.m79637f(lowerEntry(k10));
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: n */
    public boolean mo79343n() {
        return this.f83014e.mo79324m() || this.f83015f.mo79324m();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // kg.AbstractC15348b0, java.util.Map
    /* JADX INFO: renamed from: q */
    public AbstractC15403x<V> values() {
        return this.f83015f;
    }

    @Override // java.util.Map
    public int size() {
        return this.f83015f.size();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<K> descendingKeySet() {
        return this.f83014e.descendingSet();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public C15363g0<K, V> descendingMap() {
        C15363g0<K, V> c15363g0 = this.f83016g;
        if (c15363g0 == null) {
            return isEmpty() ? m79484y(AbstractC15400v0.m79693b(comparator()).mo79372g()) : new C15363g0<>((C15349b1) this.f83014e.descendingSet(), this.f83015f.mo79739L(), this);
        }
        return c15363g0;
    }

    public C15363g0(C15349b1<K> c15349b1, AbstractC15407z<V> abstractC15407z) {
        this(c15349b1, abstractC15407z, null);
    }
}
