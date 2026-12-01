package com.watchchat.whatsapp.sdk;

import com.google.gson.JsonObject;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12072K;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C12139l {

    /* JADX INFO: renamed from: a */
    public final JsonObject f69153a;

    /* JADX INFO: renamed from: b */
    public final WaTypes.AccountSlot f69154b;

    /* JADX INFO: renamed from: c */
    public final String f69155c;

    /* JADX INFO: renamed from: d */
    public final String f69156d;

    /* JADX INFO: renamed from: e */
    public final String f69157e;

    /* JADX INFO: renamed from: f */
    public final String f69158f;

    /* JADX INFO: renamed from: g */
    public final String f69159g;

    /* JADX INFO: renamed from: h */
    public final long f69160h;

    public C12139l(JsonObject jsonObject, WaTypes.AccountSlot accountSlot, String str, String str2, JsonObject jsonObject2, String str3, String str4) {
        this.f69153a = jsonObject;
        this.f69154b = accountSlot;
        this.f69155c = str;
        this.f69156d = str2;
        this.f69157e = C12055c.m66269f(jsonObject2, "operationId");
        this.f69160h = C12072K.m66443a(jsonObject2, "revision");
        this.f69158f = str3;
        this.f69159g = str4;
    }
}
