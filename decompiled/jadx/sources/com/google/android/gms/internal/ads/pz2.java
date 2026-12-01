package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class pz2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f54714a;

    public pz2(String str) {
        this.f54714a = str;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            String str = this.f54714a;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C21195q0.m98958h(jSONObject, "pii").put("adsid", str);
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Failed putting trustless token.", e10);
        }
    }
}
