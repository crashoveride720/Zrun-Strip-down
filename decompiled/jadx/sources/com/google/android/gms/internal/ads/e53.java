package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class e53 {

    /* JADX INFO: renamed from: a */
    public final String f46767a;

    /* JADX INFO: renamed from: b */
    public final String f46768b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f46769c;

    /* JADX INFO: renamed from: d */
    public final JSONObject f46770d;

    public e53(JsonReader jsonReader) throws IllegalStateException, JSONException, IOException, NumberFormatException {
        JSONObject jSONObjectM98954d = C21195q0.m98954d(jsonReader);
        this.f46770d = jSONObjectM98954d;
        this.f46767a = jSONObjectM98954d.optString("ad_html", null);
        this.f46768b = jSONObjectM98954d.optString("ad_base_url", null);
        this.f46769c = jSONObjectM98954d.optJSONObject("ad_json");
    }
}
