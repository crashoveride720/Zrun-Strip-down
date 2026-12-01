package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ut0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f58081a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f58082b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f58083c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ xt0 f58084d;

    public ut0(xt0 xt0Var, String str, String str2, int i10) {
        this.f58081a = str;
        this.f58082b = str2;
        this.f58083c = i10;
        Objects.requireNonNull(xt0Var);
        this.f58084d = xt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheComplete");
        map.put("src", this.f58081a);
        map.put("cachedSrc", this.f58082b);
        map.put("totalBytes", Integer.toString(this.f58083c));
        this.f58084d.m57972u("onPrecacheEvent", map);
    }
}
