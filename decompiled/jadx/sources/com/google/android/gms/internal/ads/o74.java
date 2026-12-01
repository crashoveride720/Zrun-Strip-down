package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class o74 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f53713a;

    /* JADX INFO: renamed from: b */
    public Collection f53714b;

    /* JADX INFO: renamed from: c */
    public Iterator f53715c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ a84 f53716d;

    public o74(a84 a84Var) {
        Objects.requireNonNull(a84Var);
        this.f53716d = a84Var;
        this.f53713a = a84Var.m46090q().entrySet().iterator();
        this.f53714b = null;
        this.f53715c = da4.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53713a.hasNext() || this.f53715c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f53715c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f53713a.next();
            entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f53714b = collection;
            this.f53715c = collection.iterator();
        }
        return this.f53715c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f53715c.remove();
        Collection collection = this.f53714b;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f53713a.remove();
        }
        a84 a84Var = this.f53716d;
        a84Var.m46092s(a84Var.m46091r() - 1);
    }
}
