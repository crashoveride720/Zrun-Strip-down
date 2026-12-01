package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class dg4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f45947a;

    public dg4(fg4 fg4Var, Runnable runnable) {
        this.f45947a = runnable;
        Objects.requireNonNull(fg4Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f45947a.run();
    }

    public final String toString() {
        return this.f45947a.toString();
    }
}
