package com.google.android.gms.internal.ads;

import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class ks0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final wr0 f51584a;

    /* JADX INFO: renamed from: b */
    public boolean f51585b = false;

    public ks0(wr0 wr0Var) {
        this.f51584a = wr0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m51930a() {
        this.f51585b = true;
        this.f51584a.m57563l();
    }

    /* JADX INFO: renamed from: b */
    public final void m51931b() {
        this.f51585b = false;
        m51932c();
    }

    /* JADX INFO: renamed from: c */
    public final void m51932c() {
        tm3 tm3Var = C21148d2.f102776l;
        tm3Var.removeCallbacks(this);
        tm3Var.postDelayed(this, 250L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f51585b) {
            return;
        }
        this.f51584a.m57563l();
        m51932c();
    }
}
