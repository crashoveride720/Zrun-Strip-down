package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class rt0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f55793a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f55794b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f55795c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f55796d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f55797e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f55798f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f55799g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f55800h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f55801i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f55802j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ xt0 f55803k;

    public rt0(xt0 xt0Var, String str, String str2, long j10, long j11, long j12, long j13, long j14, boolean z10, int i10, int i11) {
        this.f55793a = str;
        this.f55794b = str2;
        this.f55795c = j10;
        this.f55796d = j11;
        this.f55797e = j12;
        this.f55798f = j13;
        this.f55799g = j14;
        this.f55800h = z10;
        this.f55801i = i10;
        this.f55802j = i11;
        Objects.requireNonNull(xt0Var);
        this.f55803k = xt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f55793a);
        map.put("cachedSrc", this.f55794b);
        map.put("bufferedDuration", Long.toString(this.f55795c));
        map.put("totalDuration", Long.toString(this.f55796d));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue()) {
            map.put("qoeLoadedBytes", Long.toString(this.f55797e));
            map.put("qoeCachedBytes", Long.toString(this.f55798f));
            map.put("totalBytes", Long.toString(this.f55799g));
            map.put("reportTime", Long.toString(C19070s.m92449o().mo89628b()));
        }
        map.put("cacheReady", true != this.f55800h ? "0" : "1");
        map.put("playerCount", Integer.toString(this.f55801i));
        map.put("playerPreparedCount", Integer.toString(this.f55802j));
        this.f55803k.m57972u("onPrecacheEvent", map);
    }
}
