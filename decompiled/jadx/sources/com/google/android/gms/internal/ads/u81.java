package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class u81 implements gg1, InterfaceC9356pw, yj1 {

    /* JADX INFO: renamed from: a */
    public final z43 f57820a;

    /* JADX INFO: renamed from: b */
    public final jf1 f57821b;

    /* JADX INFO: renamed from: c */
    public final pg1 f57822c;

    /* JADX INFO: renamed from: f */
    public final mh1 f57825f;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f57823d = new AtomicBoolean();

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f57824e = new AtomicBoolean();

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f57826g = new AtomicBoolean();

    public u81(z43 z43Var, jf1 jf1Var, pg1 pg1Var, mh1 mh1Var) {
        this.f57820a = z43Var;
        this.f57821b = jf1Var;
        this.f57822c = pg1Var;
        this.f57825f = mh1Var;
    }

    /* JADX INFO: renamed from: a */
    private final void m56437a() {
        if (this.f57823d.compareAndSet(false, true)) {
            this.f57821b.m51305k();
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: E */
    public final void mo48664E() {
        if (this.f57820a.f60749e == 4) {
            m56437a();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final void mo46348V(C9318ow c9318ow) {
        int i10 = this.f57820a.f60749e;
        if (i10 == 1) {
            if (c9318ow.f54092j) {
                m56437a();
            }
        } else if (i10 == 4 && c9318ow.f54092j && this.f57826g.compareAndSet(false, true)) {
            this.f57825f.m52832k();
        }
        if (c9318ow.f54092j && this.f57824e.compareAndSet(false, true)) {
            this.f57822c.m54257k();
        }
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final synchronized void mo46416e() {
        int i10 = this.f57820a.f60749e;
        if (i10 == 1 || i10 == 4 || i10 == 3) {
            return;
        }
        m56437a();
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: n */
    public final void mo48669n() {
    }
}
