package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class nv2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Bundle f53533a;

    public nv2(Bundle bundle) {
        this.f53533a = bundle;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundle2 = this.f53533a;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }
}
