package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class rn5 {

    /* JADX INFO: renamed from: a */
    public final vj5 f55717a;

    @Deprecated
    public rn5(Context context, nn5 nn5Var) {
        this.f55717a = new vj5(context, nn5Var);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public final rn5 m55172a(final AbstractC9510u0 abstractC9510u0) {
        vj5 vj5Var = this.f55717a;
        g64.m49637h(!vj5Var.f58542w);
        abstractC9510u0.getClass();
        vj5Var.f58524e = new z64() { // from class: com.google.android.gms.internal.ads.rj5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                int i10 = vj5.f58518B;
                return abstractC9510u0;
            }
        };
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final rn5 m55173b(final fm5 fm5Var) {
        vj5 vj5Var = this.f55717a;
        g64.m49637h(!vj5Var.f58542w);
        fm5Var.getClass();
        vj5Var.f58525f = new z64() { // from class: com.google.android.gms.internal.ads.sj5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                int i10 = vj5.f58518B;
                return fm5Var;
            }
        };
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public final sn5 m55174c() {
        vj5 vj5Var = this.f55717a;
        g64.m49637h(!vj5Var.f58542w);
        vj5Var.f58542w = true;
        return new sn5(vj5Var);
    }
}
