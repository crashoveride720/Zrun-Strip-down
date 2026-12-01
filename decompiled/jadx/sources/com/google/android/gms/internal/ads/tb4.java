package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class tb4 extends xb4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Set f56936a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Set f56937b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb4(Set set, Set set2) {
        super(null);
        this.f56936a = set;
        this.f56937b = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f56936a.contains(obj) && this.f56937b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f56936a.containsAll(collection) && this.f56937b.containsAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final cc4 iterator() {
        return new sb4(this, this.f56936a, this.f56937b);
    }

    @Override // com.google.android.gms.internal.ads.xb4
    /* JADX INFO: renamed from: g */
    public final int mo56082g() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.xb4
    /* JADX INFO: renamed from: h */
    public final int mo56083h() {
        return Math.min(xb4.m57794i(this.f56936a), xb4.m57794i(this.f56937b));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.f56937b, this.f56936a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f56936a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (this.f56937b.contains(it.next())) {
                i10++;
            }
        }
        return i10;
    }
}
