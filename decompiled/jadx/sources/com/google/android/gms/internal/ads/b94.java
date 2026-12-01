package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b94 extends c94 implements Map {
    @Override // java.util.Map
    public final void clear() {
        mo46884q().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return mo46884q().containsKey(obj);
    }

    @Override // java.util.Map
    public abstract Set entrySet();

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return mo46884q().put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        mo46884q().putAll(map);
    }

    /* JADX INFO: renamed from: q */
    public abstract Map mo46884q();

    /* JADX INFO: renamed from: r */
    public final boolean m46885r(Object obj) {
        pa4 pa4Var = new pa4(entrySet().iterator());
        if (obj == null) {
            while (pa4Var.hasNext()) {
                if (pa4Var.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (pa4Var.hasNext()) {
            if (obj.equals(pa4Var.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return mo46884q().remove(obj);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m46886s(Object obj) {
        return ua4.m56454a(this, obj);
    }

    @Override // java.util.Map
    public int size() {
        return mo46884q().size();
    }

    /* JADX INFO: renamed from: t */
    public final int m46887t() {
        return yb4.m58196c(entrySet());
    }

    @Override // java.util.Map
    public final Collection values() {
        return mo46884q().values();
    }
}
