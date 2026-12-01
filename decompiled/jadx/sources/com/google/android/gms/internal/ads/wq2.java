package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;
import se.C18481t;

/* JADX INFO: loaded from: classes4.dex */
public final class wq2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final v13 f59238a;

    public wq2(v13 v13Var) {
        this.f59238a = v13Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        v13 v13Var = this.f59238a;
        if (v13Var == null) {
            return jf4.m51318a(new vq2(null));
        }
        String strM56820a = v13Var.m56820a();
        return C18481t.m89667a(strM56820a) ? jf4.m51318a(new vq2(null)) : jf4.m51318a(new vq2(strM56820a));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 15;
    }
}
