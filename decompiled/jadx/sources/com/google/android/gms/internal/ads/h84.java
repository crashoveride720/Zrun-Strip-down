package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class h84 extends AbstractCollection {

    /* JADX INFO: renamed from: a */
    public final Collection f49151a;

    /* JADX INFO: renamed from: b */
    public final i64 f49152b;

    public h84(Collection collection, i64 i64Var) {
        this.f49151a = collection;
        this.f49152b = i64Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        g64.m49630a(this.f49152b.mo48098a(obj));
        return this.f49151a.add(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            g64.m49630a(this.f49152b.mo48098a(it.next()));
        }
        return this.f49151a.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        aa4.m46134a(this.f49151a, this.f49152b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (i84.m50645a(this.f49151a, obj)) {
            return this.f49152b.mo48098a(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        i64 i64Var = this.f49152b;
        Iterator it = this.f49151a.iterator();
        g64.m49639j(i64Var, "predicate");
        int i10 = 0;
        while (it.hasNext()) {
            if (i64Var.mo48098a(it.next())) {
                return i10 == -1;
            }
            i10++;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f49151a.iterator();
        it.getClass();
        i64 i64Var = this.f49152b;
        i64Var.getClass();
        return new ba4(it, i64Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return contains(obj) && this.f49151a.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = this.f49151a.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f49152b.mo48098a(next) && collection.contains(next)) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        Iterator it = this.f49151a.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f49152b.mo48098a(next) && !collection.contains(next)) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator it = this.f49151a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (this.f49152b.mo48098a(it.next())) {
                i10++;
            }
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return oa4.m53776a(iterator()).toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return oa4.m53776a(iterator()).toArray(objArr);
    }
}
