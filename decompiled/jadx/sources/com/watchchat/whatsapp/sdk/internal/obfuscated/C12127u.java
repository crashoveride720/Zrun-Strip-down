package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.google.gson.JsonObject;
import com.watchchat.whatsapp.sdk.C12055c;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C12127u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12055c f69142a;

    public C12127u(C12055c c12055c) {
        this.f69142a = c12055c;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66565a() {
        JsonObject jsonObjectM66289c = this.f69142a.m66289c();
        long jM66562a = C12125t.m66562a();
        long asLong = jsonObjectM66289c.get("sampledAtElapsedMs").getAsLong();
        if (jsonObjectM66289c.get("serverTimeMs").getAsLong() <= 0 || asLong < 0 || jM66562a < asLong || jM66562a - asLong >= 120000) {
            throw new WaException(WaErrorCode.NOT_READY, "E_ANDROID_ADMISSION_CLOCK", true, 1000L, null);
        }
        return jsonObjectM66289c;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66566a(JsonObject jsonObject, String str) {
        C12055c c12055c = this.f69142a;
        c12055c.getClass();
        if (str.matches("(challenges|commit|results|recover|cleanup-reports|rebind-preflights)")) {
            return c12055c.f68915b.mo1253a("POST", "/api/v3/android/whatsapp/independent-reauthorizations-v2/".concat(str), jsonObject, null);
        }
        C16412h0.m82600a("admission endpoint");
        return null;
    }
}
