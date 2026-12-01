package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tt0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f57371a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f57372b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f57373c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f57374d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f57375e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f57376f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f57377g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f57378h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f57379i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xt0 f57380j;

    public tt0(xt0 xt0Var, String str, String str2, int i10, int i11, long j10, long j11, boolean z10, int i12, int i13) {
        this.f57371a = str;
        this.f57372b = str2;
        this.f57373c = i10;
        this.f57374d = i11;
        this.f57375e = j10;
        this.f57376f = j11;
        this.f57377g = z10;
        this.f57378h = i12;
        this.f57379i = i13;
        Objects.requireNonNull(xt0Var);
        this.f57380j = xt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f57371a);
        map.put("cachedSrc", this.f57372b);
        map.put("bytesLoaded", Integer.toString(this.f57373c));
        map.put("totalBytes", Integer.toString(this.f57374d));
        map.put("bufferedDuration", Long.toString(this.f57375e));
        map.put("totalDuration", Long.toString(this.f57376f));
        map.put("cacheReady", true != this.f57377g ? "0" : "1");
        map.put("playerCount", Integer.toString(this.f57378h));
        map.put("playerPreparedCount", Integer.toString(this.f57379i));
        this.f57380j.m57972u("onPrecacheEvent", map);
    }
}
