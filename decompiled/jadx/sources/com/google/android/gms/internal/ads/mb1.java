package com.google.android.gms.internal.ads;

import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class mb1 implements rk1, gg1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18466e f52528a;

    /* JADX INFO: renamed from: b */
    public final ob1 f52529b;

    /* JADX INFO: renamed from: c */
    public final t53 f52530c;

    /* JADX INFO: renamed from: d */
    public final String f52531d;

    public mb1(InterfaceC18466e interfaceC18466e, ob1 ob1Var, t53 t53Var, String str) {
        this.f52528a = interfaceC18466e;
        this.f52529b = ob1Var;
        this.f52530c = t53Var;
        this.f52531d = str;
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        InterfaceC18466e interfaceC18466e = this.f52528a;
        this.f52529b.m53786e(this.f52530c.f56830g, this.f52531d, interfaceC18466e.mo89627a());
    }

    @Override // com.google.android.gms.internal.ads.rk1
    /* JADX INFO: renamed from: k */
    public final void mo52762k() {
        this.f52529b.m53785d(this.f52531d, this.f52528a.mo89627a());
    }
}
