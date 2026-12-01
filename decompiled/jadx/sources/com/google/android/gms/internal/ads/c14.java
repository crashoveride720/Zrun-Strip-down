package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class c14 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45044a;

    public c14(bi5 bi5Var) {
        this.f45044a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static c14 m47554a(bi5 bi5Var) {
        return new c14(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new File(new File((File) this.f45044a.mo45900p(), "ocs"), "pcbc");
    }
}
