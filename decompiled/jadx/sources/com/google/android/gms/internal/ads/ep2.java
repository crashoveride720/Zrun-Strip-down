package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class ep2 {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f47065a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public dp2 f47066b;

    /* JADX INFO: renamed from: a */
    public final void m48806a(boolean z10) {
        this.f47065a.set(true);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m48807b() {
        return this.f47065a.get();
    }

    /* JADX INFO: renamed from: c */
    public final void m48808c(dp2 dp2Var) {
        this.f47066b = dp2Var;
    }

    /* JADX INFO: renamed from: d */
    public final dp2 m48809d() {
        return this.f47066b;
    }
}
