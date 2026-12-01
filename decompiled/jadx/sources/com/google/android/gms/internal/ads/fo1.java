package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import p680vd.InterfaceC19326a;
import p756yd.InterfaceC20626c0;

/* JADX INFO: loaded from: classes4.dex */
public final class fo1 implements InterfaceC20626c0, InterfaceC19326a {

    /* JADX INFO: renamed from: a */
    public final oz1 f47669a;

    /* JADX INFO: renamed from: b */
    public final c53 f47670b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f47671c = new AtomicBoolean(false);

    public fo1(oz1 oz1Var, c53 c53Var) {
        this.f47669a = oz1Var;
        this.f47670b = c53Var;
    }

    /* JADX INFO: renamed from: a */
    private final void m49406a() {
        if (this.f47671c.getAndSet(true)) {
            return;
        }
        this.f47669a.m54059d();
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        this.f47669a.m54058c();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final void mo46410H0() {
        this.f47669a.m54057b(this.f47670b.f45117b);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
        m49406a();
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
        m49406a();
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
