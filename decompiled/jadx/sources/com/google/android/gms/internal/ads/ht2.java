package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class ht2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f49478a;

    /* JADX INFO: renamed from: b */
    public final String f49479b;

    /* JADX INFO: renamed from: c */
    public final Bundle f49480c;

    public /* synthetic */ ht2(String str, String str2, Bundle bundle, byte[] bArr) {
        this.f49478a = str;
        this.f49479b = str2;
        this.f49480c = bundle;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("consent_string", this.f49478a);
        bundle.putString("fc_consent", this.f49479b);
        Bundle bundle2 = this.f49480c;
        if (bundle2 != null) {
            bundle.putBundle("iab_consent_info", bundle2);
        }
    }
}
