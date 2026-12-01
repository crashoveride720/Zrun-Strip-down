package kg;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: kg.o0 */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC15386o0<K, V> {
    /* JADX INFO: renamed from: a */
    Collection<Map.Entry<K, V>> mo79383a();

    /* JADX INFO: renamed from: b */
    Map<K, Collection<V>> mo79369b();

    /* JADX INFO: renamed from: c */
    boolean mo79427c(Object obj, Object obj2);

    void clear();

    Collection<V> get(K k10);

    boolean put(K k10, V v10);

    boolean remove(Object obj, Object obj2);

    int size();

    Collection<V> values();
}
