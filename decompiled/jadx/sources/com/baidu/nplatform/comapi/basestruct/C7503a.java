package com.baidu.nplatform.comapi.basestruct;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.basestruct.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7503a {

    /* JADX INFO: renamed from: a */
    private int f36051a;

    /* JADX INFO: renamed from: b */
    private C7505c f36052b;

    /* JADX INFO: renamed from: c */
    private C7505c f36053c;

    /* JADX INFO: renamed from: d */
    private ArrayList<ArrayList<C7505c>> f36054d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C7505c> f36055e;

    /* JADX INFO: renamed from: a */
    public static C7503a m39791a(List<? extends Number> list) {
        if (list == null || list.size() < 2) {
            return null;
        }
        C7503a c7503a = new C7503a();
        int size = list.size();
        if (size >= 5) {
            c7503a.f36052b = new C7505c(list.get(0).doubleValue(), list.get(1).doubleValue());
            c7503a.f36053c = new C7505c(list.get(2).doubleValue(), list.get(3).doubleValue());
            c7503a.f36051a = (int) list.get(4).doubleValue();
            c7503a.f36054d = new ArrayList<>();
            int i10 = 7;
            if (size >= 7) {
                ArrayList<C7505c> arrayList = new ArrayList<>();
                C7505c c7505c = new C7505c(list.get(5).doubleValue(), list.get(6).doubleValue());
                arrayList.add(c7505c);
                while (true) {
                    int i11 = i10 + 1;
                    if (i11 >= size) {
                        c7503a.f36054d.add(arrayList);
                        return c7503a;
                    }
                    C7505c c7505c2 = new C7505c(c7505c.m39793a() + list.get(i10).doubleValue(), c7505c.m39798b() + list.get(i11).doubleValue());
                    arrayList.add(c7505c2);
                    i10 += 2;
                    c7505c = c7505c2;
                }
            }
        } else if (size >= 2) {
            C7505c c7505c3 = new C7505c(list.get(0).doubleValue(), list.get(1).doubleValue());
            ArrayList<C7505c> arrayList2 = new ArrayList<>();
            arrayList2.add(c7505c3);
            c7503a.f36052b = new C7505c(c7505c3);
            c7503a.f36053c = new C7505c(c7505c3);
            c7503a.f36051a = 1;
            ArrayList<ArrayList<C7505c>> arrayList3 = new ArrayList<>();
            c7503a.f36054d = arrayList3;
            arrayList3.add(arrayList2);
        }
        return c7503a;
    }

    public String toString() {
        return "ComplexPt [eType=" + this.f36051a + ", mLL=" + this.f36052b + ", mRu=" + this.f36053c + ", mGeoPt=" + this.f36054d + "]";
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C7505c> m39792a() {
        if (this.f36055e == null) {
            this.f36055e = new ArrayList<>();
            ArrayList<ArrayList<C7505c>> arrayList = this.f36054d;
            if (arrayList != null && arrayList.size() > 0 && this.f36054d.get(0).size() > 0) {
                Iterator<ArrayList<C7505c>> it = this.f36054d.iterator();
                while (it.hasNext()) {
                    this.f36055e.addAll(it.next());
                }
            }
        }
        return this.f36055e;
    }
}
