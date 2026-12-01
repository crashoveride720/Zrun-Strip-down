package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9165kt implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9203lt f51601a;

    public RunnableC9165kt(C9203lt c9203lt) {
        Objects.requireNonNull(c9203lt);
        this.f51601a = c9203lt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b40.m46816a(this.f51601a.f52176a);
    }
}
