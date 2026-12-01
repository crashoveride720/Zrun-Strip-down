package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ak */
/* JADX INFO: loaded from: classes4.dex */
public final class C8785ak {

    /* JADX INFO: renamed from: a */
    public final int f42806a;

    /* JADX INFO: renamed from: b */
    public final byte[] f42807b;

    /* JADX INFO: renamed from: c */
    public final Map f42808c;

    /* JADX INFO: renamed from: d */
    public final List f42809d;

    /* JADX INFO: renamed from: e */
    public final boolean f42810e;

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public C8785ak(int i10, byte[] bArr, Map map, boolean z10, long j10) {
        List arrayList;
        if (map == null) {
            arrayList = null;
        } else if (map.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new C9604wj((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(i10, bArr, map, arrayList, z10, j10);
    }

    public C8785ak(int i10, byte[] bArr, Map map, List list, boolean z10, long j10) {
        this.f42806a = i10;
        this.f42807b = bArr;
        this.f42808c = map;
        this.f42809d = list == null ? null : Collections.unmodifiableList(list);
        this.f42810e = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8785ak(int i10, byte[] bArr, boolean z10, long j10, List list) {
        Map treeMap;
        if (list == null) {
            treeMap = null;
        } else if (list.isEmpty()) {
            treeMap = Collections.EMPTY_MAP;
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C9604wj c9604wj = (C9604wj) it.next();
                treeMap.put(c9604wj.m57436a(), c9604wj.m57437b());
            }
        }
        this(i10, bArr, treeMap, list, z10, j10);
    }
}
