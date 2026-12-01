package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class z03 implements ln2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ c13 f60646a;

    public z03(c13 c13Var) {
        Objects.requireNonNull(c13Var);
        this.f60646a = c13Var;
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo47867b(Object obj) {
        p61 p61Var = (p61) obj;
        c13 c13Var = this.f60646a;
        synchronized (c13Var) {
            try {
                p61 p61Var2 = c13Var.f45043k;
                if (p61Var2 != null) {
                    p61Var2.mo46531a();
                }
                c13Var.f45043k = p61Var;
                p61Var.m54120k(c13Var);
                c13Var.m47528d6().m56395t(new q61(p61Var, c13Var, c13Var.m47528d6(), c13Var.m47529e6()));
                p61Var.mo46533b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: k */
    public final void mo47868k() {
        c13 c13Var = this.f60646a;
        synchronized (c13Var) {
            c13Var.f45043k = null;
        }
    }
}
