package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ew2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f47195a;

    /* JADX INFO: renamed from: b */
    public final Bundle f47196b;

    /* JADX INFO: renamed from: c */
    public final String f47197c;

    public ew2(String str, Bundle bundle, String str2) {
        this.f47195a = str;
        this.f47196b = bundle;
        this.f47197c = str2;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("rtb", this.f47195a);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44121s5)).booleanValue()) {
            String str = this.f47197c;
            if (!str.isEmpty()) {
                bundle.putString("cld_status", str);
            }
        }
        Bundle bundle2 = this.f47196b;
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("adapter_initialization_status", bundle2);
    }
}
