package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import p614rp.C18227h;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a84 extends d84 implements Serializable {

    /* JADX INFO: renamed from: d */
    public final transient Map f42631d;

    /* JADX INFO: renamed from: e */
    public transient int f42632e;

    public a84(Map map) {
        g64.m49630a(map.isEmpty());
        this.f42631d = map;
    }

    @Override // com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: G0 */
    public final void mo46078G0() {
        Map map = this.f42631d;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f42632e = 0;
    }

    @Override // com.google.android.gms.internal.ads.d84
    /* JADX INFO: renamed from: b */
    public final Collection mo46079b() {
        return new c84(this);
    }

    @Override // com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: c */
    public final boolean mo46080c(Object obj, Object obj2) {
        Map map = this.f42631d;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f42632e++;
            return true;
        }
        Collection collectionMo46085k = mo46085k();
        if (!collectionMo46085k.add(obj2)) {
            C18227h.m88594a("New Collection violated the Collection spec");
            return false;
        }
        this.f42632e++;
        map.put(obj, collectionMo46085k);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.d84
    /* JADX INFO: renamed from: d */
    public final Iterator mo46081d() {
        return new k74(this);
    }

    /* JADX INFO: renamed from: h */
    public abstract Collection mo46082h(Collection collection);

    /* JADX INFO: renamed from: i */
    public abstract Collection mo46083i(Object obj, Collection collection);

    @Override // com.google.android.gms.internal.ads.va4
    /* JADX INFO: renamed from: j */
    public final int mo46084j() {
        return this.f42632e;
    }

    /* JADX INFO: renamed from: k */
    public abstract Collection mo46085k();

    /* JADX INFO: renamed from: l */
    public final List m46086l(Object obj, List list, x74 x74Var) {
        return list instanceof RandomAccess ? new t74(this, obj, list, x74Var) : new z74(this, obj, list, x74Var);
    }

    /* JADX INFO: renamed from: n */
    public final Set m46087n() {
        Map map = this.f42631d;
        if (map instanceof NavigableMap) {
            return new s74(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new v74(this, (SortedMap) map) : new q74(this, map);
    }

    /* JADX INFO: renamed from: o */
    public final Map m46088o() {
        Map map = this.f42631d;
        if (map instanceof NavigableMap) {
            return new r74(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new u74(this, (SortedMap) map) : new n74(this, map);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m46089p(Object obj) {
        Object objRemove;
        try {
            objRemove = this.f42631d.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f42632e -= size;
        }
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Map m46090q() {
        return this.f42631d;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int m46091r() {
        return this.f42632e;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m46092s(int i10) {
        this.f42632e = i10;
    }
}
