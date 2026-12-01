package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class zj2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hf2 f61106a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z43 f61107b;

    public zj2(bk2 bk2Var, hf2 hf2Var, z43 z43Var) {
        this.f61106a = hf2Var;
        this.f61107b = z43Var;
        Objects.requireNonNull(bk2Var);
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) throws xp1 {
        try {
            s63 s63Var = (s63) this.f61106a.f49243b;
            s63Var.m55549x(z10);
            s63Var.m55543r();
        } catch (a63 e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Cannot show rewarded video.", e10);
            throw new xp1(e10.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f61107b;
    }
}
