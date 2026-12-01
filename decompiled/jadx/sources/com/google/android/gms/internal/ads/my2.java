package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class my2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final JSONObject f52924a;

    public my2(JSONObject jSONObject) {
        this.f52924a = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        try {
            ((JSONObject) obj).put("cache_state", this.f52924a);
        } catch (JSONException unused) {
            C21183m1.m98902k("Unable to get cache_state");
        }
    }
}
