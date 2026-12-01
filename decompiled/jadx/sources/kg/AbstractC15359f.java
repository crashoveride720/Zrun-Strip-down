package kg;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: kg.f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15359f<K, V> implements InterfaceC15386o0<K, V> {

    /* JADX INFO: renamed from: a */
    public transient Collection<Map.Entry<K, V>> f83000a;

    /* JADX INFO: renamed from: b */
    public transient Set<K> f83001b;

    /* JADX INFO: renamed from: c */
    public transient Collection<V> f83002c;

    /* JADX INFO: renamed from: d */
    public transient Map<K, Collection<V>> f83003d;

    /* JADX INFO: renamed from: kg.f$a */
    public class a extends C15390q0.b<K, V> {
        public a() {
        }

        @Override // kg.C15390q0.b
        /* JADX INFO: renamed from: e */
        public InterfaceC15386o0<K, V> mo79462e() {
            return AbstractC15359f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractC15359f.this.mo79388i();
        }
    }

    /* JADX INFO: renamed from: kg.f$b */
    public class b extends AbstractCollection<V> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC15359f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC15359f.this.mo79428d(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC15359f.this.mo79389l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC15359f.this.size();
        }
    }

    @Override // kg.InterfaceC15386o0
    /* JADX INFO: renamed from: a */
    public Collection<Map.Entry<K, V>> mo79383a() {
        Collection<Map.Entry<K, V>> collection = this.f83000a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionMo79385f = mo79385f();
        this.f83000a = collectionMo79385f;
        return collectionMo79385f;
    }

    @Override // kg.InterfaceC15386o0
    /* JADX INFO: renamed from: b */
    public Map<K, Collection<V>> mo79369b() {
        Map<K, Collection<V>> map = this.f83003d;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapMo79384e = mo79384e();
        this.f83003d = mapMo79384e;
        return mapMo79384e;
    }

    @Override // kg.InterfaceC15386o0
    /* JADX INFO: renamed from: c */
    public boolean mo79427c(Object obj, Object obj2) {
        Collection<V> collection = mo79369b().get(obj);
        return collection != null && collection.contains(obj2);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo79428d(Object obj) {
        Iterator<Collection<V>> it = mo79369b().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public abstract Map<K, Collection<V>> mo79384e();

    public boolean equals(Object obj) {
        return C15390q0.m79672a(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public abstract Collection<Map.Entry<K, V>> mo79385f();

    /* JADX INFO: renamed from: g */
    public abstract Set<K> mo79386g();

    /* JADX INFO: renamed from: h */
    public abstract Collection<V> mo79387h();

    public int hashCode() {
        return mo79369b().hashCode();
    }

    /* JADX INFO: renamed from: i */
    public abstract Iterator<Map.Entry<K, V>> mo79388i();

    /* JADX INFO: renamed from: j */
    public boolean mo79460j() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: k */
    public Set<K> mo79461k() {
        Set<K> set = this.f83001b;
        if (set != null) {
            return set;
        }
        Set<K> setMo79386g = mo79386g();
        this.f83001b = setMo79386g;
        return setMo79386g;
    }

    /* JADX INFO: renamed from: l */
    public abstract Iterator<V> mo79389l();

    @Override // kg.InterfaceC15386o0
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = mo79369b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return mo79369b().toString();
    }

    @Override // kg.InterfaceC15386o0
    public Collection<V> values() {
        Collection<V> collection = this.f83002c;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionMo79387h = mo79387h();
        this.f83002c = collectionMo79387h;
        return collectionMo79387h;
    }
}
