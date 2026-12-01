package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class iy2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f50137a;

    /* JADX INFO: renamed from: b */
    public final int f50138b;

    public iy2(String str, int i10) {
        this.f50137a = str;
        this.f50138b = i10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        int i10;
        String str = this.f50137a;
        JSONObject jSONObject = (JSONObject) obj;
        if (TextUtils.isEmpty(str) || (i10 = this.f50138b) == -1) {
            return;
        }
        try {
            JSONObject jSONObjectM98958h = C21195q0.m98958h(jSONObject, "pii");
            jSONObjectM98958h.put("pvid", str);
            jSONObjectM98958h.put("pvid_s", i10);
        } catch (JSONException e10) {
            C21183m1.m98903l("Failed putting gms core app set ID info.", e10);
        }
    }
}
