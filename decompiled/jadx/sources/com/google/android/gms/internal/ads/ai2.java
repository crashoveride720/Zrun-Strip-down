package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ai2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z43 f42776a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bi2 f42777b;

    public ai2(bi2 bi2Var, z43 z43Var) {
        this.f42776a = z43Var;
        Objects.requireNonNull(bi2Var);
        this.f42777b = bi2Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        bi2 bi2Var = this.f42777b;
        synchronized (bi2Var) {
            try {
                ci2 ci2VarM47001c = bi2Var.m47001c();
                z43 z43Var = this.f42776a;
                ci2VarM47001c.m47795c(th2, z43Var);
                z43 z43VarM47793a = bi2Var.m47001c().m47793a();
                if (z43Var.f60784v0) {
                    while (z43VarM47793a != null) {
                        bi2Var.m47000b(z43VarM47793a);
                        z43VarM47793a = bi2Var.m47001c().m47793a();
                    }
                } else if (z43VarM47793a != null) {
                    bi2Var.m47000b(z43VarM47793a);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        bi2 bi2Var = this.f42777b;
        ti2 ti2Var = (ti2) obj;
        synchronized (bi2Var) {
            try {
                bi2Var.m47001c().m47794b(ti2Var, this.f42776a);
                z43 z43VarM47793a = bi2Var.m47001c().m47793a();
                if (z43VarM47793a != null) {
                    bi2Var.m47000b(z43VarM47793a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
