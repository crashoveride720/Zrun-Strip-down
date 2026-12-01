package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fn5 extends vx5 {

    /* JADX INFO: renamed from: c */
    public final C9615wu f47668c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn5(gn5 gn5Var, AbstractC9653xv abstractC9653xv) {
        super(abstractC9653xv);
        Objects.requireNonNull(gn5Var);
        this.f47668c = new C9615wu();
    }

    @Override // com.google.android.gms.internal.ads.vx5, com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: d */
    public final C9539ut mo47404d(int i10, C9539ut c9539ut, boolean z10) {
        AbstractC9653xv abstractC9653xv = this.f58804b;
        C9539ut c9539utMo47404d = abstractC9653xv.mo47404d(i10, c9539ut, z10);
        if (abstractC9653xv.mo47403b(c9539utMo47404d.f58076c, this.f47668c, 0L).m57605b()) {
            c9539utMo47404d.m56693a(c9539ut.f58074a, c9539ut.f58075b, c9539ut.f58076c, c9539ut.f58077d, 0L, wj0.f59116e, true);
            return c9539utMo47404d;
        }
        c9539utMo47404d.f58079f = true;
        return c9539utMo47404d;
    }
}
