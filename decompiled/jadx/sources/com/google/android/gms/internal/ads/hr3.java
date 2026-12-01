package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class hr3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49441a;

    public hr3(bi5 bi5Var) {
        this.f49441a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static hr3 m50423a(bi5 bi5Var) {
        return new hr3(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new pr3((ExecutorService) this.f49441a.mo45900p());
    }
}
