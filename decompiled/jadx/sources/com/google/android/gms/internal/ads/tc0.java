package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tc0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wc0 f56941a;

    public tc0(wc0 wc0Var) {
        Objects.requireNonNull(wc0Var);
        this.f56941a = wc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56941a.m57351b();
    }
}
