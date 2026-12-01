package kg;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: kg.t */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15395t<K, V> extends AbstractC15397u implements Map<K, V> {
    /* JADX INFO: renamed from: b */
    public abstract Map<K, V> mo79275b();

    /* JADX INFO: renamed from: c */
    public boolean m79681c(Object obj) {
        return C15384n0.m79633b(this, obj);
    }

    @Override // java.util.Map
    public void clear() {
        mo79275b().clear();
    }

    public boolean containsKey(Object obj) {
        return mo79275b().containsKey(obj);
    }

    /* JADX INFO: renamed from: d */
    public boolean m79682d(Object obj) {
        return C15384n0.m79634c(this, obj);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return mo79275b().entrySet();
    }

    /* JADX INFO: renamed from: f */
    public int m79683f() {
        return C15361f1.m79466d(entrySet());
    }

    public V get(Object obj) {
        return mo79275b().get(obj);
    }

    public boolean isEmpty() {
        return mo79275b().isEmpty();
    }

    public Set<K> keySet() {
        return mo79275b().keySet();
    }

    @Override // java.util.Map
    public V put(K k10, V v10) {
        return mo79275b().put(k10, v10);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        mo79275b().putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return mo79275b().remove(obj);
    }

    public int size() {
        return mo79275b().size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return mo79275b().values();
    }
}
