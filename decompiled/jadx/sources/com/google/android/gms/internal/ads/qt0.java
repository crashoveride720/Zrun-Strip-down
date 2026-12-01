package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class qt0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f55154a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f55155b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f55156c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f55157d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ xt0 f55158e;

    public qt0(xt0 xt0Var, String str, String str2, int i10, int i11, boolean z10) {
        this.f55154a = str;
        this.f55155b = str2;
        this.f55156c = i10;
        this.f55157d = i11;
        Objects.requireNonNull(xt0Var);
        this.f55158e = xt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f55154a);
        map.put("cachedSrc", this.f55155b);
        map.put("bytesLoaded", Integer.toString(this.f55156c));
        map.put("totalBytes", Integer.toString(this.f55157d));
        map.put("cacheReady", "0");
        this.f55158e.m57972u("onPrecacheEvent", map);
    }
}
