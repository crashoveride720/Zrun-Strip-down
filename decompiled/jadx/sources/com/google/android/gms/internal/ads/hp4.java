package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class hp4 {

    /* JADX INFO: renamed from: a */
    public final ip4 f49390a;

    /* JADX INFO: renamed from: b */
    public final long[] f49391b;

    public hp4(hp4 hp4Var) {
        this.f49390a = new ip4(hp4Var.f49390a);
        this.f49391b = Arrays.copyOf(hp4Var.f49391b, 10);
    }

    public hp4(ip4 ip4Var, long[] jArr) {
        this.f49390a = ip4Var;
        this.f49391b = jArr;
    }
}
