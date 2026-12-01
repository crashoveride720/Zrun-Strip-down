package p765yn;

import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: yn.k0 */
/* JADX INFO: loaded from: classes5.dex */
public class C20791k0 {
    /* JADX INFO: renamed from: a */
    public static final <K, V> V m97615a(Map<K, ? extends V> map, K k10) {
        map.getClass();
        if (map instanceof InterfaceC20789j0) {
            return (V) ((InterfaceC20789j0) map).m97614m(k10);
        }
        V v10 = map.get(k10);
        if (v10 != null || map.containsKey(k10)) {
            return v10;
        }
        throw new NoSuchElementException("Key " + k10 + " is missing in the map.");
    }
}
