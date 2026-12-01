package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ks */
/* JADX INFO: loaded from: classes4.dex */
public final class C9164ks extends AbstractC9499tq {

    /* JADX INFO: renamed from: b */
    public Long f51581b;

    /* JADX INFO: renamed from: c */
    public Long f51582c;

    /* JADX INFO: renamed from: d */
    public Long f51583d;

    public C9164ks(String str) {
        HashMap mapM56320b = AbstractC9499tq.m56320b(str);
        if (mapM56320b != null) {
            this.f51581b = (Long) mapM56320b.get(0);
            this.f51582c = (Long) mapM56320b.get(1);
            this.f51583d = (Long) mapM56320b.get(2);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9499tq
    /* JADX INFO: renamed from: a */
    public final HashMap mo47277a() {
        HashMap map = new HashMap();
        map.put(0, this.f51581b);
        map.put(1, this.f51582c);
        map.put(2, this.f51583d);
        return map;
    }
}
