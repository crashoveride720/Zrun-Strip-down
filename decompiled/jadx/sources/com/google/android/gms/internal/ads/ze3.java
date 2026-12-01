package com.google.android.gms.internal.ads;

import p490n6.C16412h0;
import p680vd.C19327a0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class ze3 {

    /* JADX INFO: renamed from: a */
    public final Object f61041a;

    /* JADX INFO: renamed from: b */
    public final long f61042b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18466e f61043c;

    /* JADX INFO: renamed from: d */
    public final long f61044d;

    /* JADX INFO: renamed from: e */
    public final double f61045e;

    /* JADX INFO: renamed from: f */
    public final int f61046f;

    public ze3(Object obj, InterfaceC18466e interfaceC18466e, double d10, int i10) {
        if (interfaceC18466e == null) {
            C16412h0.m82600a("Clock cannot be null.");
            throw null;
        }
        this.f61041a = obj;
        this.f61043c = interfaceC18466e;
        this.f61042b = interfaceC18466e.mo89628b();
        this.f61044d = Math.min(Math.max(((Long) C19327a0.m93451c().m58502d(b40.f43901g0)).longValue() * 1000, 10000L), 21600000L);
        this.f61045e = d10;
        this.f61046f = i10;
    }

    /* JADX INFO: renamed from: a */
    public final Object m58680a() {
        return this.f61041a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m58681b() {
        return this.f61043c.mo89628b() >= this.f61042b + this.f61044d;
    }

    /* JADX INFO: renamed from: c */
    public final long m58682c() {
        return this.f61044d - (this.f61043c.mo89628b() - this.f61042b);
    }

    /* JADX INFO: renamed from: d */
    public final long m58683d() {
        return this.f61042b;
    }

    /* JADX INFO: renamed from: e */
    public final double m58684e() {
        return this.f61045e;
    }

    /* JADX INFO: renamed from: f */
    public final int m58685f() {
        return this.f61046f;
    }
}
