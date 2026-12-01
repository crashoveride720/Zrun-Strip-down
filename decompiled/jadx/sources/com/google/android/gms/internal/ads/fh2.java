package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class fh2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hf2 f47575a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z43 f47576b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gh2 f47577c;

    public fh2(gh2 gh2Var, hf2 hf2Var, z43 z43Var) {
        this.f47575a = hf2Var;
        this.f47576b = z43Var;
        Objects.requireNonNull(gh2Var);
        this.f47577c = gh2Var;
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) throws xp1 {
        try {
            s63 s63Var = (s63) this.f47575a.f49243b;
            s63Var.m55549x(z10);
            if (this.f47577c.m49725c().clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43350A1)).intValue()) {
                s63Var.m55534i();
            } else {
                s63Var.m55535j(context);
            }
        } catch (a63 e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m906e("Cannot show interstitial.");
            throw new xp1(e10.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f47576b;
    }
}
