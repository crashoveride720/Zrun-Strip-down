package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.wg */
/* JADX INFO: loaded from: classes4.dex */
public final class C10194wg extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final C10194wg f62169b;

    /* JADX INFO: renamed from: a */
    public boolean f62170a;

    static {
        C10194wg c10194wg = new C10194wg();
        f62169b = c10194wg;
        c10194wg.f62170a = false;
    }

    public C10194wg() {
        this.f62170a = true;
    }

    /* JADX INFO: renamed from: a */
    public static C10194wg m59440a() {
        return f62169b;
    }

    /* JADX INFO: renamed from: i */
    public static int m59441i(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC9749ag) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM58988b = C9833eg.m58988b(length, bArr, 0, length);
        if (iM58988b == 0) {
            return 1;
        }
        return iM58988b;
    }

    /* JADX INFO: renamed from: b */
    public final C10194wg m59442b() {
        return isEmpty() ? new C10194wg() : new C10194wg(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m59443c() {
        this.f62170a = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m59446j();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m59444d(C10194wg c10194wg) {
        m59446j();
        if (c10194wg.isEmpty()) {
            return;
        }
        putAll(c10194wg);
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
    public final boolean m59445f() {
        return this.f62170a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iM59441i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM59441i += m59441i(entry.getValue()) ^ m59441i(entry.getKey());
        }
        return iM59441i;
    }

    /* JADX INFO: renamed from: j */
    public final void m59446j() {
        if (!this.f62170a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m59446j();
        Charset charset = C9833eg.f61743a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m59446j();
        for (Object obj : map.keySet()) {
            Charset charset = C9833eg.f61743a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m59446j();
        return super.remove(obj);
    }

    public C10194wg(Map map) {
        super(map);
        this.f62170a = true;
    }
}
