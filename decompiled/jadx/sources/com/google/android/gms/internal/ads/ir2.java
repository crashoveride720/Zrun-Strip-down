package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ir2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final JSONObject f50040a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f50041b;

    public ir2(JSONObject jSONObject, JSONObject jSONObject2) {
        this.f50040a = jSONObject;
        this.f50041b = jSONObject2;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        JSONObject jSONObject = this.f50040a;
        Bundle bundle = (Bundle) obj;
        if (jSONObject != null) {
            bundle.putString("fwd_cld", jSONObject.toString());
        }
        JSONObject jSONObject2 = this.f50041b;
        if (jSONObject2 != null) {
            bundle.putString("fwd_common_cld", jSONObject2.toString());
        }
    }
}
