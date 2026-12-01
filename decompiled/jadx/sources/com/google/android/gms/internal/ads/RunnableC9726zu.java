package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zu */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9726zu implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8796av f61294a;

    public RunnableC9726zu(C8796av c8796av) {
        Objects.requireNonNull(c8796av);
        this.f61294a = c8796av;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f61294a.m46589b();
    }
}
