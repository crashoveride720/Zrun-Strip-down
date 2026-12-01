package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class t94 extends h94 {

    /* JADX INFO: renamed from: b */
    public final transient u94 f56904b;

    public t94(u94 u94Var) {
        this.f56904b = u94Var;
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f56904b.mo48114f(obj);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public final cc4 iterator() {
        return new r94(this.f56904b);
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new r94(this.f56904b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: o */
    public final int mo50276o(Object[] objArr, int i10) {
        dc4 dc4VarListIterator = ((m94) this.f56904b.f57838d.values()).listIterator(0);
        while (dc4VarListIterator.hasNext()) {
            i10 = ((h94) dc4VarListIterator.next()).mo50276o(objArr, i10);
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f56904b.f57839e;
    }
}
