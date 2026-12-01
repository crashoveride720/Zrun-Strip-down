package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12092c0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12103i;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12053a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaEnvironment f68912a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12055c f68913b;

    public C12053a(C12055c c12055c, WaEnvironment waEnvironment) {
        this.f68913b = c12055c;
        this.f68912a = waEnvironment;
    }

    /* JADX INFO: renamed from: a */
    public final void m66261a(WaTypes.AccountSlot accountSlot, boolean z10) {
        Context context = this.f68913b.f68919f;
        WaEnvironment waEnvironment = this.f68912a;
        if (!JsonParser.parseString(NativeWaPoc.nativeLicenseForget(accountSlot.slotId)).getAsJsonObject().get("ok").getAsBoolean()) {
            C0315s1.m1252a(WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE, "native identity cleanup pending");
        } else if (z10) {
            AbstractC12092c0.m66509a(context, waEnvironment, accountSlot);
            new C12103i(context, waEnvironment, true).m66536b(accountSlot.slotId);
        }
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66260a(WaTypes.AccountSlot accountSlot, WaTypes.AccountSlot accountSlot2, JsonObject jsonObject) {
        return AbstractC12092c0.m66505a(this.f68913b.f68919f, this.f68912a, accountSlot, accountSlot2, jsonObject);
    }
}
