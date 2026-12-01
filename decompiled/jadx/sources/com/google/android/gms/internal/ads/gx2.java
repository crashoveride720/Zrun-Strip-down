package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class gx2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final boolean f48859a;

    /* JADX INFO: renamed from: b */
    public final boolean f48860b;

    /* JADX INFO: renamed from: c */
    public final String f48861c;

    /* JADX INFO: renamed from: d */
    public final boolean f48862d;

    /* JADX INFO: renamed from: e */
    public final boolean f48863e;

    /* JADX INFO: renamed from: f */
    public final boolean f48864f;

    /* JADX INFO: renamed from: g */
    public final String f48865g;

    /* JADX INFO: renamed from: h */
    public final String f48866h;

    /* JADX INFO: renamed from: i */
    public final String f48867i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f48868j;

    /* JADX INFO: renamed from: k */
    public final String f48869k;

    /* JADX INFO: renamed from: l */
    public final String f48870l;

    /* JADX INFO: renamed from: m */
    public final String f48871m;

    /* JADX INFO: renamed from: n */
    public final boolean f48872n;

    /* JADX INFO: renamed from: o */
    public final String f48873o;

    /* JADX INFO: renamed from: p */
    public final long f48874p;

    /* JADX INFO: renamed from: q */
    public final boolean f48875q;

    /* JADX INFO: renamed from: r */
    public final String f48876r;

    /* JADX INFO: renamed from: s */
    public final int f48877s;

    /* JADX INFO: renamed from: t */
    public final String f48878t;

    public gx2(boolean z10, boolean z11, String str, boolean z12, boolean z13, boolean z14, String str2, ArrayList arrayList, String str3, String str4, String str5, boolean z15, String str6, long j10, boolean z16, String str7, int i10, String str8, String str9, String str10) {
        this.f48859a = z10;
        this.f48860b = z11;
        this.f48861c = str;
        this.f48862d = z12;
        this.f48863e = z13;
        this.f48864f = z14;
        this.f48865g = str2;
        this.f48866h = str8;
        this.f48868j = arrayList;
        this.f48869k = str3;
        this.f48870l = str4;
        this.f48871m = str5;
        this.f48872n = z15;
        this.f48873o = str6;
        this.f48874p = j10;
        this.f48875q = z16;
        this.f48876r = str7;
        this.f48877s = i10;
        this.f48878t = str10;
        this.f48867i = str9;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0070  */
    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        String str;
        Bundle bundle = (Bundle) obj;
        bundle.putBoolean("cog", this.f48859a);
        bundle.putBoolean("coh", this.f48860b);
        bundle.putString("gl", this.f48861c);
        bundle.putBoolean("simulator", this.f48862d);
        bundle.putBoolean("is_latchsky", this.f48863e);
        bundle.putInt("build_api_level", this.f48877s);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43669Sc)).booleanValue()) {
            bundle.putBoolean("is_sidewinder", this.f48864f);
        }
        bundle.putString("hl", this.f48865g);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44257zf)).booleanValue()) {
            bundle.putString("dlc", this.f48866h);
        } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f43364Af)).booleanValue()) {
            bundle.putString("dlc", this.f48866h);
        }
        ArrayList<String> arrayList = this.f48868j;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        String str2 = this.f48867i;
        if (str2 != null) {
            bundle.putString("dgl", str2);
        }
        bundle.putString("mv", this.f48869k);
        bundle.putString("submodel", this.f48873o);
        Bundle bundleM50615a = i63.m50615a(bundle, "device");
        bundle.putBundle("device", bundleM50615a);
        bundleM50615a.putString("build", this.f48871m);
        bundleM50615a.putLong("remaining_data_partition_space", this.f48874p);
        Bundle bundleM50615a2 = i63.m50615a(bundleM50615a, "browser");
        bundleM50615a.putBundle("browser", bundleM50615a2);
        bundleM50615a2.putBoolean("is_browser_custom_tabs_capable", this.f48872n);
        String str3 = this.f48870l;
        if (!TextUtils.isEmpty(str3)) {
            Bundle bundleM50615a3 = i63.m50615a(bundleM50615a, "play_store");
            bundleM50615a.putBundle("play_store", bundleM50615a3);
            bundleM50615a3.putString("package_version", str3);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43950id)).booleanValue()) {
            bundle.putBoolean("is_bstar", this.f48875q);
        }
        String str4 = this.f48876r;
        if (!TextUtils.isEmpty(str4)) {
            bundle.putString("v_unity", str4);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43842cd)).booleanValue()) {
            i63.m50618d(bundle, "gotmt_l", true, ((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue());
            i63.m50618d(bundle, "gotmt_i", true, ((Boolean) C19327a0.m93451c().m58502d(b40.f43771Yc)).booleanValue());
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44078pg)).booleanValue() || (str = this.f48878t) == null) {
            return;
        }
        bundle.putString("sdk_i_s", str);
    }
}
