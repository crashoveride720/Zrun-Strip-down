package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public class u74 extends n74 implements SortedMap {

    /* JADX INFO: renamed from: e */
    public SortedSet f57810e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ a84 f57811f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u74(a84 a84Var, SortedMap sortedMap) {
        super(a84Var, sortedMap);
        Objects.requireNonNull(a84Var);
        this.f57811f = a84Var;
    }

    /* JADX INFO: renamed from: c */
    public SortedSet mo54978c() {
        return new v74(this.f57811f, mo54980e());
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return mo54980e().comparator();
    }

    @Override // com.google.android.gms.internal.ads.n74, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f57810e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetMo54978c = mo54978c();
        this.f57810e = sortedSetMo54978c;
        return sortedSetMo54978c;
    }

    /* JADX INFO: renamed from: e */
    public SortedMap mo54980e() {
        return (SortedMap) this.f53166c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return mo54980e().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new u74(this.f57811f, mo54980e().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return mo54980e().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new u74(this.f57811f, mo54980e().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new u74(this.f57811f, mo54980e().tailMap(obj));
    }
}
