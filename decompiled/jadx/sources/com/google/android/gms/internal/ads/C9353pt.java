package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pt */
/* JADX INFO: loaded from: classes4.dex */
public final class C9353pt extends AbstractC9499tq {

    /* JADX INFO: renamed from: b */
    public Long f54637b;

    /* JADX INFO: renamed from: c */
    public Long f54638c;

    /* JADX INFO: renamed from: d */
    public Long f54639d;

    /* JADX INFO: renamed from: e */
    public Long f54640e;

    /* JADX INFO: renamed from: f */
    public Long f54641f;

    public C9353pt(String str) {
        HashMap mapM56320b = AbstractC9499tq.m56320b(str);
        if (mapM56320b != null) {
            this.f54637b = (Long) mapM56320b.get(0);
            this.f54638c = (Long) mapM56320b.get(1);
            this.f54639d = (Long) mapM56320b.get(2);
            this.f54640e = (Long) mapM56320b.get(3);
            this.f54641f = (Long) mapM56320b.get(4);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9499tq
    /* JADX INFO: renamed from: a */
    public final HashMap mo47277a() {
        HashMap map = new HashMap();
        map.put(0, this.f54637b);
        map.put(1, this.f54638c);
        map.put(2, this.f54639d);
        map.put(3, this.f54640e);
        map.put(4, this.f54641f);
        return map;
    }
}
