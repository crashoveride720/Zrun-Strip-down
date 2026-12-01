package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class kd1 {

    /* JADX INFO: renamed from: a */
    public final AtomicLong f51320a;

    public kd1(l53 l53Var) {
        AtomicLong atomicLong = new AtomicLong();
        this.f51320a = atomicLong;
        atomicLong.set(l53Var.f51865a.f49108a.f56844u.get());
    }

    /* JADX INFO: renamed from: a */
    public final long m51777a() {
        return this.f51320a.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m51778b(long j10) {
        this.f51320a.set(j10);
    }
}
