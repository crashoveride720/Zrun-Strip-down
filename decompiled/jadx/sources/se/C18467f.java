package se;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p743y0.C20363a;
import p743y0.C20365c;

/* JADX INFO: renamed from: se.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C18467f {
    /* JADX INFO: renamed from: a */
    public static <K, V> Map<K, V> m89629a(K k10, V v10, K k11, V v11, K k12, V v12) {
        Map mapM89634f = m89634f(3, false);
        mapM89634f.put(k10, v10);
        mapM89634f.put(k11, v11);
        mapM89634f.put(k12, v12);
        return Collections.unmodifiableMap(mapM89634f);
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> Map<K, V> m89630b(K[] kArr, V[] vArr) {
        int length = kArr.length;
        int length2 = vArr.length;
        if (length != length2) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 44 + String.valueOf(length2).length());
            sb2.append("Key and values array lengths not equal: ");
            sb2.append(length);
            sb2.append(" != ");
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (length == 0) {
            return Collections.EMPTY_MAP;
        }
        if (length == 1) {
            return Collections.singletonMap(kArr[0], vArr[0]);
        }
        Map mapM89634f = m89634f(length, false);
        for (int i10 = 0; i10 < kArr.length; i10++) {
            mapM89634f.put(kArr[i10], vArr[i10]);
        }
        return Collections.unmodifiableMap(mapM89634f);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static <T> Set<T> m89631c(T t10, T t11, T t12) {
        Set setM89633e = m89633e(3, false);
        setM89633e.add(t10);
        setM89633e.add(t11);
        setM89633e.add(t12);
        return Collections.unmodifiableSet(setM89633e);
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static <T> Set<T> m89632d(T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.EMPTY_SET;
        }
        if (length == 1) {
            return Collections.singleton(tArr[0]);
        }
        if (length == 2) {
            T t10 = tArr[0];
            T t11 = tArr[1];
            Set setM89633e = m89633e(2, false);
            setM89633e.add(t10);
            setM89633e.add(t11);
            return Collections.unmodifiableSet(setM89633e);
        }
        if (length == 3) {
            return m89631c(tArr[0], tArr[1], tArr[2]);
        }
        if (length != 4) {
            Set setM89633e2 = m89633e(length, false);
            Collections.addAll(setM89633e2, tArr);
            return Collections.unmodifiableSet(setM89633e2);
        }
        T t12 = tArr[0];
        T t13 = tArr[1];
        T t14 = tArr[2];
        T t15 = tArr[3];
        Set setM89633e3 = m89633e(4, false);
        setM89633e3.add(t12);
        setM89633e3.add(t13);
        setM89633e3.add(t14);
        setM89633e3.add(t15);
        return Collections.unmodifiableSet(setM89633e3);
    }

    /* JADX INFO: renamed from: e */
    public static Set m89633e(int i10, boolean z10) {
        if (i10 <= (true != z10 ? 256 : 128)) {
            return new C20365c(i10);
        }
        return new HashSet(i10, true != z10 ? 1.0f : 0.75f);
    }

    /* JADX INFO: renamed from: f */
    public static Map m89634f(int i10, boolean z10) {
        return i10 <= 256 ? new C20363a(i10) : new HashMap(i10, 1.0f);
    }
}
