package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class zo2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Set f61193a;

    public zo2(Set set) {
        this.f61193a = set;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f61193a.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return jf4.m51318a(new yo2(arrayList, null));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 8;
    }
}
