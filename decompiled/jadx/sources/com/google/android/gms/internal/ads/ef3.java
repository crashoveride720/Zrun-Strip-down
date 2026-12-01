package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public final class ef3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f46933a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC19457v2 f46934b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ of3 f46935c;

    public ef3(of3 of3Var, long j10, InterfaceC19457v2 interfaceC19457v2) {
        this.f46933a = j10;
        this.f46934b = interfaceC19457v2;
        Objects.requireNonNull(of3Var);
        this.f46935c = of3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        of3 of3Var = this.f46935c;
        if (of3Var.m53869n() != null) {
            long j10 = this.f46933a;
            String strM53833v = of3.m53833v(this.f46934b);
            int iM53848O = of3Var.m53848O();
            int iM53849P = of3Var.m53849P();
            String strM53868m = of3Var.m53868m();
            of3Var.m53869n().m54233i(j10, strM53833v, of3Var.m53871p(), iM53848O, iM53849P, strM53868m);
        }
    }
}
