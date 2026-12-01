package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class lb4 extends w94 {

    /* JADX INFO: renamed from: c */
    public final transient p94 f51930c;

    /* JADX INFO: renamed from: d */
    public final transient m94 f51931d;

    public lb4(p94 p94Var, m94 m94Var) {
        this.f51930c = p94Var;
        this.f51931d = m94Var;
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f51930c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.ads.w94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public final cc4 iterator() {
        return this.f51931d.listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.f51931d.listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.w94, com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: j */
    public final m94 mo50274j() {
        return this.f51931d;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: o */
    public final int mo50276o(Object[] objArr, int i10) {
        return this.f51931d.mo50276o(objArr, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f51930c.size();
    }
}
