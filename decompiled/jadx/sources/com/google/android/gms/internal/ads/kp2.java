package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class kp2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f51508a;

    /* JADX INFO: renamed from: b */
    public final boolean f51509b;

    public kp2(String str, boolean z10) {
        this.f51508a = str;
        this.f51509b = z10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        String str = this.f51508a;
        Bundle bundle = (Bundle) obj;
        if (str != null) {
            Bundle bundleM50615a = i63.m50615a(bundle, "pii");
            bundleM50615a.putString("afai", str);
            bundleM50615a.putBoolean("is_afai_lat", this.f51509b);
        }
    }
}
