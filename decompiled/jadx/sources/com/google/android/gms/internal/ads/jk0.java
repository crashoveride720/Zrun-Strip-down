package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class jk0 {

    /* JADX INFO: renamed from: a */
    public final boolean f50859a;

    /* JADX INFO: renamed from: b */
    public final String f50860b;

    /* JADX INFO: renamed from: c */
    public final boolean f50861c;

    /* JADX INFO: renamed from: d */
    public final boolean f50862d;

    /* JADX INFO: renamed from: e */
    public final String f50863e;

    /* JADX INFO: renamed from: f */
    public final int f50864f;

    /* JADX INFO: renamed from: g */
    public final String f50865g;

    /* JADX INFO: renamed from: h */
    public final Bundle f50866h;

    public jk0(boolean z10, String str, boolean z11, boolean z12, String str2, int i10, String str3, String str4) {
        this.f50859a = z10;
        this.f50860b = str;
        this.f50861c = z11;
        this.f50862d = z12;
        this.f50863e = str2;
        this.f50864f = i10;
        this.f50865g = str3;
        Bundle bundleM98962l = null;
        if (!TextUtils.isEmpty(str4)) {
            try {
                bundleM98962l = C21195q0.m98962l(new JSONObject(str4));
            } catch (JSONException e10) {
                C19070s.m92446l().m57511l(e10, "PlayPrewarmOptions.parseHsdpExtraQueryParams");
            }
        }
        this.f50866h = bundleM98962l;
    }

    /* JADX INFO: renamed from: a */
    public static jk0 m51386a(JSONObject jSONObject) {
        return new jk0(jSONObject.optBoolean("enable_prewarming", false), jSONObject.optString("prefetch_url", ""), jSONObject.optBoolean("skip_offline_notification_flow", false), jSONObject.optBoolean("enable_hsdp_service", false), jSONObject.optString("target_package", ""), jSONObject.optInt("hsdp_invocation_callback_bitmask", 0), jSONObject.optString("referrer", ""), jSONObject.optString("extra_query_params", "{}"));
    }
}
