package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class pr1 implements InterfaceC9356pw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f54613a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ as1 f54614b;

    public pr1(as1 as1Var, String str) {
        this.f54613a = str;
        Objects.requireNonNull(as1Var);
        this.f54614b = as1Var;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final void mo46348V(C9318ow c9318ow) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43387C2)).booleanValue()) {
            synchronized (this) {
                try {
                    if (c9318ow.f54092j) {
                        as1 as1Var = this.f54614b;
                        if (as1Var.m46516L() != null) {
                            as1Var.m46517M().put(this.f54613a, Boolean.TRUE);
                            if (as1Var.m46516L() == null) {
                                return;
                            } else {
                                as1Var.m46536d0(as1Var.m46516L().mo47354d4(), as1Var.m46516L().mo47338H0(), as1Var.m46516L().mo47342L0(), true);
                            }
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (c9318ow.f54092j) {
            as1 as1Var2 = this.f54614b;
            if (as1Var2.m46516L() != null) {
                as1Var2.m46517M().put(this.f54613a, Boolean.TRUE);
                if (as1Var2.m46516L() == null) {
                    return;
                }
                as1Var2.m46536d0(as1Var2.m46516L().mo47354d4(), as1Var2.m46516L().mo47338H0(), as1Var2.m46516L().mo47342L0(), true);
            }
        }
    }
}
