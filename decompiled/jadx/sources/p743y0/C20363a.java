package p743y0;

import com.umeng.analytics.pro.C11759a0;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p614rp.C18248r0;
import p769z0.C20932a;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: y0.a */
/* JADX INFO: loaded from: classes.dex */
public class C20363a<K, V> extends C20374l<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: d */
    public C20363a<K, V>.a f100362d;

    /* JADX INFO: renamed from: e */
    public C20363a<K, V>.c f100363e;

    /* JADX INFO: renamed from: f */
    public C20363a<K, V>.e f100364f;

    /* JADX INFO: renamed from: y0.a$a */
    public final class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C20363a.this.size();
        }
    }

    /* JADX INFO: renamed from: y0.a$b */
    public final class b extends AbstractC20370h<K> {
        public b() {
            super(C20363a.this.size());
        }

        @Override // p743y0.AbstractC20370h
        /* JADX INFO: renamed from: a */
        public K mo95997a(int i10) {
            return C20363a.this.m96046f(i10);
        }

        @Override // p743y0.AbstractC20370h
        /* JADX INFO: renamed from: b */
        public void mo95998b(int i10) {
            C20363a.this.mo74628j(i10);
        }
    }

    /* JADX INFO: renamed from: y0.a$d */
    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public int f100368a;

        /* JADX INFO: renamed from: b */
        public int f100369b = -1;

        /* JADX INFO: renamed from: c */
        public boolean f100370c;

        public d() {
            this.f100368a = C20363a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                C18109a0.m88300a();
                return null;
            }
            this.f100369b++;
            this.f100370c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f100370c) {
                C18248r0.m88772a("This container does not support retaining Map.Entry objects");
                return false;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C20932a.m98105c(entry.getKey(), C20363a.this.m96046f(this.f100369b)) && C20932a.m98105c(entry.getValue(), C20363a.this.m96047l(this.f100369b));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f100370c) {
                return C20363a.this.m96046f(this.f100369b);
            }
            C18248r0.m88772a("This container does not support retaining Map.Entry objects");
            return null;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f100370c) {
                return C20363a.this.m96047l(this.f100369b);
            }
            C18248r0.m88772a("This container does not support retaining Map.Entry objects");
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f100369b < this.f100368a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f100370c) {
                C18248r0.m88772a("This container does not support retaining Map.Entry objects");
                return 0;
            }
            K kM96046f = C20363a.this.m96046f(this.f100369b);
            V vM96047l = C20363a.this.m96047l(this.f100369b);
            return (kM96046f == null ? 0 : kM96046f.hashCode()) ^ (vM96047l != null ? vM96047l.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f100370c) {
                C11759a0.m64510a();
                return;
            }
            C20363a.this.mo74628j(this.f100369b);
            this.f100369b--;
            this.f100368a--;
            this.f100370c = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            if (this.f100370c) {
                return C20363a.this.mo74629k(this.f100369b, v10);
            }
            C18248r0.m88772a("This container does not support retaining Map.Entry objects");
            return null;
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: y0.a$f */
    public final class f extends AbstractC20370h<V> {
        public f() {
            super(C20363a.this.size());
        }

        @Override // p743y0.AbstractC20370h
        /* JADX INFO: renamed from: a */
        public V mo95997a(int i10) {
            return C20363a.this.m96047l(i10);
        }

        @Override // p743y0.AbstractC20370h
        /* JADX INFO: renamed from: b */
        public void mo95998b(int i10) {
            C20363a.this.mo74628j(i10);
        }
    }

    public C20363a() {
    }

    /* JADX INFO: renamed from: o */
    public static <T> boolean m95993o(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p743y0.C20374l, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p743y0.C20374l, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C20363a<K, V>.a aVar = this.f100362d;
        if (aVar != null) {
            return aVar;
        }
        C20363a<K, V>.a aVar2 = new a();
        this.f100362d = aVar2;
        return aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p743y0.C20374l, java.util.Map
    public V get(Object obj) {
        return (V) super.get(obj);
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        C20363a<K, V>.c cVar = this.f100363e;
        if (cVar != null) {
            return cVar;
        }
        C20363a<K, V>.c cVar2 = new c();
        this.f100363e = cVar2;
        return cVar2;
    }

    /* JADX INFO: renamed from: n */
    public boolean m95994n(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public boolean m95995p(Collection<?> collection) {
        int size = size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m96042b(size() + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m95996q(Collection<?> collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(m96046f(size2))) {
                mo74628j(size2);
            }
        }
        return size != size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p743y0.C20374l, java.util.Map
    public V remove(Object obj) {
        return (V) super.remove(obj);
    }

    @Override // java.util.Map
    public Collection<V> values() {
        C20363a<K, V>.e eVar = this.f100364f;
        if (eVar != null) {
            return eVar;
        }
        C20363a<K, V>.e eVar2 = new e();
        this.f100364f = eVar2;
        return eVar2;
    }

    public C20363a(int i10) {
        super(i10);
    }

    public C20363a(C20374l c20374l) {
        super(c20374l);
    }

    /* JADX INFO: renamed from: y0.a$c */
    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C20363a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C20363a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return C20363a.this.m95994n(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C20363a.m95993o(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C20363a.this.size() - 1; size >= 0; size--) {
                K kM96046f = C20363a.this.m96046f(size);
                iHashCode += kM96046f == null ? 0 : kM96046f.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C20363a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iM96044d = C20363a.this.m96044d(obj);
            if (iM96044d < 0) {
                return false;
            }
            C20363a.this.mo74628j(iM96044d);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return C20363a.this.m95995p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return C20363a.this.m95996q(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C20363a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i10 = 0; i10 < size; i10++) {
                tArr[i10] = C20363a.this.m96046f(i10);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = C20363a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C20363a.this.m96046f(i10);
            }
            return objArr;
        }
    }

    /* JADX INFO: renamed from: y0.a$e */
    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public boolean add(V v10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C20363a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C20363a.this.m96041a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C20363a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iM96041a = C20363a.this.m96041a(obj);
            if (iM96041a < 0) {
                return false;
            }
            C20363a.this.mo74628j(iM96041a);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int size = C20363a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (collection.contains(C20363a.this.m96047l(i10))) {
                    C20363a.this.mo74628j(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int size = C20363a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (!collection.contains(C20363a.this.m96047l(i10))) {
                    C20363a.this.mo74628j(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public int size() {
            return C20363a.this.size();
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i10 = 0; i10 < size; i10++) {
                tArr[i10] = C20363a.this.m96047l(i10);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = C20363a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C20363a.this.m96047l(i10);
            }
            return objArr;
        }
    }
}
