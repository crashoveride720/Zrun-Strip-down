package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fh3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f47578a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gh3 f47579b;

    public fh3(gh3 gh3Var, float f10) {
        this.f47578a = f10;
        Objects.requireNonNull(gh3Var);
        this.f47579b = gh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f47579b.f48341a.m50340g().m56147f(this.f47578a);
    }
}
