package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.baidu.location.LocationConst;
import com.baidu.p055ar.C3007c0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import com.watchchat.whatsapp.sdk.C12140m;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12074M;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12092c0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12119q;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12065D;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12072K;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12101h;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12103i;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12125t;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12069H;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.UUID;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C12140m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12138k f69161a;

    /* JADX INFO: renamed from: b */
    public final C12072K f69162b;

    /* JADX INFO: renamed from: c */
    public final WaEnvironment f69163c;

    /* JADX INFO: renamed from: d */
    public final String f69164d;

    /* JADX INFO: renamed from: e */
    public final String f69165e;

    /* JADX INFO: renamed from: f */
    public final String f69166f;

    /* JADX INFO: renamed from: g */
    public final C12065D f69167g;

    /* JADX INFO: renamed from: h */
    public InterfaceC12069H f69168h = new InterfaceC12069H() { // from class: ak.a2
        @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12069H
        /* JADX INFO: renamed from: a */
        public final void mo1243a(String str, String str2, String str3) {
            C12140m.m66577a(str, str2, str3);
        }
    };

    /* JADX INFO: renamed from: i */
    public InterfaceC12137j f69169i;

    public C12140m(C12061i c12061i, C12072K c12072k, WaEnvironment waEnvironment, String str, String str2, String str3, C12065D c12065d) {
        this.f69161a = c12061i;
        this.f69162b = c12072k;
        this.f69163c = waEnvironment;
        this.f69164d = str;
        this.f69165e = str2;
        this.f69166f = str3;
        this.f69167g = c12065d;
    }

    /* JADX INFO: renamed from: b */
    public static JsonObject m66578b(JsonObject jsonObject, String str) {
        if (jsonObject != null && jsonObject.has(str) && jsonObject.get(str).isJsonObject()) {
            return jsonObject.getAsJsonObject(str);
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m66579c(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null || !jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        String asString = jsonElement.getAsString();
        C12072K.m66444a(asString);
        return asString;
    }

    /* JADX INFO: renamed from: a */
    public final C12139l m66582a(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent, String str, String str2, JsonObject jsonObject) {
        C12140m c12140m;
        if (!this.f69164d.equals(accountSlot.appId) || !this.f69165e.equals(accountSlot.deviceMac)) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        JsonObject jsonObjectM66453a = this.f69162b.m66453a(waExitIntent.requestId, accountSlot.slotId, str);
        if (C12072K.m66445b(jsonObjectM66453a) == 9) {
            return null;
        }
        C12055c c12055c = ((C12061i) this.f69161a).f68977a;
        Context context = c12055c.f68919f;
        if (context != null) {
            AbstractC12092c0.m66509a(context, c12055c.f68914a, accountSlot);
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("channelSHA256", C12101h.m66521a(str2));
        jsonObject2.addProperty("retirementMode", waExitIntent.mode == WaExitIntent.Mode.UNBIND ? "handover" : "logout");
        JsonObject jsonObjectM66580a = m66580a(C12072K.m66445b(jsonObjectM66453a), jsonObjectM66453a, jsonObject2);
        String strM66269f = C12055c.m66269f(jsonObjectM66580a, "operationId");
        JsonObject jsonObjectM66578b = m66578b(jsonObjectM66580a, "data");
        if (!C12101h.m66521a(str2).equals(C12055c.m66269f(jsonObjectM66578b, "channelSHA256"))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        if (C12072K.m66445b(jsonObjectM66580a) == 1) {
            if (!jsonObjectM66578b.has("retirementRegistration")) {
                JsonObject jsonObjectM66578b2 = m66578b(m66578b(waExitIntent.f68860a, "reset"), "request");
                JsonObject jsonObjectM66581a = m66581a(strM66269f, str2);
                jsonObjectM66581a.addProperty("phase", "retirement");
                jsonObjectM66581a.addProperty("retirementOperation", C12055c.m66269f(jsonObjectM66578b, "retirementMode"));
                jsonObjectM66581a.addProperty("retirementIdempotencyKey", waExitIntent.requestId);
                jsonObjectM66581a.addProperty("originalContextId", C12055c.m66269f(jsonObjectM66578b2, "contextId"));
                jsonObjectM66581a.add("originalProof", m66578b(jsonObjectM66578b2, "proof").deepCopy());
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.add("retirementRegistration", jsonObjectM66581a);
                jsonObject3.add("retirementOriginalRequest", jsonObjectM66578b2.deepCopy());
                jsonObject3.addProperty("originalBearer", C12055c.m66269f(waExitIntent.f68860a, "cleanupToken"));
                jsonObjectM66580a = m66580a(1, jsonObjectM66580a, jsonObject3);
                jsonObjectM66578b = m66578b(jsonObjectM66580a, "data");
            }
            JsonObject jsonObjectM66578b3 = m66578b(jsonObjectM66578b, "retirementOriginalRequest");
            JsonObject jsonObjectM66276a = ((C12061i) this.f69161a).f68977a.m66276a("contexts", m66578b(jsonObjectM66578b, "retirementRegistration"), C12055c.m66269f(jsonObjectM66578b, "originalBearer"));
            m66576a(jsonObjectM66276a, strM66269f);
            JsonObject jsonObjectM66578b4 = m66578b(jsonObjectM66276a, C11869f.f67397X);
            if (C12055c.m66269f(jsonObjectM66578b3, "contextId").equals(C12055c.m66269f(jsonObjectM66578b4, "id")) && accountSlot.equals(C12055c.m66263a(jsonObjectM66578b4)) && C12055c.m66269f(jsonObjectM66578b, "retirementMode").equals(C12055c.m66269f(jsonObjectM66578b4, "purpose")) && this.f69166f.equals(C12055c.m66269f(jsonObjectM66578b4, "client_device_id"))) {
                if ((this.f69163c == WaEnvironment.PRODUCTION ? "production" : "test").equals(C12055c.m66269f(jsonObjectM66578b4, "environment"))) {
                    JsonObject jsonObject4 = new JsonObject();
                    jsonObject4.add("retirementContext", jsonObjectM66578b4.deepCopy());
                    jsonObject4.add("retirementRequest", jsonObjectM66578b3.deepCopy());
                    jsonObject4.addProperty("retirementContextSequence", m66579c(jsonObjectM66276a, "retirementContextSequence"));
                    jsonObjectM66580a = m66580a(2, jsonObjectM66580a, jsonObject4);
                    jsonObjectM66578b = m66578b(jsonObjectM66580a, "data");
                }
            }
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        if (C12072K.m66445b(jsonObjectM66580a) == 2) {
            String strM66269f2 = C12055c.m66269f(m66578b(jsonObjectM66578b, "retirementRequest"), "nativeStopProof");
            if (!strM66269f2.matches("wc_wa_stop[23]\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+")) {
                InterfaceC12138k interfaceC12138k = this.f69161a;
                JsonObject jsonObjectM66578b5 = m66578b(jsonObjectM66578b, "retirementContext");
                C12055c c12055c2 = ((C12061i) interfaceC12138k).f68977a;
                Context context2 = c12055c2.f68919f;
                if (context2 == null) {
                    InterfaceC12054b interfaceC12054b = c12055c2.f68917d;
                    if (interfaceC12054b == null) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                        return null;
                    }
                    strM66269f2 = interfaceC12054b.mo1254a(accountSlot, jsonObjectM66578b5);
                } else {
                    WaEnvironment waEnvironment = c12055c2.f68914a;
                    if (!accountSlot.equals(new WaTypes.AccountSlot(AbstractC12092c0.m66507a(jsonObjectM66578b5, "partnerId"), AbstractC12092c0.m66507a(jsonObjectM66578b5, "appId"), AbstractC12092c0.m66507a(jsonObjectM66578b5, "deviceMac"), AbstractC12092c0.m66507a(jsonObjectM66578b5, "sn"), AbstractC12092c0.m66507a(jsonObjectM66578b5, "accountSlot"))) || !WaInstallationIdentity.getOrCreate(context2).clientDeviceId.equals(AbstractC12092c0.m66507a(jsonObjectM66578b5, "client_device_id"))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "independent stop identity mismatch");
                        return null;
                    }
                    C12103i c12103i = new C12103i(context2, waEnvironment, true);
                    String strM66538d = c12103i.m66538d(AbstractC12092c0.m66508a(accountSlot.slotId));
                    if (strM66538d.isEmpty()) {
                        strM66538d = c12103i.m66538d(accountSlot.slotId);
                    }
                    if (strM66538d.isEmpty()) {
                        C0315s1.m1252a(WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE, "original signing key unavailable");
                        return null;
                    }
                    JsonObject asJsonObject = JsonParser.parseString(NativeWaPoc.nativeStopIndependentAuthorization(jsonObjectM66578b5.toString(), waEnvironment.origin(), strM66538d)).getAsJsonObject();
                    strM66269f2 = AbstractC12092c0.m66507a(asJsonObject, "nativeStopProof");
                    if (!asJsonObject.has("ok") || !asJsonObject.get("ok").getAsBoolean() || !strM66269f2.matches("wc_wa_stop[23]\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+") || strM66269f2.length() > 8192) {
                        throw new WaException(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_STOP_PENDING", true, 3000L, null);
                    }
                }
            }
            if (!strM66269f2.matches("wc_wa_stop[23]\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+") || strM66269f2.length() > 8192) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                return null;
            }
            JsonObject jsonObject5 = new JsonObject();
            jsonObject5.addProperty("nativeStopProof", strM66269f2);
            jsonObjectM66580a = m66580a(3, jsonObjectM66580a, jsonObject5);
            m66578b(jsonObjectM66580a, "data");
        }
        ((C12061i) this.f69161a).f68977a.f68916c.m66261a(accountSlot, false);
        if (C12072K.m66445b(jsonObjectM66580a) == 3) {
            jsonObjectM66580a = m66580a(4, jsonObjectM66580a, (JsonObject) null);
        }
        JsonObject jsonObjectM66578b6 = m66578b(jsonObjectM66580a, "data");
        if (C12072K.m66445b(jsonObjectM66580a) == 4) {
            JsonObject jsonObjectM66578b7 = m66578b(jsonObjectM66578b6, "retirementRequest");
            InterfaceC12138k interfaceC12138k2 = this.f69161a;
            JsonObject jsonObject6 = new JsonObject();
            jsonObject6.addProperty("operationId", strM66269f);
            jsonObject6.addProperty("contextId", C12055c.m66269f(jsonObjectM66578b7, "contextId"));
            jsonObject6.add("proof", m66578b(jsonObjectM66578b7, "proof").deepCopy());
            JsonObject jsonObjectM66276a2 = ((C12061i) interfaceC12138k2).f68977a.m66276a("results", jsonObject6, (String) null);
            m66576a(jsonObjectM66276a2, strM66269f);
            if (C12055c.m66266b(jsonObjectM66276a2, "contextSuperseded")) {
                m66583a(jsonObjectM66580a, jsonObjectM66276a2, jsonObjectM66276a2, accountSlot, waExitIntent);
                return m66582a(accountSlot, waExitIntent, str, str2, jsonObject);
            }
            JsonObject jsonObjectM66578b8 = jsonObjectM66578b6;
            if (m66584a(m66578b(jsonObjectM66578b8, "retirementContext")) && "not_committed".equals(C12055c.m66269f(jsonObjectM66276a2, "retirementSubmissionState"))) {
                if (!C12055c.m66266b(jsonObjectM66276a2, "oldGenerationCurrent")) {
                    C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_INDEPENDENT_AUTHORIZATION_OBSOLETE");
                    return null;
                }
                String str3 = "retirementRenewal_" + C12055c.m66269f(jsonObjectM66578b7, "contextId");
                if (!jsonObjectM66578b8.has(str3)) {
                    JsonObject jsonObjectM66581a2 = m66581a(strM66269f, str2);
                    jsonObjectM66581a2.remove("operation");
                    jsonObjectM66581a2.addProperty("phase", "retirement-renew");
                    jsonObjectM66581a2.addProperty("originalContextId", C12055c.m66269f(jsonObjectM66578b7, "contextId"));
                    jsonObjectM66581a2.add("originalProof", m66578b(jsonObjectM66578b7, "proof").deepCopy());
                    jsonObjectM66581a2.addProperty("retirementOperation", C12055c.m66269f(jsonObjectM66578b8, "retirementMode"));
                    jsonObjectM66581a2.addProperty("retirementIdempotencyKey", waExitIntent.requestId);
                    jsonObjectM66581a2.addProperty("renewalRequestId", UUID.randomUUID().toString());
                    JsonObject jsonObject7 = new JsonObject();
                    jsonObject7.add(str3, jsonObjectM66581a2);
                    jsonObjectM66580a = m66580a(C12072K.m66445b(jsonObjectM66580a), jsonObjectM66580a, jsonObject7);
                    jsonObjectM66578b8 = m66578b(jsonObjectM66580a, "data");
                }
                InterfaceC12137j interfaceC12137j = this.f69169i;
                JsonObject jsonObjectM66276a3 = ((C12061i) this.f69161a).f68977a.m66276a("contexts", m66578b(jsonObjectM66578b8, str3), interfaceC12137j == null ? C12055c.m66269f(jsonObjectM66578b8, "originalBearer") : interfaceC12137j.mo1255a(accountSlot));
                m66576a(jsonObjectM66276a3, strM66269f);
                m66583a(jsonObjectM66580a, jsonObjectM66276a3, jsonObjectM66276a2, accountSlot, waExitIntent);
                return m66582a(accountSlot, waExitIntent, str, str2, jsonObject);
            }
            c12140m = this;
            JsonObject jsonObject8 = new JsonObject();
            jsonObject8.addProperty("operationId", strM66269f);
            jsonObject8.addProperty("contextId", C12055c.m66269f(jsonObjectM66578b7, "contextId"));
            jsonObject8.add("proof", m66578b(jsonObjectM66578b7, "proof").deepCopy());
            jsonObject8.addProperty("nativeStopProof", C12055c.m66269f(jsonObjectM66578b8, "nativeStopProof"));
            JsonObject jsonObjectM66276a4 = ((C12061i) c12140m.f69161a).f68977a.m66276a("prepare", jsonObject8, C12055c.m66269f(jsonObjectM66578b8, "originalBearer"));
            m66576a(jsonObjectM66276a4, strM66269f);
            if (!"retirement_committed".equals(C12055c.m66269f(jsonObjectM66276a4, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || !C12055c.m66266b(jsonObjectM66276a4, "serverRetired") || !C12055c.m66266b(jsonObjectM66276a4, "nativeStopConfirmed") || !C12055c.m66266b(jsonObjectM66276a4, "rebindReady") || !C12055c.m66266b(jsonObjectM66276a4, "cleanupPending")) {
                throw new WaException(WaErrorCode.NOT_READY, "E_AUTH_NATIVE_LEASE_HANDOVER_PENDING", true, Math.max(0L, C12055c.m66268d(jsonObjectM66276a4, "retryAfterMs")), null);
            }
            JsonObject jsonObjectM66578b9 = m66578b(jsonObjectM66276a4, "oldScope");
            if (accountSlot.slotId.equals(C12055c.m66269f(jsonObjectM66578b9, "accountSlot")) && accountSlot.appId.equals(C12055c.m66269f(jsonObjectM66578b9, "appId")) && accountSlot.deviceMac.equals(C12055c.m66269f(jsonObjectM66578b9, "deviceMac")) && accountSlot.serverSn.equals(C12055c.m66269f(jsonObjectM66578b9, "sn")) && c12140m.f69166f.equals(C12055c.m66269f(jsonObjectM66578b9, "client_device_id"))) {
                if ((c12140m.f69163c == WaEnvironment.PRODUCTION ? "production" : "test").equals(C12055c.m66269f(jsonObjectM66578b9, "environment"))) {
                    JsonObject jsonObject9 = new JsonObject();
                    jsonObject9.add("prepared", jsonObjectM66276a4.deepCopy());
                    jsonObjectM66580a = c12140m.m66580a(5, jsonObjectM66580a, jsonObject9);
                    jsonObjectM66578b6 = m66578b(jsonObjectM66580a, "data");
                }
            }
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        c12140m = this;
        if (C12072K.m66445b(jsonObjectM66580a) == 5) {
            JsonObject jsonObjectM66578b10 = m66578b(jsonObjectM66578b6, "retirementRequest");
            JsonObject jsonObjectM66581a3 = c12140m.m66581a(strM66269f, str2);
            jsonObjectM66581a3.addProperty("phase", "claim");
            jsonObjectM66581a3.addProperty("retirementContextId", C12055c.m66269f(jsonObjectM66578b10, "contextId"));
            jsonObjectM66581a3.add("retirementProof", m66578b(jsonObjectM66578b10, "proof").deepCopy());
            JsonObject jsonObjectM66276a5 = ((C12061i) c12140m.f69161a).f68977a.m66276a("contexts", jsonObjectM66581a3, (String) null);
            m66576a(jsonObjectM66276a5, strM66269f);
            if (!"claim_context_ready".equals(C12055c.m66269f(jsonObjectM66276a5, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || !m66578b(jsonObjectM66578b6, "prepared").get("oldScope").equals(jsonObjectM66276a5.get("oldScope")) || !C12055c.m66269f(jsonObject, "admissionManifestSHA256").equals(C12055c.m66269f(jsonObjectM66276a5, "admissionManifestSHA256")) || !C12055c.m66269f(jsonObjectM66276a5, "capabilityDigest").matches("[0-9a-f]{64}")) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                return null;
            }
            JsonObject jsonObjectM66578b11 = m66578b(jsonObjectM66276a5, C11869f.f67397X);
            WaTypes.AccountSlot accountSlotM66263a = C12055c.m66263a(jsonObjectM66578b11);
            if (!accountSlot.appId.equals(accountSlotM66263a.appId) || !accountSlot.deviceMac.equals(accountSlotM66263a.deviceMac) || !accountSlot.serverSn.equals(accountSlotM66263a.serverSn) || accountSlot.slotId.equals(accountSlotM66263a.slotId) || !c12140m.f69166f.equals(C12055c.m66269f(jsonObjectM66578b11, "client_device_id"))) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                return null;
            }
            JsonObject jsonObject10 = new JsonObject();
            jsonObject10.add("claimContextResponse", jsonObjectM66276a5.deepCopy());
            jsonObject10.addProperty("claimContextSequence", m66579c(jsonObjectM66276a5, "claimContextSequence"));
            jsonObjectM66580a = c12140m.m66580a(6, jsonObjectM66580a, jsonObject10);
            jsonObjectM66578b6 = m66578b(jsonObjectM66580a, "data");
        }
        if (C12072K.m66445b(jsonObjectM66580a) == 6) {
            JsonObject jsonObjectM66578b12 = m66578b(m66578b(jsonObjectM66578b6, "claimContextResponse"), C11869f.f67397X);
            WaTypes.AccountSlot accountSlotM66263a2 = C12055c.m66263a(jsonObjectM66578b12);
            InterfaceC12138k interfaceC12138k3 = c12140m.f69161a;
            WaTypes.AccountSlot accountSlot2 = "handover".equals(C12055c.m66269f(jsonObjectM66578b6, "retirementMode")) ? null : accountSlot;
            C12055c c12055c3 = ((C12061i) interfaceC12138k3).f68977a;
            c12055c3.m66280a(jsonObjectM66578b12, accountSlotM66263a2, "claim", true);
            JsonObject jsonObjectM66260a = c12055c3.f68916c.m66260a(accountSlotM66263a2, accountSlot2, jsonObjectM66578b12);
            JsonObject jsonObject11 = new JsonObject();
            jsonObject11.addProperty("operationId", strM66269f);
            jsonObject11.addProperty("contextId", C12055c.m66269f(jsonObjectM66578b12, "id"));
            jsonObject11.addProperty("retirementContextId", C12055c.m66269f(m66578b(jsonObjectM66578b6, "retirementRequest"), "contextId"));
            jsonObject11.add("proof", jsonObjectM66260a);
            JsonObject jsonObject12 = new JsonObject();
            jsonObject12.add("commitRequest", jsonObject11);
            jsonObjectM66580a = c12140m.m66580a(7, jsonObjectM66580a, jsonObject12);
            jsonObjectM66578b6 = m66578b(jsonObjectM66580a, "data");
        }
        if (C12072K.m66445b(jsonObjectM66580a) == 7) {
            JsonObject jsonObjectM66578b13 = m66578b(jsonObjectM66578b6, "commitRequest");
            JsonObject jsonObject13 = new JsonObject();
            String[] strArr = {"operationId", "contextId", "proof"};
            for (int i10 = 0; i10 < 3; i10++) {
                String str4 = strArr[i10];
                jsonObject13.add(str4, jsonObjectM66578b13.get(str4).deepCopy());
            }
            JsonObject jsonObjectM66276a6 = ((C12061i) c12140m.f69161a).f68977a.m66276a("results", jsonObject13, (String) null);
            m66576a(jsonObjectM66276a6, strM66269f);
            if (C12055c.m66266b(jsonObjectM66276a6, "contextSuperseded") && jsonObjectM66276a6.has("currentClaimContext") && "not_committed".equals(C12055c.m66269f(jsonObjectM66276a6, "claimSubmissionState"))) {
                JsonObject jsonObjectDeepCopy = m66578b(jsonObjectM66578b6, "claimContextResponse").deepCopy();
                jsonObjectDeepCopy.add(C11869f.f67397X, m66578b(jsonObjectM66276a6, "currentClaimContext").deepCopy());
                jsonObjectDeepCopy.addProperty("claimContextSequence", m66579c(jsonObjectM66276a6, "claimContextSequence"));
                C12072K c12072k = c12140m.f69162b;
                long jM66443a = C12072K.m66443a(jsonObjectM66580a, "revision");
                synchronized (c12072k) {
                    c12072k.m66452a(strM66269f, jM66443a, false, jsonObjectDeepCopy.getAsJsonObject(C11869f.f67397X), jsonObjectDeepCopy, null, C12072K.m66446b(jsonObjectDeepCopy, "claimContextSequence"), jsonObjectM66276a6);
                }
                return m66582a(accountSlot, waExitIntent, str, str2, jsonObject);
            }
            if (!"business_committed".equals(C12055c.m66269f(jsonObjectM66276a6, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || !C12055c.m66266b(jsonObjectM66276a6, "resultAvailable") || (C12055c.m66266b(jsonObjectM66276a6, "receiptOnly") && !"committed".equals(C12055c.m66269f(jsonObjectM66276a6, "claimSubmissionState")))) {
                if ("obsolete".equals(C12055c.m66269f(jsonObjectM66276a6, LocationConst.HDYawConst.KEY_HD_YAW_STATE))) {
                    C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_INDEPENDENT_AUTHORIZATION_OBSOLETE");
                    return null;
                }
                if (c12140m.m66584a(m66578b(m66578b(jsonObjectM66578b6, "claimContextResponse"), C11869f.f67397X)) && "not_committed".equals(C12055c.m66269f(jsonObjectM66276a6, "claimSubmissionState"))) {
                    JsonObject jsonObjectM66578b14 = m66578b(jsonObjectM66578b6, "retirementRequest");
                    JsonObject jsonObjectM66581a4 = c12140m.m66581a(strM66269f, str2);
                    jsonObjectM66581a4.addProperty("phase", "claim");
                    jsonObjectM66581a4.addProperty("retirementContextId", C12055c.m66269f(jsonObjectM66578b14, "contextId"));
                    jsonObjectM66581a4.add("retirementProof", m66578b(jsonObjectM66578b14, "proof").deepCopy());
                    String str5 = "claimRenewal_" + C12055c.m66269f(jsonObjectM66578b13, "contextId");
                    if (!jsonObjectM66578b6.has(str5)) {
                        JsonObject jsonObject14 = new JsonObject();
                        jsonObject14.add(str5, jsonObjectM66581a4);
                        jsonObjectM66580a = c12140m.m66580a(C12072K.m66445b(jsonObjectM66580a), jsonObjectM66580a, jsonObject14);
                        jsonObjectM66578b6 = m66578b(jsonObjectM66580a, "data");
                    }
                    JsonObject jsonObjectM66276a7 = ((C12061i) c12140m.f69161a).f68977a.m66276a("contexts", m66578b(jsonObjectM66578b6, str5), (String) null);
                    m66576a(jsonObjectM66276a7, strM66269f);
                    if (!"claim_context_ready".equals(C12055c.m66269f(jsonObjectM66276a7, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || !m66578b(jsonObjectM66578b6, "prepared").get("oldScope").equals(jsonObjectM66276a7.get("oldScope")) || !C12055c.m66269f(jsonObject, "admissionManifestSHA256").equals(C12055c.m66269f(jsonObjectM66276a7, "admissionManifestSHA256")) || !C12055c.m66269f(m66578b(jsonObjectM66578b6, "claimContextResponse"), "capabilityDigest").equals(C12055c.m66269f(jsonObjectM66276a7, "capabilityDigest"))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                        return null;
                    }
                    m66579c(jsonObjectM66276a7, "claimContextSequence");
                    c12140m.f69162b.m66455a(strM66269f, C12072K.m66443a(jsonObjectM66580a, "revision"), jsonObjectM66276a7, jsonObjectM66276a6);
                    return m66582a(accountSlot, waExitIntent, str, str2, jsonObject);
                }
                jsonObjectM66276a6 = ((C12061i) c12140m.f69161a).f68977a.m66276a("commit", jsonObjectM66578b13, (String) null);
            }
            m66576a(jsonObjectM66276a6, strM66269f);
            if (!C12055c.m66266b(jsonObjectM66276a6, "receiptOnly")) {
                m66575a(jsonObjectM66578b6, jsonObjectM66276a6);
            } else if (!"business_committed".equals(C12055c.m66269f(jsonObjectM66276a6, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || !"committed".equals(C12055c.m66269f(jsonObjectM66276a6, "claimSubmissionState"))) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                return null;
            }
            JsonObject jsonObject15 = new JsonObject();
            jsonObject15.add("committed", jsonObjectM66276a6.deepCopy());
            jsonObjectM66580a = c12140m.m66580a(8, jsonObjectM66580a, jsonObject15);
            jsonObjectM66578b6 = m66578b(jsonObjectM66580a, "data");
        }
        if (C12072K.m66445b(jsonObjectM66580a) != 8) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        JsonObject jsonObjectM66578b15 = m66578b(jsonObjectM66578b6, "commitRequest");
        JsonObject jsonObject16 = new JsonObject();
        String[] strArr2 = {"operationId", "contextId", "proof"};
        for (int i11 = 0; i11 < 3; i11++) {
            String str6 = strArr2[i11];
            jsonObject16.add(str6, jsonObjectM66578b15.get(str6).deepCopy());
        }
        JsonObject jsonObjectM66276a8 = ((C12061i) c12140m.f69161a).f68977a.m66276a("results", jsonObject16, (String) null);
        m66576a(jsonObjectM66276a8, strM66269f);
        if (C12055c.m66266b(jsonObjectM66276a8, "receiptOnly") || jsonObjectM66578b6.has("credentialRecoveries")) {
            try {
                c12140m.f69168h.mo1243a(strM66269f, "claim_recovered", "started");
            } catch (RuntimeException unused) {
            }
            jsonObjectM66276a8 = new C12142o((C12061i) c12140m.f69161a, c12140m.f69162b, jsonObject, c12140m.m66581a(strM66269f, str2)).m66599c(jsonObjectM66276a8);
            jsonObjectM66580a = c12140m.f69162b.m66450a();
            jsonObjectM66578b6 = m66578b(jsonObjectM66580a, "data");
            try {
                c12140m.f69168h.mo1243a(strM66269f, "claim_recovered", "succeeded");
            } catch (RuntimeException unused2) {
            }
        }
        m66575a(jsonObjectM66578b6, jsonObjectM66276a8);
        JsonObject jsonObjectM66578b16 = m66578b(m66578b(jsonObjectM66578b6, "claimContextResponse"), C11869f.f67397X);
        WaTypes.AccountSlot accountSlotM66263a3 = C12055c.m66263a(jsonObjectM66578b16);
        JsonObject jsonObjectM66578b17 = m66578b(jsonObjectM66276a8, "independentAdmission");
        try {
            JsonObject asJsonObject2 = JsonParser.parseString(new String(AbstractC12074M.m66460a(C12055c.m66269f(jsonObjectM66578b17, "payload"), 16384), StandardCharsets.UTF_8)).getAsJsonObject();
            if ("android-whatsapp-independent-reauthorization-v1".equals(C12055c.m66269f(asJsonObject2, "contractRevision"))) {
                if ((c12140m.f69163c == WaEnvironment.PRODUCTION ? "production" : "test").equals(C12055c.m66269f(asJsonObject2, "environment")) && c12140m.f69164d.equals(C12055c.m66269f(asJsonObject2, "appId")) && m66578b(jsonObjectM66578b6, "prepared").get("oldScope").equals(asJsonObject2.get("oldScope")) && C12055c.m66269f(m66578b(jsonObjectM66578b6, "prepared"), "resetId").equals(C12055c.m66269f(asJsonObject2, "resetId")) && C12055c.m66269f(m66578b(jsonObjectM66578b6, "retirementRequest"), "contextId").equals(C12055c.m66269f(asJsonObject2, "retirementContextId")) && C12101h.m66521a(C12055c.m66269f(jsonObjectM66578b6, "nativeStopProof")).equals(C12055c.m66269f(asJsonObject2, "stopProofSHA256")) && C12055c.m66269f(m66578b(jsonObjectM66578b6, "claimContextResponse"), "capabilityDigest").equals(C12055c.m66269f(asJsonObject2, "capabilityDigest")) && C12055c.m66269f(jsonObject, "admissionManifestSHA256").equals(C12055c.m66269f(asJsonObject2, "admissionManifestSHA256"))) {
                    JsonObject jsonObjectM66578b18 = m66578b(asJsonObject2, "targetScope");
                    String[] strArr3 = {"appId", "deviceMac", "sn", "accountSlot", "accountEpoch", "installationGeneration", "client_device_id"};
                    JsonObject jsonObject17 = jsonObjectM66580a;
                    for (int i12 = 0; i12 < 7; i12++) {
                        String str7 = strArr3[i12];
                        if (!C12055c.m66269f(jsonObjectM66578b16, str7).equals(C12055c.m66269f(jsonObjectM66578b18, str7))) {
                            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                            return null;
                        }
                    }
                    JsonObject jsonObjectM66578b19 = m66578b(m66578b(jsonObjectM66578b6, "commitRequest"), "proof");
                    try {
                        byte[] bArrM66460a = AbstractC12074M.m66460a(C12055c.m66269f(jsonObjectM66578b19, "publicKey"), 128);
                        if (bArrM66460a.length == 32) {
                            try {
                                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrM66460a);
                                StringBuilder sb2 = new StringBuilder();
                                int length = bArrDigest.length;
                                int i13 = 0;
                                while (i13 < length) {
                                    byte[] bArr = bArrDigest;
                                    sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(bArr[i13] & 255)));
                                    i13++;
                                    bArrDigest = bArr;
                                    jsonObjectM66578b17 = jsonObjectM66578b17;
                                }
                                JsonObject jsonObject18 = jsonObjectM66578b17;
                                if (sb2.toString().equals(C12055c.m66269f(jsonObjectM66578b18, "deviceKeySHA256")) && C12055c.m66269f(jsonObjectM66578b19, "certificateSha256").equals(C12055c.m66269f(jsonObjectM66578b18, "certificateSha256"))) {
                                    String strM66269f3 = C12055c.m66269f(asJsonObject2, "nativeMode");
                                    if (("business_only".equals(strM66269f3) && !C12055c.m66266b(jsonObject, "businessOnlyIndependent")) || (("native_required".equals(strM66269f3) && !C12055c.m66266b(jsonObject, "nativeRequiredIndependent")) || (!"business_only".equals(strM66269f3) && !"native_required".equals(strM66269f3)))) {
                                        throw m66574a();
                                    }
                                    JsonObject jsonObjectM66289c = ((C12061i) c12140m.f69161a).f68977a.m66289c();
                                    jsonObjectM66289c.addProperty("retirementMode", C12055c.m66269f(jsonObjectM66578b6, "retirementMode"));
                                    JsonObject jsonObjectDeepCopy2 = asJsonObject2.deepCopy();
                                    jsonObjectDeepCopy2.remove("issuedAtMs");
                                    jsonObjectDeepCopy2.remove("expiresAtMs");
                                    jsonObjectM66289c.add("expected", jsonObjectDeepCopy2);
                                    C12055c c12055c4 = ((C12061i) c12140m.f69161a).f68977a;
                                    Context context3 = c12055c4.f68919f;
                                    if (context3 == null) {
                                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                                        return null;
                                    }
                                    WaEnvironment waEnvironment2 = c12055c4.f68914a;
                                    String strM66538d2 = new C12103i(context3, waEnvironment2, true).m66538d(accountSlotM66263a3.slotId);
                                    if (strM66538d2.isEmpty()) {
                                        C0315s1.m1252a(WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE, "target signing key unavailable");
                                        return null;
                                    }
                                    JsonObject asJsonObject3 = JsonParser.parseString(NativeWaPoc.nativeVerifyIndependentAdmission(jsonObject18.toString(), waEnvironment2.origin(), jsonObjectM66289c.toString(), strM66538d2)).getAsJsonObject();
                                    if (!asJsonObject3.has("ok") || !asJsonObject3.get("ok").getAsBoolean() || !asJsonObject3.has("verified") || !asJsonObject3.get("verified").getAsBoolean()) {
                                        C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_INDEPENDENT_AUTHORIZATION_ADMISSION_REJECTED");
                                        return null;
                                    }
                                    if (!C12055c.m66266b(asJsonObject3, "verified") || !strM66269f.equals(C12055c.m66269f(asJsonObject3, "operationId")) || !asJsonObject2.equals(asJsonObject3.get("payload")) || !C12055c.m66269f(asJsonObject3, "admissionSha256").matches("[0-9a-f]{64}")) {
                                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                                        return null;
                                    }
                                    JsonObject jsonObjectDeepCopy3 = m66578b(jsonObjectM66276a8, "businessAuthorization").deepCopy();
                                    m66578b(jsonObjectM66578b6, "prepared").deepCopy();
                                    return new C12139l(jsonObjectDeepCopy3, accountSlot, waExitIntent.requestId, str, jsonObject17, C12055c.m66269f(asJsonObject3, "admissionSha256"), C12055c.m66269f(asJsonObject2, "resetId"));
                                }
                            } catch (GeneralSecurityException e10) {
                                C3007c0.m13286a(e10);
                                return null;
                            }
                        }
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                        return null;
                    } catch (RuntimeException unused3) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                        return null;
                    }
                }
            }
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        } catch (RuntimeException unused4) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66583a(JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent) {
        JsonObject jsonObjectM66578b = m66578b(jsonObject2, "currentRetirementContext");
        if (accountSlot.equals(C12055c.m66263a(jsonObjectM66578b)) && this.f69166f.equals(C12055c.m66269f(jsonObjectM66578b, "client_device_id")) && waExitIntent.requestId.equals(C12055c.m66269f(m66578b(jsonObjectM66578b, C11902a.f67838w), "idempotencyKey")) && C12055c.m66269f(m66578b(jsonObject, "data"), "retirementMode").equals(C12055c.m66269f(jsonObjectM66578b, "purpose"))) {
            m66579c(jsonObject2, "retirementContextSequence");
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty("contextId", C12055c.m66269f(jsonObjectM66578b, "id"));
            C12055c c12055c = ((C12061i) this.f69161a).f68977a;
            c12055c.getClass();
            String strM66269f = C12055c.m66269f(jsonObjectM66578b, "purpose");
            if (!"logout".equals(strM66269f) && !"handover".equals(strM66269f)) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                return;
            }
            c12055c.m66280a(jsonObjectM66578b, accountSlot, strM66269f, true);
            jsonObject4.add("proof", c12055c.f68916c.m66260a(accountSlot, null, jsonObjectM66578b));
            C12072K c12072k = this.f69162b;
            String strM66269f2 = C12055c.m66269f(jsonObject, "operationId");
            long jM66443a = C12072K.m66443a(jsonObject, "revision");
            synchronized (c12072k) {
                c12072k.m66452a(strM66269f2, jM66443a, true, jsonObject2.getAsJsonObject("currentRetirementContext"), jsonObject2, jsonObject4, C12072K.m66446b(jsonObject2, "retirementContextSequence"), jsonObject3);
            }
            return;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66581a(String str, String str2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("operationId", str);
        jsonObject.addProperty("operation", "authorize");
        jsonObject.addProperty("environment", this.f69163c == WaEnvironment.PRODUCTION ? "production" : "test");
        jsonObject.addProperty("appId", this.f69164d);
        jsonObject.addProperty("mac", this.f69165e);
        jsonObject.addProperty("channel", str2);
        jsonObject.addProperty("client_device_id", this.f69166f);
        jsonObject.addProperty("sdkVersion", WhatsAppSdk.version());
        return jsonObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m66576a(JsonObject jsonObject, String str) {
        if (str.equals(C12055c.m66269f(jsonObject, "operationId"))) {
            return;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66584a(JsonObject jsonObject) {
        JsonObject jsonObjectM66289c = ((C12061i) this.f69161a).f68977a.m66289c();
        return C12055c.m66268d(jsonObject, "expiresAt") > 0 && C12055c.m66268d(jsonObject, "expiresAt") <= C12055c.m66268d(jsonObjectM66289c, "serverTimeMs") + Math.max(0L, C12125t.m66562a() - C12055c.m66268d(jsonObjectM66289c, "sampledAtElapsedMs"));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m66577a(String str, String str2, String str3) {
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66580a(int i10, JsonObject jsonObject, JsonObject jsonObject2) {
        String str;
        JsonObject jsonObjectM66451a = this.f69162b.m66451a(C12055c.m66269f(jsonObject, "operationId"), C12072K.m66443a(jsonObject, "revision"), i10, jsonObject2);
        if (i10 != C12072K.m66445b(jsonObject)) {
            String strM66269f = C12055c.m66269f(jsonObject, "operationId");
            switch (AbstractC12119q.m66555a(i10)) {
                case 0:
                    str = "operation_started";
                    break;
                case 1:
                    str = "context_requested";
                    break;
                case 2:
                    str = "native_stop";
                    break;
                case 3:
                    str = "retirement_submitted";
                    break;
                case 4:
                    str = "retirement_recovered";
                    break;
                case 5:
                    str = "claim_prepared";
                    break;
                case 6:
                    str = "claim_submitted";
                    break;
                case 7:
                    str = "business_authorized";
                    break;
                default:
                    str = "operation_finished";
                    break;
            }
            try {
                this.f69168h.mo1243a(strM66269f, str, (i10 == 4 || i10 == 7) ? "started" : "succeeded");
            } catch (RuntimeException unused) {
            }
        }
        return jsonObjectM66451a;
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66574a() {
        return new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_UNAVAILABLE", true, 3000L, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m66575a(JsonObject jsonObject, JsonObject jsonObject2) {
        if (!"business_committed".equals(C12055c.m66269f(jsonObject2, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || C12055c.m66266b(jsonObject2, "receiptOnly")) {
            throw m66574a();
        }
        JsonObject jsonObjectM66578b = m66578b(m66578b(jsonObject, "claimContextResponse"), C11869f.f67397X);
        JsonObject jsonObjectM66578b2 = m66578b(jsonObject2, "businessAuthorization");
        String[] strArr = {"appId", "deviceMac", "sn", "accountSlot", "accountEpoch", "installationGeneration", "client_device_id"};
        for (int i10 = 0; i10 < 7; i10++) {
            String str = strArr[i10];
            if (!C12055c.m66269f(jsonObjectM66578b, str).equals(C12055c.m66269f(jsonObjectM66578b2, str))) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                return;
            }
        }
        if (C12055c.m66266b(jsonObjectM66578b2, "requiresPlatformPermit") && C12055c.m66268d(jsonObjectM66578b2, "accountLifecycleVersion") == 2 && !jsonObjectM66578b2.has("claimCode")) {
            m66578b(jsonObject2, "independentAdmission");
        } else {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
        }
    }
}
