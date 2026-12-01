package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import p756yd.InterfaceC20626c0;

/* JADX INFO: loaded from: classes4.dex */
public final class ba1 implements InterfaceC20626c0 {

    /* JADX INFO: renamed from: a */
    public final zf1 f44371a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f44372b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f44373c = new AtomicBoolean(false);

    public ba1(zf1 zf1Var) {
        this.f44371a = zf1Var;
    }

    /* JADX INFO: renamed from: b */
    private final void m46892b() {
        AtomicBoolean atomicBoolean = this.f44373c;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.f44371a.m58693k();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final void mo46410H0() {
        this.f44371a.zzc();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
        m46892b();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final void mo46414U3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final void mo46415Z4(int i10) {
        this.f44372b.set(true);
        m46892b();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m46893a() {
        return this.f44372b.get();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final void mo46420v4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
    }
}
