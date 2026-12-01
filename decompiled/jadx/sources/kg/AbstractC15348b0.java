package kg;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* JADX INFO: renamed from: kg.b0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15348b0<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: d */
    public static final Map.Entry<?, ?>[] f82931d = new Map.Entry[0];

    /* JADX INFO: renamed from: a */
    public transient AbstractC15357e0<Map.Entry<K, V>> f82932a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC15357e0<K> f82933b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC15403x<V> f82934c;

    /* JADX INFO: renamed from: a */
    public static <K, V> a<K, V> m79332a() {
        return new a<>();
    }

    /* JADX INFO: renamed from: b */
    public static void m79333b(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw m79334c(str, obj, obj2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static IllegalArgumentException m79334c(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> AbstractC15348b0<K, V> m79335d(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.mo79354h(iterable);
        return aVar.mo79347a();
    }

    /* JADX INFO: renamed from: e */
    public static <K, V> AbstractC15348b0<K, V> m79336e(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC15348b0) && !(map instanceof SortedMap)) {
            AbstractC15348b0<K, V> abstractC15348b0 = (AbstractC15348b0) map;
            if (!abstractC15348b0.mo79343n()) {
                return abstractC15348b0;
            }
        }
        return m79335d(map.entrySet());
    }

    /* JADX INFO: renamed from: p */
    public static <K, V> AbstractC15348b0<K, V> m79337p() {
        return (AbstractC15348b0<K, V>) C15408z0.f83118h;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return C15384n0.m79634c(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC15357e0<Map.Entry<K, V>> mo79338f();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        return v11 != null ? v11 : v10;
    }

    @Override // java.util.Map
    public int hashCode() {
        return C15361f1.m79466d(entrySet());
    }

    /* JADX INFO: renamed from: i */
    public abstract AbstractC15357e0<K> mo79339i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public abstract AbstractC15403x<V> mo79340j();

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC15357e0<Map.Entry<K, V>> entrySet() {
        AbstractC15357e0<Map.Entry<K, V>> abstractC15357e0 = this.f82932a;
        if (abstractC15357e0 != null) {
            return abstractC15357e0;
        }
        AbstractC15357e0<Map.Entry<K, V>> abstractC15357e0Mo79338f = mo79338f();
        this.f82932a = abstractC15357e0Mo79338f;
        return abstractC15357e0Mo79338f;
    }

    /* JADX INFO: renamed from: l */
    public boolean m79342l() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public abstract boolean mo79343n();

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC15357e0<K> keySet() {
        AbstractC15357e0<K> abstractC15357e0 = this.f82933b;
        if (abstractC15357e0 != null) {
            return abstractC15357e0;
        }
        AbstractC15357e0<K> abstractC15357e0Mo79339i = mo79339i();
        this.f82933b = abstractC15357e0Mo79339i;
        return abstractC15357e0Mo79339i;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC15403x<V> values() {
        AbstractC15403x<V> abstractC15403x = this.f82934c;
        if (abstractC15403x != null) {
            return abstractC15403x;
        }
        AbstractC15403x<V> abstractC15403xMo79340j = mo79340j();
        this.f82934c = abstractC15403xMo79340j;
        return abstractC15403xMo79340j;
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return C15384n0.m79642k(this);
    }

    /* JADX INFO: renamed from: kg.b0$a */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public Comparator<? super V> f82935a;

        /* JADX INFO: renamed from: b */
        public Object[] f82936b;

        /* JADX INFO: renamed from: c */
        public int f82937c;

        /* JADX INFO: renamed from: d */
        public boolean f82938d;

        /* JADX INFO: renamed from: e */
        public C21733a f82939e;

        /* JADX INFO: renamed from: kg.b0$a$a, reason: collision with other inner class name */
        public static final class C21733a {

            /* JADX INFO: renamed from: a */
            public final Object f82940a;

            /* JADX INFO: renamed from: b */
            public final Object f82941b;

            /* JADX INFO: renamed from: c */
            public final Object f82942c;

            public C21733a(Object obj, Object obj2, Object obj3) {
                this.f82940a = obj;
                this.f82941b = obj2;
                this.f82942c = obj3;
            }

            /* JADX INFO: renamed from: a */
            public IllegalArgumentException m79355a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f82940a + "=" + this.f82941b + " and " + this.f82940a + "=" + this.f82942c);
            }
        }

        public a(int i10) {
            this.f82936b = new Object[i10 * 2];
            this.f82937c = 0;
            this.f82938d = false;
        }

        /* JADX INFO: renamed from: i */
        public static <V> void m79346i(Object[] objArr, int i10, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, AbstractC15400v0.m79693b(comparator).m79698f(C15384n0.m79643l()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        /* JADX INFO: renamed from: a */
        public AbstractC15348b0<K, V> mo79347a() {
            return mo79349c();
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC15348b0<K, V> m79348b(boolean z10) {
            Object[] objArrM79351e;
            C21733a c21733a;
            C21733a c21733a2;
            if (z10 && (c21733a2 = this.f82939e) != null) {
                throw c21733a2.m79355a();
            }
            int length = this.f82937c;
            if (this.f82935a == null) {
                objArrM79351e = this.f82936b;
            } else {
                if (this.f82938d) {
                    this.f82936b = Arrays.copyOf(this.f82936b, length * 2);
                }
                objArrM79351e = this.f82936b;
                if (!z10) {
                    objArrM79351e = m79351e(objArrM79351e, this.f82937c);
                    if (objArrM79351e.length < this.f82936b.length) {
                        length = objArrM79351e.length >>> 1;
                    }
                }
                m79346i(objArrM79351e, length, this.f82935a);
            }
            this.f82938d = true;
            C15408z0 c15408z0M79751r = C15408z0.m79751r(length, objArrM79351e, this);
            if (!z10 || (c21733a = this.f82939e) == null) {
                return c15408z0M79751r;
            }
            throw c21733a.m79355a();
        }

        /* JADX INFO: renamed from: c */
        public AbstractC15348b0<K, V> mo79349c() {
            return m79348b(true);
        }

        /* JADX INFO: renamed from: d */
        public final void m79350d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f82936b;
            if (i11 > objArr.length) {
                this.f82936b = Arrays.copyOf(objArr, AbstractC15403x.b.m79717d(objArr.length, i11));
                this.f82938d = false;
            }
        }

        /* JADX INFO: renamed from: e */
        public final Object[] m79351e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        /* JADX INFO: renamed from: f */
        public a<K, V> mo79352f(K k10, V v10) {
            m79350d(this.f82937c + 1);
            C15374k.m79551a(k10, v10);
            Object[] objArr = this.f82936b;
            int i10 = this.f82937c;
            objArr[i10 * 2] = k10;
            objArr[(i10 * 2) + 1] = v10;
            this.f82937c = i10 + 1;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a<K, V> mo79353g(Map.Entry<? extends K, ? extends V> entry) {
            return mo79352f(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: h */
        public a<K, V> mo79354h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m79350d(this.f82937c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                mo79353g(it.next());
            }
            return this;
        }

        public a() {
            this(4);
        }
    }
}
