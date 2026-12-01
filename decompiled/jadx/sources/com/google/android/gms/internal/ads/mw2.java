package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class mw2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final boolean f52899a;

    /* JADX INFO: renamed from: b */
    public final boolean f52900b;

    /* JADX INFO: renamed from: c */
    public final String f52901c;

    /* JADX INFO: renamed from: d */
    public final boolean f52902d;

    /* JADX INFO: renamed from: e */
    public final int f52903e;

    /* JADX INFO: renamed from: f */
    public final int f52904f;

    /* JADX INFO: renamed from: g */
    public final int f52905g;

    /* JADX INFO: renamed from: h */
    public final String f52906h;

    public mw2(boolean z10, boolean z11, String str, boolean z12, int i10, int i11, int i12, String str2) {
        this.f52899a = z10;
        this.f52900b = z11;
        this.f52901c = str;
        this.f52902d = z12;
        this.f52903e = i10;
        this.f52904f = i11;
        this.f52905g = i12;
        this.f52906h = str2;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("js", this.f52901c);
        bundle.putBoolean("is_nonagon", true);
        bundle.putString("extra_caps", (String) C19327a0.m93451c().m58502d(b40.f43661S4));
        bundle.putInt("target_api", this.f52903e);
        bundle.putInt("dv", this.f52904f);
        bundle.putInt("lv", this.f52905g);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43908g7)).booleanValue()) {
            String str = this.f52906h;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("ev", str);
            }
        }
        Bundle bundleM50615a = i63.m50615a(bundle, "sdk_env");
        bundleM50615a.putBoolean("mf", ((Boolean) e60.f46779g.m53280e()).booleanValue());
        bundleM50615a.putBoolean("instant_app", this.f52899a);
        bundleM50615a.putBoolean("lite", this.f52900b);
        bundleM50615a.putBoolean("is_privileged_process", this.f52902d);
        bundle.putBundle("sdk_env", bundleM50615a);
        Bundle bundleM50615a2 = i63.m50615a(bundleM50615a, "build_meta");
        bundleM50615a2.putString("cl", "982601081");
        bundleM50615a2.putString("rapid_rc", "dev");
        bundleM50615a2.putString("rapid_rollup", "HEAD");
        bundleM50615a.putBundle("build_meta", bundleM50615a2);
    }
}
