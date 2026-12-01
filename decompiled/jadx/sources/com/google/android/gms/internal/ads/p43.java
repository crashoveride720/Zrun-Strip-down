package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class p43 implements ln2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ q43 f54212a;

    public p43(q43 q43Var) {
        Objects.requireNonNull(q43Var);
        this.f54212a = q43Var;
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo47867b(Object obj) {
        q43 q43Var = this.f54212a;
        ey1 ey1Var = (ey1) obj;
        synchronized (q43Var) {
            try {
                q43Var.m54586e6(ey1Var);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43491I4)).booleanValue()) {
                    ey1Var.m48971q().f53136a = q43Var.m54584c6();
                }
                q43Var.m54585d6().mo46533b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: k */
    public final void mo47868k() {
        q43 q43Var = this.f54212a;
        synchronized (q43Var) {
            q43Var.m54586e6(null);
        }
    }
}
