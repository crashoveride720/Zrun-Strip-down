package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class uy2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f58238a;

    /* JADX INFO: renamed from: b */
    public final String f58239b;

    public uy2(String str, String str2) {
        this.f58238a = str;
        this.f58239b = str2;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        try {
            JSONObject jSONObjectM98958h = C21195q0.m98958h((JSONObject) obj, "pii");
            jSONObjectM98958h.put("doritos", this.f58238a);
            jSONObjectM98958h.put("doritos_v2", this.f58239b);
        } catch (JSONException unused) {
            C21183m1.m98902k("Failed putting doritos string.");
        }
    }
}
