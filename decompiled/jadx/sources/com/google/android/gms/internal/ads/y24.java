package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class y24 {

    /* JADX INFO: renamed from: a */
    public final vr3 f60059a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f60060b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public long f60061c = -1;

    /* JADX INFO: renamed from: d */
    public long f60062d = -1;

    /* JADX INFO: renamed from: e */
    public Throwable f60063e = null;

    /* JADX INFO: renamed from: f */
    public final int f60064f;

    public y24(int i10, vo3 vo3Var, vr3 vr3Var) {
        this.f60064f = i10;
        this.f60059a = vr3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m58087a() {
        if (this.f60060b.get()) {
            C18248r0.m88772a("Finished trace.");
        } else {
            this.f60061c = SystemClock.uptimeMillis();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m58088b(Throwable th2) {
        if (this.f60060b.get()) {
            C18248r0.m88772a("Finished trace.");
        } else {
            this.f60063e = th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m58089c() {
        AtomicBoolean atomicBoolean = this.f60060b;
        if (atomicBoolean.getAndSet(true)) {
            C18248r0.m88772a("Finished trace.");
            return;
        }
        this.f60062d = SystemClock.uptimeMillis();
        this.f60059a.mo46560c(this.f60064f - 1, atomicBoolean.get() ? this.f60062d - this.f60061c : -1L, this.f60063e, null);
    }
}
