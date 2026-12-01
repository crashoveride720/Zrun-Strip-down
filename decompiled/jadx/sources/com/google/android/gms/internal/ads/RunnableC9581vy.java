package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vy */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9581vy implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9730zy f58805a;

    public RunnableC9581vy(C9730zy c9730zy) {
        Objects.requireNonNull(c9730zy);
        this.f58805a = c9730zy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f58805a.m58836g();
    }
}
