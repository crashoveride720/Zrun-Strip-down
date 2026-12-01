package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fj2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hf2 f47607a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z43 f47608b;

    public fj2(gj2 gj2Var, hf2 hf2Var, z43 z43Var) {
        this.f47607a = hf2Var;
        this.f47608b = z43Var;
        Objects.requireNonNull(gj2Var);
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) throws xp1 {
        try {
            s63 s63Var = (s63) this.f47607a.f49243b;
            s63Var.m55549x(z10);
            s63Var.m55522B(context);
        } catch (a63 e10) {
            throw new xp1(e10.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f47608b;
    }
}
