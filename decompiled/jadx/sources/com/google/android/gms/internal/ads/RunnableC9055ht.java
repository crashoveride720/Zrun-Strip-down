package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ht */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9055ht implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9203lt f49469a;

    public RunnableC9055ht(C9203lt c9203lt) {
        Objects.requireNonNull(c9203lt);
        this.f49469a = c9203lt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f49469a.m52459r();
    }
}
