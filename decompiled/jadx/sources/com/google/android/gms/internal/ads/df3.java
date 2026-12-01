package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public final class df3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC19457v2 f45930a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ of3 f45931b;

    public df3(of3 of3Var, InterfaceC19457v2 interfaceC19457v2) {
        this.f45930a = interfaceC19457v2;
        Objects.requireNonNull(of3Var);
        this.f45931b = of3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f45931b.m53866k(this.f45930a);
    }
}
