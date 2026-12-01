package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class mu2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Bundle f52871a;

    public mu2(Bundle bundle) {
        this.f52871a = bundle;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundleM50615a = i63.m50615a(bundle, "device");
        bundleM50615a.putBundle("android_mem_info", this.f52871a);
        bundle.putBundle("device", bundleM50615a);
    }
}
