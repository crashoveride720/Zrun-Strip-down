package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class fb4 extends hb4 implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final fb4 f47455a = new fb4();

    @Override // com.google.android.gms.internal.ads.hb4
    /* JADX INFO: renamed from: a */
    public final hb4 mo49166a() {
        return qb4.f54904a;
    }

    @Override // com.google.android.gms.internal.ads.hb4, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
