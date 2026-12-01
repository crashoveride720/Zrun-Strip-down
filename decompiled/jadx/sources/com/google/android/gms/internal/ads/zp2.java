package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class zp2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f61198a;

    /* JADX INFO: renamed from: b */
    public final int f61199b;

    public zp2(String str, int i10) {
        this.f61198a = str;
        this.f61199b = i10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        int i10;
        String str = this.f61198a;
        Bundle bundle = (Bundle) obj;
        if (TextUtils.isEmpty(str) || (i10 = this.f61199b) == -1) {
            return;
        }
        Bundle bundleM50615a = i63.m50615a(bundle, "pii");
        bundle.putBundle("pii", bundleM50615a);
        bundleM50615a.putString("pvid", str);
        bundleM50615a.putInt("pvid_s", i10);
    }
}
