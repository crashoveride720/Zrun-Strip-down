package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class hu2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f49489a;

    /* JADX INFO: renamed from: b */
    public final boolean f49490b;

    /* JADX INFO: renamed from: c */
    public final boolean f49491c;

    /* JADX INFO: renamed from: d */
    public final boolean f49492d;

    /* JADX INFO: renamed from: e */
    public final boolean f49493e;

    public hu2(String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f49489a = str;
        this.f49490b = z10;
        this.f49491c = z11;
        this.f49492d = z12;
        this.f49493e = z13;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f49489a;
        if (!str.isEmpty()) {
            bundle.putString("inspector_extras", str);
        }
        boolean z10 = this.f49490b;
        bundle.putInt("test_mode", z10 ? 1 : 0);
        boolean z11 = this.f49491c;
        bundle.putInt("linked_device", z11 ? 1 : 0);
        if (z10 || z11) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43684Ta)).booleanValue()) {
                bundle.putInt("risd", !this.f49492d ? 1 : 0);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43752Xa)).booleanValue()) {
                bundle.putBoolean("collect_response_logs", this.f49493e);
            }
        }
    }
}
