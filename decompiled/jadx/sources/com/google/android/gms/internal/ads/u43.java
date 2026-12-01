package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class u43 implements ln2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ w43 f57772a;

    public u43(w43 w43Var) {
        Objects.requireNonNull(w43Var);
        this.f57772a = w43Var;
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo47867b(Object obj) {
        w43 w43Var = this.f57772a;
        ey1 ey1Var = (ey1) obj;
        synchronized (w43Var) {
            try {
                w43Var.m57246c6(ey1Var);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43491I4)).booleanValue()) {
                    ey1Var.m48971q().f53136a = w43Var.m57244a6();
                }
                w43Var.m57245b6().mo46533b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: k */
    public final void mo47868k() {
        w43 w43Var = this.f57772a;
        synchronized (w43Var) {
            w43Var.m57246c6(null);
        }
    }
}
