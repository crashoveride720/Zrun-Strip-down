package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public class v74 extends q74 implements SortedSet {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ a84 f58371c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v74(a84 a84Var, SortedMap sortedMap) {
        super(a84Var, sortedMap);
        Objects.requireNonNull(a84Var);
        this.f58371c = a84Var;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return mo55563e().comparator();
    }

    /* JADX INFO: renamed from: e */
    public SortedMap mo55563e() {
        return (SortedMap) this.f55488a;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return mo55563e().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new v74(this.f58371c, mo55563e().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return mo55563e().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new v74(this.f58371c, mo55563e().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new v74(this.f58371c, mo55563e().tailMap(obj));
    }
}
