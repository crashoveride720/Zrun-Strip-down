package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cf3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ of3 f45286a;

    public cf3(of3 of3Var) {
        Objects.requireNonNull(of3Var);
        this.f45286a = of3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f45286a.m53854U();
    }
}
