package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes4.dex */
public final class tq2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final double f57133a;

    /* JADX INFO: renamed from: b */
    public final boolean f57134b;

    public tq2(double d10, boolean z10) {
        this.f57133a = d10;
        this.f57134b = z10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundleM50615a = i63.m50615a(bundle, "device");
        bundle.putBundle("device", bundleM50615a);
        Bundle bundleM50615a2 = i63.m50615a(bundleM50615a, C11807bt.f67015Z);
        bundleM50615a.putBundle(C11807bt.f67015Z, bundleM50615a2);
        bundleM50615a2.putBoolean("is_charging", this.f57134b);
        bundleM50615a2.putDouble("battery_level", this.f57133a);
    }
}
