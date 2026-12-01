package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p94<K, V> implements Map<K, V>, Serializable {
    /* JADX INFO: renamed from: a */
    public static p94 m54186a() {
        return ob4.f53775d;
    }

    /* JADX INFO: renamed from: b */
    public static p94 m54187b(Object obj, Object obj2) {
        g84.m49657a("dialog_not_shown_reason", obj2);
        return ob4.m53787j(1, new Object[]{"dialog_not_shown_reason", obj2}, null);
    }

    /* JADX INFO: renamed from: c */
    public static p94 m54188c(Map map) {
        if ((map instanceof p94) && !(map instanceof SortedMap)) {
            p94 p94Var = (p94) map;
            p94Var.mo53791i();
            return p94Var;
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        o94 o94Var = new o94(setEntrySet != null ? setEntrySet.size() : 4);
        o94Var.m53768b(setEntrySet);
        return o94Var.m53769c();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    public abstract w94 entrySet();

    /* JADX INFO: renamed from: e */
    public abstract w94 keySet();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return ua4.m56454a(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public abstract h94 values();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return yb4.m58196c(entrySet());
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo53791i();

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return ua4.m56455b(this);
    }
}
