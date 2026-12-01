package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class g85 extends b94 {

    /* JADX INFO: renamed from: a */
    public final Map f48228a;

    public g85(Map map) {
        this.f48228a = map;
    }

    @Override // com.google.android.gms.internal.ads.b94, java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && super.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return super.m46885r(obj);
    }

    @Override // com.google.android.gms.internal.ads.b94, java.util.Map
    public final Set entrySet() {
        return yb4.m58195b(this.f48228a.entrySet(), new i64() { // from class: com.google.android.gms.internal.ads.d65
            @Override // com.google.android.gms.internal.ads.i64
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ boolean mo48098a(Object obj) {
                return ((Map.Entry) obj).getKey() != null;
            }
        });
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && super.m46886s(obj);
    }

    @Override // java.util.Map
    public final /* synthetic */ Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f48228a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return super.m46887t();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (this.f48228a.isEmpty()) {
            return true;
        }
        return super.size() == 1 && super.containsKey(null);
    }

    @Override // java.util.Map
    public final Set keySet() {
        return yb4.m58195b(this.f48228a.keySet(), new i64() { // from class: com.google.android.gms.internal.ads.e75
            @Override // com.google.android.gms.internal.ads.i64
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ boolean mo48098a(Object obj) {
                return ((String) obj) != null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.c94
    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object mo47700o() {
        return this.f48228a;
    }

    @Override // com.google.android.gms.internal.ads.b94
    /* JADX INFO: renamed from: q */
    public final Map mo46884q() {
        return this.f48228a;
    }

    @Override // com.google.android.gms.internal.ads.b94, java.util.Map
    public final int size() {
        return super.size() - (super.containsKey(null) ? 1 : 0);
    }
}
