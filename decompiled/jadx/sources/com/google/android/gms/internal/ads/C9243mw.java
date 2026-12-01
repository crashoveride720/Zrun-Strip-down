package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9243mw {

    /* JADX INFO: renamed from: a */
    public final String f52887a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f52888b;

    /* JADX INFO: renamed from: c */
    public final String f52889c;

    /* JADX INFO: renamed from: d */
    public final String f52890d;

    /* JADX INFO: renamed from: e */
    public final boolean f52891e;

    public C9243mw(String str, VersionInfoParcel versionInfoParcel, String str2, JSONObject jSONObject, boolean z10, boolean z11) {
        this.f52890d = versionInfoParcel.afmaVersion;
        this.f52888b = jSONObject;
        this.f52889c = str;
        this.f52887a = str2;
        this.f52891e = z11;
    }

    /* JADX INFO: renamed from: a */
    public final String m53157a() {
        return this.f52887a;
    }

    /* JADX INFO: renamed from: b */
    public final String m53158b() {
        return this.f52890d;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m53159c() {
        return this.f52888b;
    }

    /* JADX INFO: renamed from: d */
    public final String m53160d() {
        return this.f52889c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m53161e() {
        return this.f52891e;
    }
}
