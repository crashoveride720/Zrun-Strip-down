package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d84<K, V> implements va4<K, V> {

    /* JADX INFO: renamed from: a */
    public transient Set f45773a;

    /* JADX INFO: renamed from: b */
    public transient Collection f45774b;

    /* JADX INFO: renamed from: c */
    public transient Map f45775c;

    @Override // com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: Q0 */
    public Collection mo48111Q0() {
        Collection collection = this.f45774b;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo46079b = mo46079b();
        this.f45774b = collectionMo46079b;
        return collectionMo46079b;
    }

    /* JADX INFO: renamed from: a */
    public abstract Set mo48112a();

    /* JADX INFO: renamed from: b */
    public abstract Collection mo46079b();

    /* JADX INFO: renamed from: d */
    public Iterator mo46081d() {
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public abstract Map mo48113e();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof va4) {
            return mo48116m().equals(((va4) obj).mo48116m());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo48114f(Object obj) {
        Iterator<V> it = mo48116m().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final Set m48115g() {
        Set set = this.f45773a;
        if (set != null) {
            return set;
        }
        Set setMo48112a = mo48112a();
        this.f45773a = setMo48112a;
        return setMo48112a;
    }

    public final int hashCode() {
        return mo48116m().hashCode();
    }

    @Override // com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: m */
    public Map mo48116m() {
        Map map = this.f45775c;
        if (map != null) {
            return map;
        }
        Map mapMo48113e = mo48113e();
        this.f45775c = mapMo48113e;
        return mapMo48113e;
    }

    public final String toString() {
        return mo48116m().toString();
    }
}
