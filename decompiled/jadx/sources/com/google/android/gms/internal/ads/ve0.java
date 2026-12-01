package com.google.android.gms.internal.ads;

import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ve0 extends xq0 {

    /* JADX INFO: renamed from: c */
    public final Object f58435c = new Object();

    /* JADX INFO: renamed from: d */
    public final af0 f58436d;

    /* JADX INFO: renamed from: e */
    public boolean f58437e;

    public ve0(af0 af0Var) {
        this.f58436d = af0Var;
    }

    /* JADX INFO: renamed from: g */
    public final void m56951g() {
        C21183m1.m98902k("release: Trying to acquire lock");
        synchronized (this.f58435c) {
            try {
                C21183m1.m98902k("release: Lock acquired");
                if (this.f58437e) {
                    C21183m1.m98902k("release: Lock already released");
                    return;
                }
                this.f58437e = true;
                m57934a(new se0(this), new tq0());
                m57934a(new te0(this), new ue0(this));
                C21183m1.m98902k("release: Lock released");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ af0 m56952h() {
        return this.f58436d;
    }
}
