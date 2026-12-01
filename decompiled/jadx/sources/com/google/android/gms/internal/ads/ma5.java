package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ma5 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final ma5 f52524b;

    /* JADX INFO: renamed from: a */
    public boolean f52525a;

    static {
        ma5 ma5Var = new ma5();
        f52524b = ma5Var;
        ma5Var.f52525a = false;
    }

    public ma5() {
        this.f52525a = true;
    }

    /* JADX INFO: renamed from: a */
    public static ma5 m52754a() {
        return f52524b;
    }

    /* JADX INFO: renamed from: i */
    public static int m52755i(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof p95) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM57779c = x95.m57779c(length, bArr, 0, length);
        if (iM57779c == 0) {
            return 1;
        }
        return iM57779c;
    }

    /* JADX INFO: renamed from: b */
    public final void m52756b(ma5 ma5Var) {
        m52760j();
        if (ma5Var.isEmpty()) {
            return;
        }
        putAll(ma5Var);
    }

    /* JADX INFO: renamed from: c */
    public final ma5 m52757c() {
        return isEmpty() ? new ma5() : new ma5(this);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m52760j();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m52758d() {
        this.f52525a = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m52759f() {
        return this.f52525a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iM52755i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM52755i += m52755i(entry.getValue()) ^ m52755i(entry.getKey());
        }
        return iM52755i;
    }

    /* JADX INFO: renamed from: j */
    public final void m52760j() {
        if (!this.f52525a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m52760j();
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m52760j();
        for (Object obj : map.keySet()) {
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m52760j();
        return super.remove(obj);
    }

    public ma5(Map map) {
        super(map);
        this.f52525a = true;
    }
}
