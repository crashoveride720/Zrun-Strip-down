package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes4.dex */
public final class kx2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f51714a;

    /* JADX INFO: renamed from: b */
    public final int f51715b;

    /* JADX INFO: renamed from: c */
    public final int f51716c;

    /* JADX INFO: renamed from: d */
    public final int f51717d;

    /* JADX INFO: renamed from: e */
    public final boolean f51718e;

    /* JADX INFO: renamed from: f */
    public final int f51719f;

    public kx2(String str, int i10, int i11, int i12, boolean z10, int i13) {
        this.f51714a = str;
        this.f51715b = i10;
        this.f51716c = i11;
        this.f51717d = i12;
        this.f51718e = z10;
        this.f51719f = i13;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        String str = this.f51714a;
        Bundle bundle = (Bundle) obj;
        i63.m50616b(bundle, C11807bt.f67005P, str, !TextUtils.isEmpty(str));
        int i10 = this.f51715b;
        i63.m50617c(bundle, "cnt", i10, i10 != -2);
        bundle.putInt("gnt", this.f51716c);
        bundle.putInt("pt", this.f51717d);
        Bundle bundleM50615a = i63.m50615a(bundle, "device");
        bundle.putBundle("device", bundleM50615a);
        Bundle bundleM50615a2 = i63.m50615a(bundleM50615a, "network");
        bundleM50615a.putBundle("network", bundleM50615a2);
        bundleM50615a2.putInt("active_network_state", this.f51719f);
        bundleM50615a2.putBoolean("active_network_metered", this.f51718e);
    }
}
