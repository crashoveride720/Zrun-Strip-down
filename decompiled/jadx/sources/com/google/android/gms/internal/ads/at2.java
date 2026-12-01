package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class at2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f43003a;

    /* JADX INFO: renamed from: b */
    public final bi5 f43004b;

    /* JADX INFO: renamed from: c */
    public final bi5 f43005c;

    public at2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f43003a = bi5Var;
        this.f43004b = bi5Var2;
        this.f43005c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static at2 m46573a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new at2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Object objMo45900p = ((lv2) this.f43003a).mo45900p();
        br2 br2Var = (br2) this.f43004b.mo45900p();
        if (true == ((List) this.f43005c.mo45900p()).contains("29")) {
            objMo45900p = br2Var;
        }
        ai5.m46273b(objMo45900p);
        return objMo45900p;
    }
}
