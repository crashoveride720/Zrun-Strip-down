package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class bu0 extends xt0 {
    public bu0(is0 is0Var) {
        super(is0Var);
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: d */
    public final boolean mo46577d(String str) {
        String strM861r = C0186f.m861r(str);
        is0 is0Var = (is0) this.f59881c.get();
        if (is0Var != null && strM861r != null) {
            is0Var.mo50859d0(strM861r, this);
        }
        int i10 = C21183m1.f102850b;
        C0195o.m907f("VideoStreamNoopCache is doing nothing.");
        m57971t(str, strM861r, "noop", "Noop cache is a noop.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: l */
    public final void mo46578l() {
    }
}
