package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class ks1 extends ls1 {

    /* JADX INFO: renamed from: b */
    public final JSONObject f51586b;

    /* JADX INFO: renamed from: c */
    public final boolean f51587c;

    /* JADX INFO: renamed from: d */
    public final boolean f51588d;

    /* JADX INFO: renamed from: e */
    public final boolean f51589e;

    /* JADX INFO: renamed from: f */
    public final boolean f51590f;

    /* JADX INFO: renamed from: g */
    public final String f51591g;

    /* JADX INFO: renamed from: h */
    public final JSONObject f51592h;

    public ks1(z43 z43Var, JSONObject jSONObject) {
        super(z43Var);
        this.f51586b = C21195q0.m98959i(jSONObject, "tracking_urls_and_actions", "active_view");
        this.f51587c = C21195q0.m98960j(false, jSONObject, "allow_pub_owned_ad_view");
        this.f51588d = C21195q0.m98960j(false, jSONObject, "attribution", "allow_pub_rendering");
        this.f51589e = C21195q0.m98960j(false, jSONObject, "enable_omid");
        this.f51591g = C21195q0.m98961k("", jSONObject, "watermark_overlay_png_base64");
        this.f51590f = jSONObject.optJSONObject("overlay") != null;
        this.f51592h = jSONObject.optJSONObject("omid_settings");
    }

    @Override // com.google.android.gms.internal.ads.ls1
    /* JADX INFO: renamed from: a */
    public final JSONObject mo51933a() {
        JSONObject jSONObject = this.f51586b;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            return new JSONObject(this.f52162a.f60791z);
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ls1
    /* JADX INFO: renamed from: b */
    public final boolean mo51934b() {
        return this.f51590f;
    }

    @Override // com.google.android.gms.internal.ads.ls1
    /* JADX INFO: renamed from: c */
    public final boolean mo51935c() {
        return this.f51587c;
    }

    @Override // com.google.android.gms.internal.ads.ls1
    /* JADX INFO: renamed from: d */
    public final boolean mo51936d() {
        return this.f51589e;
    }

    @Override // com.google.android.gms.internal.ads.ls1
    /* JADX INFO: renamed from: e */
    public final boolean mo51937e() {
        return this.f51588d;
    }

    @Override // com.google.android.gms.internal.ads.ls1
    /* JADX INFO: renamed from: f */
    public final String mo51938f() {
        return this.f51591g;
    }

    @Override // com.google.android.gms.internal.ads.ls1
    /* JADX INFO: renamed from: g */
    public final w53 mo51939g() {
        JSONObject jSONObject = this.f51592h;
        return jSONObject != null ? new w53(jSONObject) : this.f52162a.f60736V;
    }
}
