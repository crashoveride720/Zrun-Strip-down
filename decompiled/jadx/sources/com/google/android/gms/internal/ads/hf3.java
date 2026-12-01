package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class hf3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ of3 f49245a;

    public hf3(of3 of3Var) {
        Objects.requireNonNull(of3Var);
        this.f49245a = of3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        of3 of3Var = this.f49245a;
        if (of3Var.m53869n() != null) {
            long jMo89628b = of3Var.m53870o().mo89628b();
            int iM53848O = of3Var.m53848O();
            String strM53868m = of3Var.m53868m();
            of3Var.m53869n().m54234j(jMo89628b, of3Var.m53871p(), iM53848O, strM53868m);
        }
    }
}
