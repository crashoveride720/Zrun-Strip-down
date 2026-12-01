package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class a14 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f42491a;

    public a14(bi5 bi5Var) {
        this.f42491a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static a14 m45901a(bi5 bi5Var) {
        return new a14(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new File(new File((File) this.f42491a.mo45900p(), "ocs"), "pmtd");
    }
}
