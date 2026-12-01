package kg;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p416jg.C14888k;
import p416jg.C14892o;
import p416jg.InterfaceC14884g;

/* JADX INFO: renamed from: kg.n0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15384n0 {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: kg.n0$a */
    public class a<K, V> extends AbstractC15373j1<Map.Entry<K, V>, V> {
        public a(Iterator it) {
            super(it);
        }

        @Override // kg.AbstractC15373j1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V mo79548a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* JADX INFO: renamed from: kg.n0$c */
    public static abstract class c<K, V> extends C15361f1.d<Map.Entry<K, V>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo79401e().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object obj);

        /* JADX INFO: renamed from: e */
        public abstract Map<K, V> mo79401e();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo79401e().isEmpty();
        }

        @Override // kg.C15361f1.d, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C14892o.m77294l(collection));
            } catch (UnsupportedOperationException unused) {
                return C15361f1.m79472j(this, collection.iterator());
            }
        }

        @Override // kg.C15361f1.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C14892o.m77294l(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM79469g = C15361f1.m79469g(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetM79469g.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo79401e().keySet().retainAll(hashSetM79469g);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo79401e().size();
        }
    }

    /* JADX INFO: renamed from: kg.n0$d */
    public static class d<K, V> extends C15361f1.d<K> {

        /* JADX INFO: renamed from: a */
        public final Map<K, V> f83076a;

        public d(Map<K, V> map) {
            this.f83076a = (Map) C14892o.m77294l(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m79649e().containsKey(obj);
        }

        /* JADX INFO: renamed from: e */
        public Map<K, V> m79649e() {
            return this.f83076a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m79649e().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m79649e().size();
        }
    }

    /* JADX INFO: renamed from: kg.n0$e */
    public static class e<K, V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a */
        public final Map<K, V> f83077a;

        public e(Map<K, V> map) {
            this.f83077a = (Map) C14892o.m77294l(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m79650e().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m79650e().containsValue(obj);
        }

        /* JADX INFO: renamed from: e */
        public final Map<K, V> m79650e() {
            return this.f83077a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m79650e().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C15384n0.m79644m(m79650e().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : m79650e().entrySet()) {
                    if (C14888k.m77276a(obj, entry.getValue())) {
                        m79650e().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C14892o.m77294l(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM79468f = C15361f1.m79468f();
                for (Map.Entry<K, V> entry : m79650e().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM79468f.add(entry.getKey());
                    }
                }
                return m79650e().keySet().removeAll(hashSetM79468f);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C14892o.m77294l(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM79468f = C15361f1.m79468f();
                for (Map.Entry<K, V> entry : m79650e().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM79468f.add(entry.getKey());
                    }
                }
                return m79650e().keySet().retainAll(hashSetM79468f);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m79650e().size();
        }
    }

    /* JADX INFO: renamed from: kg.n0$f */
    public static abstract class f<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a */
        public transient Set<Map.Entry<K, V>> f83078a;

        /* JADX INFO: renamed from: b */
        public transient Collection<V> f83079b;

        /* JADX INFO: renamed from: a */
        public abstract Set<Map.Entry<K, V>> mo79397a();

        /* JADX INFO: renamed from: b */
        public Collection<V> m79651b() {
            return new e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f83078a;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setMo79397a = mo79397a();
            this.f83078a = setMo79397a;
            return setMo79397a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f83079b;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionM79651b = m79651b();
            this.f83079b = collectionM79651b;
            return collectionM79651b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m79632a(int i10) {
        if (i10 < 3) {
            C15374k.m79552b(i10, "expectedSize");
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) Math.ceil(((double) i10) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79633b(Map<?, ?> map, Object obj) {
        return C15372j0.m79530e(m79644m(map.entrySet().iterator()), obj);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79634c(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> Map.Entry<K, V> m79635d(K k10, V v10) {
        return new C15405y(k10, v10);
    }

    /* JADX INFO: renamed from: e */
    public static <K> InterfaceC14884g<Map.Entry<K, ?>, K> m79636e() {
        return b.f83073a;
    }

    /* JADX INFO: renamed from: f */
    public static <K> K m79637f(Map.Entry<K, ?> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    /* JADX INFO: renamed from: g */
    public static <K, V> IdentityHashMap<K, V> m79638g() {
        return new IdentityHashMap<>();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m79639h(Map<?, ?> map, Object obj) {
        C14892o.m77294l(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static <V> V m79640i(Map<?, V> map, Object obj) {
        C14892o.m77294l(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static <V> V m79641j(Map<?, V> map, Object obj) {
        C14892o.m77294l(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m79642k(Map<?, ?> map) {
        StringBuilder sbM79556b = C15377l.m79556b(map.size());
        sbM79556b.append('{');
        boolean z10 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z10) {
                sbM79556b.append(", ");
            }
            sbM79556b.append(entry.getKey());
            sbM79556b.append('=');
            sbM79556b.append(entry.getValue());
            z10 = false;
        }
        sbM79556b.append('}');
        return sbM79556b.toString();
    }

    /* JADX INFO: renamed from: l */
    public static <V> InterfaceC14884g<Map.Entry<?, V>, V> m79643l() {
        return b.f83074b;
    }

    /* JADX INFO: renamed from: m */
    public static <K, V> Iterator<V> m79644m(Iterator<Map.Entry<K, V>> it) {
        return new a(it);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: kg.n0$b */
    public static abstract class b implements InterfaceC14884g<Map.Entry<?, ?>, Object> {

        /* JADX INFO: renamed from: a */
        public static final b f83073a = new a("KEY", 0);

        /* JADX INFO: renamed from: b */
        public static final b f83074b = new C21737b("VALUE", 1);

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ b[] f83075c = m79646a();

        /* JADX INFO: renamed from: kg.n0$b$a */
        public final enum a extends b {
            public a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p416jg.InterfaceC14884g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: kg.n0$b$b, reason: collision with other inner class name */
        public final enum C21737b extends b {
            public C21737b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p416jg.InterfaceC14884g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        public b(String str, int i10) {
            super(str, i10);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ b[] m79646a() {
            return new b[]{f83073a, f83074b};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f83075c.clone();
        }

        public /* synthetic */ b(String str, int i10, C15381m0 c15381m0) {
            this(str, i10);
        }
    }
}
