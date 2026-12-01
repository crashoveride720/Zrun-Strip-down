package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public final class r74 extends u74 implements NavigableMap {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ a84 f55390g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r74(a84 a84Var, NavigableMap navigableMap) {
        super(a84Var, navigableMap);
        Objects.requireNonNull(a84Var);
        this.f55390g = a84Var;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry entryCeilingEntry = ((NavigableMap) ((SortedMap) this.f53166c)).ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return m53303b(entryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f53166c)).ceilingKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.u74
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new r74(this.f55390g, ((NavigableMap) ((SortedMap) this.f53166c)).descendingMap());
    }

    @Override // com.google.android.gms.internal.ads.u74
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SortedMap mo54980e() {
        return (NavigableMap) ((SortedMap) this.f53166c);
    }

    /* JADX INFO: renamed from: f */
    public final Map.Entry m54981f(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        a84 a84Var = this.f55390g;
        Collection collectionMo46085k = a84Var.mo46085k();
        collectionMo46085k.addAll((Collection) entry.getValue());
        it.remove();
        return new AbstractMap.SimpleImmutableEntry(entry.getKey(), a84Var.mo46082h(collectionMo46085k));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry entryFirstEntry = ((NavigableMap) ((SortedMap) this.f53166c)).firstEntry();
        if (entryFirstEntry == null) {
            return null;
        }
        return m53303b(entryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry entryFloorEntry = ((NavigableMap) ((SortedMap) this.f53166c)).floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return m53303b(entryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f53166c)).floorKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z10) {
        return new r74(this.f55390g, ((NavigableMap) ((SortedMap) this.f53166c)).headMap(obj, z10));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry entryHigherEntry = ((NavigableMap) ((SortedMap) this.f53166c)).higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return m53303b(entryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f53166c)).higherKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.u74
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final NavigableSet mo54978c() {
        return new s74(this.f55390g, (NavigableMap) ((SortedMap) this.f53166c));
    }

    @Override // com.google.android.gms.internal.ads.u74, com.google.android.gms.internal.ads.n74, java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Set keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry entryLastEntry = ((NavigableMap) ((SortedMap) this.f53166c)).lastEntry();
        if (entryLastEntry == null) {
            return null;
        }
        return m53303b(entryLastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry entryLowerEntry = ((NavigableMap) ((SortedMap) this.f53166c)).lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return m53303b(entryLowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f53166c)).lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return m54981f(entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return m54981f(descendingMap().entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        return new r74(this.f55390g, ((NavigableMap) ((SortedMap) this.f53166c)).subMap(obj, z10, obj2, z11));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z10) {
        return new r74(this.f55390g, ((NavigableMap) ((SortedMap) this.f53166c)).tailMap(obj, z10));
    }

    @Override // com.google.android.gms.internal.ads.u74, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // com.google.android.gms.internal.ads.u74, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // com.google.android.gms.internal.ads.u74, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
