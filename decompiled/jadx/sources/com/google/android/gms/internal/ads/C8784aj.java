package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.aj */
/* JADX INFO: loaded from: classes4.dex */
public final class C8784aj {

    /* JADX INFO: renamed from: a */
    public final Bundle f42784a;

    public C8784aj(Bundle bundle) {
        this.f42784a = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final String m46275a() {
        return this.f42784a.getString("install_referrer");
    }

    /* JADX INFO: renamed from: b */
    public final long m46276b() {
        return this.f42784a.getLong("referrer_click_timestamp_seconds");
    }

    /* JADX INFO: renamed from: c */
    public final long m46277c() {
        return this.f42784a.getLong("install_begin_timestamp_seconds");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m46278d() {
        return this.f42784a.getBoolean("google_play_instant");
    }

    /* JADX INFO: renamed from: e */
    public final long m46279e() {
        return this.f42784a.getLong("referrer_click_timestamp_server_seconds");
    }

    /* JADX INFO: renamed from: f */
    public final long m46280f() {
        return this.f42784a.getLong("install_begin_timestamp_server_seconds");
    }

    /* JADX INFO: renamed from: g */
    public final String m46281g() {
        return this.f42784a.getString("install_version");
    }
}
