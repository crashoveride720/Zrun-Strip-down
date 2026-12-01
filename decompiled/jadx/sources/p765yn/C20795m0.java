package p765yn;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p739xn.C20232n;

/* JADX INFO: renamed from: yn.m0 */
/* JADX INFO: loaded from: classes5.dex */
public class C20795m0 extends C20793l0 {
    /* JADX INFO: renamed from: h */
    public static <K, V> Map<K, V> m97642h() {
        C20777d0 c20777d0 = C20777d0.f102001a;
        c20777d0.getClass();
        return c20777d0;
    }

    /* JADX INFO: renamed from: i */
    public static <K, V> V m97643i(Map<K, ? extends V> map, K k10) {
        map.getClass();
        return (V) C20791k0.m97615a(map, k10);
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> HashMap<K, V> m97644j(C20232n<? extends K, ? extends V>... c20232nArr) {
        c20232nArr.getClass();
        HashMap<K, V> map = new HashMap<>(C20793l0.m97638d(c20232nArr.length));
        m97652r(map, c20232nArr);
        return map;
    }

    /* JADX INFO: renamed from: k */
    public static <K, V> Map<K, V> m97645k(C20232n<? extends K, ? extends V>... c20232nArr) {
        c20232nArr.getClass();
        return c20232nArr.length > 0 ? m97657w(c20232nArr, new LinkedHashMap(C20793l0.m97638d(c20232nArr.length))) : m97642h();
    }

    /* JADX INFO: renamed from: l */
    public static <K, V> Map<K, V> m97646l(Map<? extends K, ? extends V> map, K k10) {
        map.getClass();
        Map mapM97658x = m97658x(map);
        mapM97658x.remove(k10);
        return m97648n(mapM97658x);
    }

    /* JADX INFO: renamed from: m */
    public static <K, V> Map<K, V> m97647m(C20232n<? extends K, ? extends V>... c20232nArr) {
        c20232nArr.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C20793l0.m97638d(c20232nArr.length));
        m97652r(linkedHashMap, c20232nArr);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static final <K, V> Map<K, V> m97648n(Map<K, ? extends V> map) {
        map.getClass();
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : C20793l0.m97640f(map);
        }
        return m97642h();
    }

    /* JADX INFO: renamed from: o */
    public static <K, V> Map<K, V> m97649o(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: p */
    public static <K, V> Map<K, V> m97650p(Map<? extends K, ? extends V> map, C20232n<? extends K, ? extends V> c20232n) {
        map.getClass();
        c20232n.getClass();
        if (map.isEmpty()) {
            return C20793l0.m97639e(c20232n);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(c20232n.m95608c(), c20232n.m95609d());
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: q */
    public static final <K, V> void m97651q(Map<? super K, ? super V> map, Iterable<? extends C20232n<? extends K, ? extends V>> iterable) {
        map.getClass();
        iterable.getClass();
        for (C20232n<? extends K, ? extends V> c20232n : iterable) {
            map.put(c20232n.m95606a(), c20232n.m95607b());
        }
    }

    /* JADX INFO: renamed from: r */
    public static final <K, V> void m97652r(Map<? super K, ? super V> map, C20232n<? extends K, ? extends V>[] c20232nArr) {
        map.getClass();
        c20232nArr.getClass();
        for (C20232n<? extends K, ? extends V> c20232n : c20232nArr) {
            map.put(c20232n.m95606a(), c20232n.m95607b());
        }
    }

    /* JADX INFO: renamed from: s */
    public static <K, V> Map<K, V> m97653s(Iterable<? extends C20232n<? extends K, ? extends V>> iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return m97648n(m97654t(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return m97642h();
        }
        if (size != 1) {
            return m97654t(iterable, new LinkedHashMap(C20793l0.m97638d(collection.size())));
        }
        return C20793l0.m97639e((C20232n) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    /* JADX INFO: renamed from: t */
    public static final <K, V, M extends Map<? super K, ? super V>> M m97654t(Iterable<? extends C20232n<? extends K, ? extends V>> iterable, M m10) {
        iterable.getClass();
        m10.getClass();
        m97651q(m10, iterable);
        return m10;
    }

    /* JADX INFO: renamed from: u */
    public static <K, V> Map<K, V> m97655u(Map<? extends K, ? extends V> map) {
        map.getClass();
        int size = map.size();
        if (size != 0) {
            return size != 1 ? m97658x(map) : C20793l0.m97640f(map);
        }
        return m97642h();
    }

    /* JADX INFO: renamed from: v */
    public static <K, V> Map<K, V> m97656v(C20232n<? extends K, ? extends V>[] c20232nArr) {
        c20232nArr.getClass();
        int length = c20232nArr.length;
        if (length != 0) {
            return length != 1 ? m97657w(c20232nArr, new LinkedHashMap(C20793l0.m97638d(c20232nArr.length))) : C20793l0.m97639e(c20232nArr[0]);
        }
        return m97642h();
    }

    /* JADX INFO: renamed from: w */
    public static final <K, V, M extends Map<? super K, ? super V>> M m97657w(C20232n<? extends K, ? extends V>[] c20232nArr, M m10) {
        c20232nArr.getClass();
        m10.getClass();
        m97652r(m10, c20232nArr);
        return m10;
    }

    /* JADX INFO: renamed from: x */
    public static <K, V> Map<K, V> m97658x(Map<? extends K, ? extends V> map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
