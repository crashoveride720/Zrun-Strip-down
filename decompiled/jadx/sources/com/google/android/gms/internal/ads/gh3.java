package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class gh3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hh3 f48341a;

    public gh3(hh3 hh3Var) {
        Objects.requireNonNull(hh3Var);
        this.f48341a = hh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hh3 hh3Var = this.f48341a;
        AtomicBoolean atomicBooleanM50339f = hh3Var.m50339f();
        float fM50336c = hh3Var.m50336c();
        atomicBooleanM50339f.set(false);
        if (((Float) hh3Var.m50338e().getAndSet(Float.valueOf(fM50336c))).floatValue() != fM50336c) {
            hh3Var.m50337d().post(new fh3(this, fM50336c));
        }
    }
}
