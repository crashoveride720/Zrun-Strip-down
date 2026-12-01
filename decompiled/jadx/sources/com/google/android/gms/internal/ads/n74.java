package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class n74 extends ta4 {

    /* JADX INFO: renamed from: c */
    public final transient Map f53166c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ a84 f53167d;

    public n74(a84 a84Var, Map map) {
        Objects.requireNonNull(a84Var);
        this.f53167d = a84Var;
        this.f53166c = map;
    }

    @Override // com.google.android.gms.internal.ads.ta4
    /* JADX INFO: renamed from: a */
    public final Set mo53302a() {
        return new l74(this);
    }

    /* JADX INFO: renamed from: b */
    public final Map.Entry m53303b(Map.Entry entry) {
        Object key = entry.getKey();
        return new AbstractMap.SimpleImmutableEntry(key, this.f53167d.mo46083i(key, (Collection) entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        a84 a84Var = this.f53167d;
        if (this.f53166c == a84Var.m46090q()) {
            a84Var.mo46078G0();
        } else {
            fa4.m49161b(new m74(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f53166c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f53166c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        Object obj2;
        Map map = this.f53166c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        return this.f53167d.mo46083i(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f53166c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.f53167d.m48115g();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f53166c.remove(obj);
        if (collection == null) {
            return null;
        }
        a84 a84Var = this.f53167d;
        Collection collectionMo46085k = a84Var.mo46085k();
        collectionMo46085k.addAll(collection);
        a84Var.m46092s(a84Var.m46091r() - collection.size());
        collection.clear();
        return collectionMo46085k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f53166c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f53166c.toString();
    }
}
