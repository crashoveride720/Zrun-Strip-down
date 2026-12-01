package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.q5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9366q5 {

    /* JADX INFO: renamed from: a */
    public final Map f54811a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m54590a(C9328p5 c9328p5) {
        long[] jArr = c9328p5.f54220e;
        if (jArr.length > 0) {
            Map map = this.f54811a;
            if (map.containsKey(Long.valueOf(jArr[0]))) {
                return;
            }
            map.put(Long.valueOf(jArr[0]), c9328p5);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C9328p5 m54591b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C9328p5 c9328p5 : this.f54811a.values()) {
            arrayList.add(c9328p5.f54217b);
            arrayList2.add(c9328p5.f54218c);
            arrayList3.add(c9328p5.f54219d);
            arrayList4.add(c9328p5.f54220e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int i10 = (int) length;
        g64.m49634e(length == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", length);
        int[] iArr3 = new int[i10];
        int i11 = 0;
        for (int[] iArr4 : iArr) {
            int length2 = iArr4.length;
            System.arraycopy(iArr4, 0, iArr3, i11, length2);
            i11 += length2;
        }
        return new C9328p5(iArr3, id4.m50682a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), id4.m50682a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), id4.m50682a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    /* JADX INFO: renamed from: c */
    public final int m54592c() {
        return this.f54811a.size();
    }
}
