package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class na4 extends AbstractSequentialList implements Serializable {

    /* JADX INFO: renamed from: a */
    public final List f53229a;

    /* JADX INFO: renamed from: b */
    public final x54 f53230b;

    public na4(List list, x54 x54Var) {
        list.getClass();
        this.f53229a = list;
        this.f53230b = x54Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f53229a.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new ka4(this, this.f53229a.listIterator(i10));
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        this.f53229a.subList(i10, i11).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53229a.size();
    }
}
