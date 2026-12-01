package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9004gf implements InterfaceC9598wd {

    /* JADX INFO: renamed from: a */
    public final C9710ze f48300a;

    /* JADX INFO: renamed from: b */
    public final long[] f48301b;

    /* JADX INFO: renamed from: c */
    public final Map f48302c;

    /* JADX INFO: renamed from: d */
    public final Map f48303d;

    /* JADX INFO: renamed from: e */
    public final Map f48304e;

    public C9004gf(C9710ze c9710ze, Map map, Map map2, Map map3) {
        this.f48300a = c9710ze;
        this.f48303d = map2;
        this.f48304e = map3;
        this.f48302c = Collections.unmodifiableMap(map);
        this.f48301b = c9710ze.m58672g();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9598wd
    /* JADX INFO: renamed from: a */
    public final List mo49704a(long j10) {
        return this.f48300a.m58673h(j10, this.f48302c, this.f48303d, this.f48304e);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9598wd
    /* JADX INFO: renamed from: b */
    public final long mo49705b(int i10) {
        return this.f48301b[i10];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9598wd
    /* JADX INFO: renamed from: k */
    public final int mo49706k() {
        return this.f48301b.length;
    }
}
