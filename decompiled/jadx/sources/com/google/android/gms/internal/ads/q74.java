package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class q74 extends ra4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ a84 f54858b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q74(a84 a84Var, Map map) {
        super(map);
        Objects.requireNonNull(a84Var);
        this.f54858b = a84Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        fa4.m49161b(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f55488a.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f55488a.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f55488a.keySet().hashCode();
    }

    @Override // com.google.android.gms.internal.ads.ra4, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new p74(this, this.f55488a.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.f55488a.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        a84 a84Var = this.f54858b;
        a84Var.m46092s(a84Var.m46091r() - size);
        return size > 0;
    }
}
