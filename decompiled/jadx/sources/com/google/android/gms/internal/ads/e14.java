package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class e14 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46684a;

    public e14(bi5 bi5Var) {
        this.f46684a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static e14 m48483a(bi5 bi5Var) {
        return new e14(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new File(new File((File) this.f46684a.mo45900p(), "ocs"), "pcam.jar");
    }
}
