package com.google.android.gms.internal.ads;

import ge.C13943a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class u31 implements a31 {

    /* JADX INFO: renamed from: a */
    public final C13943a f57761a;

    public u31(C13943a c13943a) {
        this.f57761a = c13943a;
    }

    @Override // com.google.android.gms.internal.ads.a31
    /* JADX INFO: renamed from: a */
    public final void mo45994a(JSONObject jSONObject) {
        C13943a.a aVarM73772a;
        C13943a.c cVarM73775a;
        C13943a.b bVarM73774a;
        if (jSONObject.has("AvailableMemoryTier") && (bVarM73774a = C13943a.b.m73774a(jSONObject.optInt("AvailableMemoryTier", -1))) != null) {
            this.f57761a.m73770e(bVarM73774a);
        }
        if (jSONObject.has("AvailableProcessorTier") && (cVarM73775a = C13943a.c.m73775a(jSONObject.optInt("AvailableProcessorTier", -1))) != null) {
            this.f57761a.m73771f(cVarM73775a);
        }
        if (!jSONObject.has("AdvertisedMemoryTier") || (aVarM73772a = C13943a.a.m73772a(jSONObject.optInt("AdvertisedMemoryTier", -1))) == null) {
            return;
        }
        this.f57761a.m73769d(aVarM73772a);
    }
}
