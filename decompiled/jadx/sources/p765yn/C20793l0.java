package p765yn;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import p739xn.C20232n;
import p790zn.C21367d;

/* JADX INFO: renamed from: yn.l0 */
/* JADX INFO: loaded from: classes5.dex */
public class C20793l0 extends C20791k0 {
    /* JADX INFO: renamed from: b */
    public static <K, V> Map<K, V> m97636b(Map<K, V> map) {
        map.getClass();
        return ((C21367d) map).m99556n();
    }

    /* JADX INFO: renamed from: c */
    public static <K, V> Map<K, V> m97637c() {
        return new C21367d();
    }

    /* JADX INFO: renamed from: d */
    public static int m97638d(int i10) {
        if (i10 < 0) {
            return i10;
        }
        if (i10 < 3) {
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) ((i10 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public static <K, V> Map<K, V> m97639e(C20232n<? extends K, ? extends V> c20232n) {
        c20232n.getClass();
        Map<K, V> mapSingletonMap = Collections.singletonMap(c20232n.m95608c(), c20232n.m95609d());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: f */
    public static final <K, V> Map<K, V> m97640f(Map<? extends K, ? extends V> map) {
        map.getClass();
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> mapSingletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: g */
    public static <K extends Comparable<? super K>, V> SortedMap<K, V> m97641g(Map<? extends K, ? extends V> map) {
        map.getClass();
        return new TreeMap(map);
    }
}
