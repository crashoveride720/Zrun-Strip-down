package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class i91 implements j91 {

    /* JADX INFO: renamed from: a */
    public final Map f49794a;

    public i91(Map map) {
        this.f49794a = map;
    }

    @Override // com.google.android.gms.internal.ads.j91
    /* JADX INFO: renamed from: a */
    public final ef2 mo49835a(int i10, String str) {
        return (ef2) this.f49794a.get(str);
    }
}
