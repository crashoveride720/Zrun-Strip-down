package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class vt0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f58745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f58746b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f58747c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ xt0 f58748d;

    public vt0(xt0 xt0Var, String str, String str2, long j10) {
        this.f58745a = str;
        this.f58746b = str2;
        this.f58747c = j10;
        Objects.requireNonNull(xt0Var);
        this.f58748d = xt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheComplete");
        map.put("src", this.f58745a);
        map.put("cachedSrc", this.f58746b);
        map.put("totalDuration", Long.toString(this.f58747c));
        this.f58748d.m57972u("onPrecacheEvent", map);
    }
}
