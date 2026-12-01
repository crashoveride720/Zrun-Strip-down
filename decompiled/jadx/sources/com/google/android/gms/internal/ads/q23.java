package com.google.android.gms.internal.ads;

import android.content.Context;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class q23 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f54764a;

    /* JADX INFO: renamed from: b */
    public final bi5 f54765b;

    /* JADX INFO: renamed from: c */
    public final bi5 f54766c;

    public q23(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f54764a = bi5Var;
        this.f54765b = bi5Var2;
        this.f54766c = bi5Var3;
    }

    /* JADX INFO: renamed from: b */
    public static q23 m54534b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new q23(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final o23 mo45900p() {
        Context context = (Context) this.f54764a.mo45900p();
        f73 f73Var = (f73) this.f54765b.mo45900p();
        x73 x73Var = (x73) this.f54766c.mo45900p();
        rp0 rp0VarMo98911L0 = ((Boolean) C19327a0.m93451c().m58502d(b40.f44249z7)).booleanValue() ? C19070s.m92446l().m57519t().mo98911L0() : C19070s.m92446l().m57519t().mo98910I0();
        boolean z10 = false;
        if (rp0VarMo98911L0 != null && rp0VarMo98911L0.m55214i()) {
            z10 = true;
        }
        if (((Integer) C19327a0.m93451c().m58502d(b40.f43613P7)).intValue() > 0) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44231y7)).booleanValue() || z10) {
                w73 w73VarM57749a = x73Var.m57749a(o73.AppOpen, context, f73Var, new q13(new p13()));
                e23 e23Var = new e23(new d23());
                j73 j73Var = w73VarM57749a.f58954a;
                tf4 tf4Var = kq0.f51517a;
                return new u13(e23Var, new a23(j73Var, tf4Var), w73VarM57749a.f58955b, j73Var.mo51124i().zzf, tf4Var);
            }
        }
        return new d23();
    }
}
