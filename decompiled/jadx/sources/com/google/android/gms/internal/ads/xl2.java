package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class xl2 implements ln2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yl2 f59795a;

    public xl2(yl2 yl2Var) {
        Objects.requireNonNull(yl2Var);
        this.f59795a = yl2Var;
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo47867b(Object obj) {
        yl2 yl2Var = this.f59795a;
        v61 v61Var = (v61) obj;
        synchronized (yl2Var) {
            try {
                if (yl2Var.m58276a6() != null) {
                    if (v61Var.m49147e() != null && yl2Var.m58276a6().m49147e() != null) {
                        v61Var.m49147e().m51778b(yl2Var.m58276a6().m49147e().m51777a());
                    }
                    yl2Var.m58276a6().mo46531a();
                }
                yl2Var.m58277b6(v61Var);
                yl2Var.m58276a6().mo46533b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: k */
    public final void mo47868k() {
        yl2 yl2Var = this.f59795a;
        synchronized (yl2Var) {
            yl2Var.m58277b6(null);
        }
    }
}
