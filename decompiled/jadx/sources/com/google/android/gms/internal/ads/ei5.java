package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ei5 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final List f46967a;

    /* JADX INFO: renamed from: b */
    public final List f46968b;

    static {
        th5.m56149a(Collections.EMPTY_SET);
    }

    public /* synthetic */ ei5(List list, List list2, ci5 ci5Var) {
        this.f46967a = list;
        this.f46968b = list2;
    }

    /* JADX INFO: renamed from: a */
    public static di5 m48742a(int i10, int i11) {
        return new di5(i10, i11, null);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set mo45900p() {
        List list = this.f46967a;
        int size = list.size();
        List list2 = this.f46968b;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Collection collection = (Collection) ((bi5) list2.get(i10)).mo45900p();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetM54281b = ph5.m54281b(size);
        int size3 = list.size();
        for (int i11 = 0; i11 < size3; i11++) {
            Object objMo45900p = ((bi5) list.get(i11)).mo45900p();
            objMo45900p.getClass();
            hashSetM54281b.add(objMo45900p);
        }
        int size4 = arrayList.size();
        for (int i12 = 0; i12 < size4; i12++) {
            for (Object obj : (Collection) arrayList.get(i12)) {
                obj.getClass();
                hashSetM54281b.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSetM54281b);
    }
}
