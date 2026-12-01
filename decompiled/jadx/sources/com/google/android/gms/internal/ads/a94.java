package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a94 extends c94 implements Collection {
    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        return mo46114q().addAll(collection);
    }

    @Override // java.util.Collection
    public final void clear() {
        mo46114q().clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return mo46114q().contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return mo46114q().containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return mo46114q().isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return mo46114q().iterator();
    }

    /* JADX INFO: renamed from: q */
    public abstract Collection mo46114q();

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return mo46114q().remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return mo46114q().removeAll(collection);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return mo46114q().retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return mo46114q().size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return mo46114q().toArray();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return mo46114q().toArray(objArr);
    }
}
