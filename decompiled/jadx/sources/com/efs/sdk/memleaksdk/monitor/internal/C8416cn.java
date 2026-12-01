package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15518n0;
import p614rp.C18254u0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cn */
/* JADX INFO: loaded from: classes3.dex */
public final class C8416cn<K, V> {

    /* JADX INFO: renamed from: a */
    int f40991a;

    /* JADX INFO: renamed from: b */
    final int f40992b;

    /* JADX INFO: renamed from: c */
    private final LinkedHashMap<K, V> f40993c;

    /* JADX INFO: renamed from: d */
    private int f40994d;

    /* JADX INFO: renamed from: e */
    private int f40995e;

    /* JADX INFO: renamed from: f */
    private int f40996f;

    public C8416cn(int i10) {
        this.f40992b = i10;
        if (i10 > 0) {
            this.f40993c = new LinkedHashMap<K, V>(i10, 0.75f, true) { // from class: com.efs.sdk.memleaksdk.monitor.internal.cn.1
                /* JADX INFO: renamed from: a */
                public Set m44494a() {
                    return super.entrySet();
                }

                /* JADX INFO: renamed from: b */
                public Set m44495b() {
                    return super.keySet();
                }

                /* JADX INFO: renamed from: c */
                public Collection m44496c() {
                    return super.values();
                }

                /* JADX INFO: renamed from: d */
                public int m44497d() {
                    return super.size();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Set<Map.Entry<K, V>> entrySet() {
                    return m44494a();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Set<K> keySet() {
                    return m44495b();
                }

                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry<K, V> entry) {
                    int size = size();
                    C8416cn c8416cn = C8416cn.this;
                    if (size <= c8416cn.f40992b) {
                        return false;
                    }
                    c8416cn.f40991a++;
                    return true;
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final int size() {
                    return m44497d();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Collection<V> values() {
                    return m44496c();
                }
            };
        } else {
            C18254u0.m88793a("maxSize=", i10, " <= 0");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final V m44492a(K k10) {
        V v10 = this.f40993c.get(k10);
        if (v10 != null) {
            this.f40995e++;
            return v10;
        }
        this.f40996f++;
        return null;
    }

    public String toString() {
        int i10 = this.f40995e;
        int i11 = this.f40996f + i10;
        int i12 = i11 != 0 ? (i10 * 100) / i11 : 0;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Arrays.copyOf(new Object[]{Integer.valueOf(this.f40992b), Integer.valueOf(this.f40995e), Integer.valueOf(this.f40996f), Integer.valueOf(i12)}, 4));
    }

    /* JADX INFO: renamed from: a */
    public final V m44493a(K k10, V v10) {
        this.f40994d++;
        return this.f40993c.put(k10, v10);
    }
}
