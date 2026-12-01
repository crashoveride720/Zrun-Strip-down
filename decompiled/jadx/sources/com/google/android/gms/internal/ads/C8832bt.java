package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bt */
/* JADX INFO: loaded from: classes4.dex */
public final class C8832bt extends AbstractC9499tq {

    /* JADX INFO: renamed from: b */
    public Long f44682b;

    /* JADX INFO: renamed from: c */
    public Boolean f44683c;

    /* JADX INFO: renamed from: d */
    public Boolean f44684d;

    public C8832bt(String str) {
        HashMap mapM56320b = AbstractC9499tq.m56320b(str);
        if (mapM56320b != null) {
            this.f44682b = (Long) mapM56320b.get(0);
            this.f44683c = (Boolean) mapM56320b.get(1);
            this.f44684d = (Boolean) mapM56320b.get(2);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9499tq
    /* JADX INFO: renamed from: a */
    public final HashMap mo47277a() {
        HashMap map = new HashMap();
        map.put(0, this.f44682b);
        map.put(1, this.f44683c);
        map.put(2, this.f44684d);
        return map;
    }
}
