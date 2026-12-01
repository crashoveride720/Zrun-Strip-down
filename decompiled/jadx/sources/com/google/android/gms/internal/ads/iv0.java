package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class iv0 {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f50090a = new AtomicBoolean(false);

    public iv0(String str) {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m50919a() {
        return this.f50090a.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m50920b() {
        this.f50090a.set(true);
    }

    /* JADX INFO: renamed from: c */
    public final void m50921c() {
        this.f50090a.set(false);
    }

    /* JADX INFO: renamed from: d */
    public final void m50922d() {
        this.f50090a.set(false);
    }
}
