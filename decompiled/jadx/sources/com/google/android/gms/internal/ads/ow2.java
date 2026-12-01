package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class ow2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final boolean f54095a;

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (this.f54095a) {
            bundle.putBoolean("sdk_prefetch", true);
        }
    }
}
