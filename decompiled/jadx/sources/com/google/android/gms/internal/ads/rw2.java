package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class rw2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Bundle f55859a;

    public rw2(Bundle bundle) {
        this.f55859a = bundle;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = this.f55859a;
        Bundle bundle2 = (Bundle) obj;
        if (bundle.isEmpty()) {
            return;
        }
        bundle2.putBundle("shared_pref", bundle);
    }
}
