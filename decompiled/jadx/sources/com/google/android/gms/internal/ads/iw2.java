package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class iw2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f50107a;

    /* JADX INFO: renamed from: b */
    public final String f50108b;

    /* JADX INFO: renamed from: c */
    public final String f50109c;

    /* JADX INFO: renamed from: d */
    public final String f50110d;

    /* JADX INFO: renamed from: e */
    public final Long f50111e;

    public iw2(String str, String str2, String str3, String str4, Long l10) {
        this.f50107a = str;
        this.f50108b = str2;
        this.f50109c = str3;
        this.f50110d = str4;
        this.f50111e = l10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        i63.m50619e(bundle, "gmp_app_id", this.f50107a);
        i63.m50619e(bundle, "fbs_aiid", this.f50108b);
        i63.m50619e(bundle, "fbs_aeid", this.f50109c);
        i63.m50619e(bundle, "apm_id_origin", this.f50110d);
        Long l10 = this.f50111e;
        if (l10 != null) {
            bundle.putLong("sai_timeout", l10.longValue());
        }
    }
}
