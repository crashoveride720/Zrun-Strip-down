package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9573vq extends AbstractC9499tq {

    /* JADX INFO: renamed from: b */
    public String f58718b;

    /* JADX INFO: renamed from: c */
    public long f58719c;

    /* JADX INFO: renamed from: d */
    public String f58720d;

    /* JADX INFO: renamed from: e */
    public String f58721e;

    /* JADX INFO: renamed from: f */
    public String f58722f;

    public C9573vq(String str) {
        this.f58718b = "E";
        this.f58719c = -1L;
        this.f58720d = "E";
        this.f58721e = "E";
        this.f58722f = "E";
        HashMap mapM56320b = AbstractC9499tq.m56320b(str);
        if (mapM56320b != null) {
            this.f58718b = mapM56320b.get(0) == null ? "E" : (String) mapM56320b.get(0);
            this.f58719c = mapM56320b.get(1) != null ? ((Long) mapM56320b.get(1)).longValue() : -1L;
            this.f58720d = mapM56320b.get(2) == null ? "E" : (String) mapM56320b.get(2);
            this.f58721e = mapM56320b.get(3) == null ? "E" : (String) mapM56320b.get(3);
            this.f58722f = mapM56320b.get(4) != null ? (String) mapM56320b.get(4) : "E";
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9499tq
    /* JADX INFO: renamed from: a */
    public final HashMap mo47277a() {
        HashMap map = new HashMap();
        map.put(0, this.f58718b);
        map.put(4, this.f58722f);
        map.put(3, this.f58721e);
        map.put(2, this.f58720d);
        map.put(1, Long.valueOf(this.f58719c));
        return map;
    }

    public C9573vq() {
        this.f58718b = "E";
        this.f58719c = -1L;
        this.f58720d = "E";
        this.f58721e = "E";
        this.f58722f = "E";
    }
}
