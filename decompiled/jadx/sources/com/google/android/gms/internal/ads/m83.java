package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class m83 {

    /* JADX INFO: renamed from: a */
    public final d83 f52486a;

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n f52487b;

    /* JADX INFO: renamed from: c */
    public boolean f52488c = false;

    /* JADX INFO: renamed from: d */
    public boolean f52489d = false;

    public m83(final j73 j73Var, final c83 c83Var, final d83 d83Var) {
        this.f52486a = d83Var;
        this.f52487b = jf4.m51325h(jf4.m51327j(c83Var.mo47678a(d83Var), new pe4() { // from class: com.google.android.gms.internal.ads.k83
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f51226a.m52678c(c83Var, j73Var, d83Var, (s73) obj);
            }
        }, d83Var.mo48109k()), Exception.class, new pe4() { // from class: com.google.android.gms.internal.ads.i83
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f49785a.m52679d(c83Var, (Exception) obj);
            }
        }, d83Var.mo48109k());
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m52676a(ff4 ff4Var) {
        d83 d83Var = this.f52486a;
        jf4.m51336s(jf4.m51327j(this.f52487b, new pe4() { // from class: com.google.android.gms.internal.ads.j83
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51319b();
            }
        }, d83Var.mo48109k()), ff4Var, d83Var.mo48109k());
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceFutureC16850n m52677b(d83 d83Var) {
        if (!this.f52489d && !this.f52488c) {
            d83 d83Var2 = this.f52486a;
            if (d83Var2.mo48110p() != null && d83Var.mo48110p() != null && d83Var2.mo48110p().equals(d83Var.mo48110p())) {
                this.f52488c = true;
                return this.f52487b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m52678c(c83 c83Var, j73 j73Var, d83 d83Var, s73 s73Var) {
        synchronized (this) {
            try {
                this.f52489d = true;
                c83Var.mo47679b(s73Var);
                if (this.f52488c) {
                    return jf4.m51318a(new b83(s73Var, d83Var));
                }
                j73Var.mo51121b(d83Var.mo48110p(), s73Var);
                return jf4.m51318a(null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m52679d(c83 c83Var, Exception exc) {
        synchronized (this) {
            this.f52489d = true;
            throw exc;
        }
    }
}
