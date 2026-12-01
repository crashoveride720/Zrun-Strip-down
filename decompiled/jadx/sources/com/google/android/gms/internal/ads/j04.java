package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class j04 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f50462a;

    public j04(bi5 bi5Var) {
        this.f50462a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static j04 m51057a(bi5 bi5Var) {
        return new j04(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new File(new File((File) this.f50462a.mo45900p(), "drgd"), "pcam.jar.tmp");
    }
}
