package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ft */
/* JADX INFO: loaded from: classes4.dex */
public final class C8980ft extends AbstractC9499tq {

    /* JADX INFO: renamed from: b */
    public Long f47732b;

    /* JADX INFO: renamed from: c */
    public Long f47733c;

    public C8980ft(String str) {
        HashMap mapM56320b = AbstractC9499tq.m56320b(str);
        if (mapM56320b != null) {
            this.f47732b = (Long) mapM56320b.get(0);
            this.f47733c = (Long) mapM56320b.get(1);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9499tq
    /* JADX INFO: renamed from: a */
    public final HashMap mo47277a() {
        HashMap map = new HashMap();
        map.put(0, this.f47732b);
        map.put(1, this.f47733c);
        return map;
    }
}
