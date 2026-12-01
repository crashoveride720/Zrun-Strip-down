package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class j14 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f50590a;

    /* JADX INFO: renamed from: b */
    public final bi5 f50591b;

    public j14(bi5 bi5Var, bi5 bi5Var2) {
        this.f50590a = bi5Var;
        this.f50591b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static j14 m51080a(bi5 bi5Var, bi5 bi5Var2) {
        return new j14(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new i14((ExecutorService) this.f50590a.mo45900p(), (a34) this.f50591b.mo45900p());
    }
}
