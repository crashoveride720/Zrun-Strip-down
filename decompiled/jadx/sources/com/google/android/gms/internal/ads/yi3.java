package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class yi3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ dj3 f60271a;

    public yi3(dj3 dj3Var) {
        Objects.requireNonNull(dj3Var);
        this.f60271a = dj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f60271a.m48254h().m57865c();
    }
}
