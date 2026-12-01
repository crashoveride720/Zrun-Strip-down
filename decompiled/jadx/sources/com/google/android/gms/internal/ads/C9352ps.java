package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ps */
/* JADX INFO: loaded from: classes4.dex */
public final class C9352ps extends AbstractC9499tq {

    /* JADX INFO: renamed from: b */
    public long f54619b;

    /* JADX INFO: renamed from: c */
    public long f54620c;

    public C9352ps(String str) {
        this.f54619b = -1L;
        this.f54620c = -1L;
        HashMap mapM56320b = AbstractC9499tq.m56320b(str);
        if (mapM56320b != null) {
            this.f54619b = ((Long) mapM56320b.get(0)).longValue();
            this.f54620c = ((Long) mapM56320b.get(1)).longValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9499tq
    /* JADX INFO: renamed from: a */
    public final HashMap mo47277a() {
        HashMap map = new HashMap();
        map.put(0, Long.valueOf(this.f54619b));
        map.put(1, Long.valueOf(this.f54620c));
        return map;
    }
}
