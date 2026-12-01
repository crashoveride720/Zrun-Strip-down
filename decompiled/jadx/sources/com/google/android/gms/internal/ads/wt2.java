package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class wt2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final boolean f59321a;

    public wt2(boolean z10) {
        this.f59321a = z10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        ((Bundle) obj).putBoolean("is_gbid", this.f59321a);
    }
}
