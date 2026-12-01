package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class j74 extends a84 implements ha4 {
    public j74(Map map) {
        super(map);
    }

    @Override // com.google.android.gms.internal.ads.a84
    /* JADX INFO: renamed from: h */
    public final Collection mo46082h(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.android.gms.internal.ads.a84
    /* JADX INFO: renamed from: i */
    public final Collection mo46083i(Object obj, Collection collection) {
        return m46086l(obj, (List) collection, null);
    }
}
