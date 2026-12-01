package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class vn2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final boolean f58655a;

    public vn2(boolean z10) {
        this.f58655a = z10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        ((Bundle) obj).putString("adid_p", true != this.f58655a ? "0" : "1");
    }
}
