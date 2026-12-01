package com.google.android.gms.internal.ads;

import android.content.Context;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class eh2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final z43 f46951a;

    /* JADX INFO: renamed from: b */
    public final ji0 f46952b;

    /* JADX INFO: renamed from: c */
    public final EnumC16748c f46953c;

    /* JADX INFO: renamed from: d */
    public jf1 f46954d = null;

    public eh2(z43 z43Var, ji0 ji0Var, EnumC16748c enumC16748c) {
        this.f46951a = z43Var;
        this.f46952b = ji0Var;
        this.f46953c = enumC16748c;
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) throws xp1 {
        boolean zMo50361s5;
        try {
            EnumC16748c enumC16748c = EnumC16748c.BANNER;
            int iOrdinal = this.f46953c.ordinal();
            if (iOrdinal == 1) {
                zMo50361s5 = this.f46952b.mo50361s5(BinderC19072b.m92462n1(context));
            } else {
                if (iOrdinal != 2) {
                    if (iOrdinal == 5) {
                        zMo50361s5 = this.f46952b.mo50360q0(BinderC19072b.m92462n1(context));
                    }
                    throw new xp1("Adapter failed to show.");
                }
                zMo50361s5 = this.f46952b.mo50348A0(BinderC19072b.m92462n1(context));
            }
            if (zMo50361s5) {
                jf1 jf1Var = this.f46954d;
                if (jf1Var == null) {
                    return;
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44064p2)).booleanValue() || this.f46951a.f60739Y != 2) {
                    return;
                }
                jf1Var.m51305k();
                return;
            }
            throw new xp1("Adapter failed to show.");
        } catch (Throwable th2) {
            throw new xp1(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m48730b(jf1 jf1Var) {
        this.f46954d = jf1Var;
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f46951a;
    }
}
