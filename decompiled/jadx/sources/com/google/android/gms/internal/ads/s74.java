package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public final class s74 extends v74 implements NavigableSet {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ a84 f56281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s74(a84 a84Var, NavigableMap navigableMap) {
        super(a84Var, navigableMap);
        Objects.requireNonNull(a84Var);
        this.f56281d = a84Var;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f55488a)).ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new s74(this.f56281d, ((NavigableMap) ((SortedMap) this.f55488a)).descendingMap());
    }

    @Override // com.google.android.gms.internal.ads.v74
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SortedMap mo55563e() {
        return (NavigableMap) ((SortedMap) this.f55488a);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f55488a)).floorKey(obj);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z10) {
        return new s74(this.f56281d, ((NavigableMap) ((SortedMap) this.f55488a)).headMap(obj, z10));
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f55488a)).higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f55488a)).lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return fa4.m49160a(iterator());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return fa4.m49160a(descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        return new s74(this.f56281d, ((NavigableMap) ((SortedMap) this.f55488a)).subMap(obj, z10, obj2, z11));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z10) {
        return new s74(this.f56281d, ((NavigableMap) ((SortedMap) this.f55488a)).tailMap(obj, z10));
    }

    @Override // com.google.android.gms.internal.ads.v74, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // com.google.android.gms.internal.ads.v74, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // com.google.android.gms.internal.ads.v74, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }
}
