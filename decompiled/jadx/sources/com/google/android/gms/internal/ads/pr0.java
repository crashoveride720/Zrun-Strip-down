package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class pr0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wr0 f54612a;

    public pr0(wr0 wr0Var) {
        Objects.requireNonNull(wr0Var);
        this.f54612a = wr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54612a.m57566o("surfaceCreated", new String[0]);
    }
}
