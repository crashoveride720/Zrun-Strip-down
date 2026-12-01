package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class sr0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f56554a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ wr0 f56555b;

    public sr0(wr0 wr0Var, boolean z10) {
        this.f56554a = z10;
        Objects.requireNonNull(wr0Var);
        this.f56555b = wr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56555b.m57566o("windowVisibilityChanged", new String[]{"isVisible", String.valueOf(this.f56554a)});
    }
}
