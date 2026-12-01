package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rr0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wr0 f55763a;

    public rr0(wr0 wr0Var) {
        Objects.requireNonNull(wr0Var);
        this.f55763a = wr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f55763a.m57566o("surfaceDestroyed", new String[0]);
    }
}
