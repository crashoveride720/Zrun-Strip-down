package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class h41 implements mf1 {

    /* JADX INFO: renamed from: a */
    public final s63 f49084a;

    public h41(s63 s63Var) {
        this.f49084a = s63Var;
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: a */
    public final void mo50160a(Context context) {
        try {
            this.f49084a.m55536k();
        } catch (a63 e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Cannot invoke onDestroy for the mediation adapter.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: g */
    public final void mo50161g(Context context) {
        try {
            this.f49084a.m55539n();
        } catch (a63 e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Cannot invoke onPause for the mediation adapter.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.mf1
    /* JADX INFO: renamed from: h */
    public final void mo50162h(Context context) {
        try {
            s63 s63Var = this.f49084a;
            s63Var.m55540o();
            if (context != null) {
                s63Var.m55546u(context);
            }
        } catch (a63 e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Cannot invoke onResume for the mediation adapter.", e10);
        }
    }
}
