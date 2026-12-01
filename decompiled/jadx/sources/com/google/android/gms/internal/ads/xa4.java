package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class xa4 extends bb4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Comparator f59674a;

    public xa4(Comparator comparator) {
        this.f59674a = comparator;
    }

    @Override // com.google.android.gms.internal.ads.bb4
    /* JADX INFO: renamed from: a */
    public final Map mo46902a() {
        return new TreeMap(this.f59674a);
    }
}
