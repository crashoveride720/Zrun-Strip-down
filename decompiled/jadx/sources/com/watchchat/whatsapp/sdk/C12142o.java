package com.watchchat.whatsapp.sdk;

import com.baidu.location.LocationConst;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12072K;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12101h;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12125t;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C12142o {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12138k f69186a;

    /* JADX INFO: renamed from: b */
    public final C12072K f69187b;

    /* JADX INFO: renamed from: c */
    public final JsonObject f69188c;

    /* JADX INFO: renamed from: d */
    public final JsonObject f69189d;

    /* JADX INFO: renamed from: e */
    public final JsonObject f69190e;

    /* JADX INFO: renamed from: f */
    public final WaTypes.AccountSlot f69191f;

    /* JADX INFO: renamed from: g */
    public final JsonObject f69192g;

    public C12142o(C12061i c12061i, C12072K c12072k, JsonObject jsonObject, JsonObject jsonObject2) {
        this.f69186a = c12061i;
        this.f69187b = c12072k;
        this.f69188c = jsonObject;
        this.f69192g = jsonObject2;
        JsonObject jsonObjectM66578b = C12140m.m66578b(c12072k.m66450a(), "data");
        JsonObject jsonObjectDeepCopy = C12140m.m66578b(C12140m.m66578b(jsonObjectM66578b, "claimContextResponse"), C11869f.f67397X).deepCopy();
        this.f69189d = jsonObjectDeepCopy;
        this.f69190e = C12140m.m66578b(C12140m.m66578b(jsonObjectM66578b, "commitRequest"), "proof").deepCopy();
        this.f69191f = C12055c.m66263a(jsonObjectDeepCopy);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m66595b(JsonObject jsonObject) {
        return "business_committed".equals(C12055c.m66269f(jsonObject, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) && C12055c.m66266b(jsonObject, "resultAvailable") && !C12055c.m66266b(jsonObject, "receiptOnly") && jsonObject.has("businessAuthorization") && jsonObject.has("independentAdmission");
    }

    /* JADX INFO: renamed from: e */
    public static JsonObject m66596e(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        String[] strArr = {LocationConst.HDYawConst.KEY_HD_YAW_STATE, "claimSubmissionState", "credentialRecoverySubmissionState", "recoveryRequestId", "credentialRecoverySequence", "currentCredentialRecoverySequence", "credentialState"};
        for (int i10 = 0; i10 < 7; i10++) {
            String str = strArr[i10];
            if (jsonObject.has(str)) {
                jsonObject2.add(str, jsonObject.get(str).deepCopy());
            }
        }
        jsonObject2.addProperty("resultSHA256", C12101h.m66521a(jsonObject.toString()));
        return jsonObject2;
    }

    /* JADX INFO: renamed from: a */
    public final void m66597a(JsonObject jsonObject, JsonObject jsonObject2, String str, String str2, JsonObject jsonObject3) {
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.add(str2, jsonObject3.deepCopy());
        C12072K c12072k = this.f69187b;
        String strM66269f = C12055c.m66269f(jsonObject, "operationId");
        long jM66443a = C12072K.m66443a(jsonObject, "revision");
        String strM66269f2 = C12055c.m66269f(jsonObject2, "requestId");
        synchronized (c12072k) {
            try {
                JsonObject jsonObjectM66450a = c12072k.m66450a();
                if (jsonObjectM66450a == null || !strM66269f.equals(C12072K.m66446b(jsonObjectM66450a, "operationId")) || C12072K.m66443a(jsonObjectM66450a, "revision") != jM66443a || jM66443a == Long.MAX_VALUE || C12072K.m66445b(jsonObjectM66450a) != 8 || !C12072K.m66449d(strM66269f2)) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                }
                JsonObject jsonObjectDeepCopy = c12072k.f69043f.deepCopy();
                JsonObject asJsonObject = jsonObjectDeepCopy.getAsJsonObject("active");
                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("data");
                if (!asJsonObject2.has("credentialRecoveries")) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                }
                JsonObject asJsonObject3 = null;
                for (JsonElement jsonElement : asJsonObject2.getAsJsonArray("credentialRecoveries")) {
                    if (strM66269f2.equals(C12072K.m66446b(jsonElement.getAsJsonObject(), "requestId"))) {
                        asJsonObject3 = jsonElement.getAsJsonObject();
                    }
                }
                if (asJsonObject3 == null) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                }
                String strM66446b = C12072K.m66446b(asJsonObject3, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
                if ((!"ALLOCATED".equals(strM66446b) || !"CONTEXT".equals(str)) && ((!"CONTEXT".equals(strM66446b) || !"SUBMITTED".equals(str)) && (!"SUBMITTED".equals(strM66446b) || !Arrays.asList("COMMITTED", "EXPIRED_UNCOMMITTED", "SUPERSEDED_UNCOMMITTED").contains(str)))) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                }
                for (Map.Entry<String, JsonElement> entry : jsonObject4.entrySet()) {
                    if (asJsonObject3.has(entry.getKey()) && !asJsonObject3.get(entry.getKey()).equals(entry.getValue())) {
                        throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                    }
                    asJsonObject3.add(entry.getKey(), entry.getValue().deepCopy());
                }
                asJsonObject3.addProperty(LocationConst.HDYawConst.KEY_HD_YAW_STATE, str);
                asJsonObject.addProperty("revision", Long.valueOf(jM66443a + 1));
                c12072k.m66454a(jsonObjectDeepCopy);
                asJsonObject.deepCopy();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final JsonObject m66599c(JsonObject jsonObject) {
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        JsonObject jsonObjectM66578b;
        JsonObject jsonObjectM66276a;
        JsonObject jsonObjectM66578b2;
        JsonObject jsonObjectM66578b3;
        JsonObject jsonObjectM66578b4;
        JsonObject jsonObjectM66276a2 = jsonObject;
        JsonObject jsonObjectM66590a = m66590a(this.f69189d, this.f69190e, "0");
        for (int i10 = 0; i10 < 24; i10++) {
            JsonObject jsonObjectM66450a = this.f69187b.m66450a();
            String strM66269f = C12055c.m66269f(jsonObjectM66450a, "operationId");
            m66593a(jsonObjectM66276a2, strM66269f);
            if ("obsolete".equals(C12055c.m66269f(jsonObjectM66276a2, "credentialState")) || (jsonObjectM66276a2.has("targetGenerationCurrent") && !C12055c.m66266b(jsonObjectM66276a2, "targetGenerationCurrent"))) {
                C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_INDEPENDENT_AUTHORIZATION_OBSOLETE");
                return null;
            }
            JsonObject jsonObjectM66578b5 = C12140m.m66578b(jsonObjectM66450a, "data");
            if (jsonObjectM66578b5.has("credentialRecoveries")) {
                Iterator<JsonElement> it = jsonObjectM66578b5.getAsJsonArray("credentialRecoveries").iterator();
                JsonObject jsonObject4 = null;
                while (it.hasNext()) {
                    JsonObject asJsonObject = it.next().getAsJsonObject();
                    String strM66269f2 = C12055c.m66269f(asJsonObject, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
                    if (!"COMMITTED".equals(strM66269f2) && !"EXPIRED_UNCOMMITTED".equals(strM66269f2) && !"SUPERSEDED_UNCOMMITTED".equals(strM66269f2)) {
                        if (jsonObject4 != null) {
                            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                            return null;
                        }
                        jsonObject4 = asJsonObject;
                    }
                }
                jsonObject2 = jsonObject4;
            } else {
                jsonObject2 = null;
            }
            if (jsonObject2 == null) {
                JsonObject jsonObjectM66578b6 = C12140m.m66578b(jsonObjectM66450a, "data");
                if (jsonObjectM66578b6.has("credentialRecoveries")) {
                    Iterator<JsonElement> it2 = jsonObjectM66578b6.getAsJsonArray("credentialRecoveries").iterator();
                    jsonObject3 = null;
                    while (it2.hasNext()) {
                        JsonObject asJsonObject2 = it2.next().getAsJsonObject();
                        if ("COMMITTED".equals(C12055c.m66269f(asJsonObject2, LocationConst.HDYawConst.KEY_HD_YAW_STATE))) {
                            JsonObject jsonObjectM66578b7 = C12140m.m66578b(asJsonObject2, "allocationResponse");
                            JsonObject jsonObjectM66590a2 = m66590a(C12140m.m66578b(jsonObjectM66578b7, C11869f.f67397X), C12140m.m66578b(C12140m.m66578b(asJsonObject2, "commitRequest"), "proof"), C12055c.m66269f(jsonObjectM66578b7, "credentialRecoverySequence"));
                            if (jsonObject3 == null || m66591a(C12055c.m66269f(jsonObjectM66590a2, "sequence")).compareTo(m66591a(C12055c.m66269f(jsonObject3, "sequence"))) > 0) {
                                jsonObject3 = jsonObjectM66590a2;
                            }
                        }
                    }
                } else {
                    jsonObject3 = null;
                }
                for (Map.Entry<String, JsonElement> entry : jsonObjectM66578b6.entrySet()) {
                    if (entry.getKey().startsWith("credentialReference_")) {
                        JsonObject asJsonObject3 = entry.getValue().getAsJsonObject();
                        if (jsonObject3 == null || m66591a(C12055c.m66269f(asJsonObject3, "sequence")).compareTo(m66591a(C12055c.m66269f(jsonObject3, "sequence"))) > 0) {
                            jsonObject3 = asJsonObject3;
                        }
                    }
                }
                if (jsonObject3 == null || m66591a(C12055c.m66269f(jsonObject3, "sequence")).compareTo(m66591a(C12055c.m66269f(jsonObjectM66590a, "sequence"))) <= 0) {
                    if (m66595b(jsonObjectM66276a2)) {
                        return jsonObjectM66276a2;
                    }
                    if (jsonObjectM66276a2.has("currentCredentialContext")) {
                        JsonObject jsonObjectM66578b8 = C12140m.m66578b(jsonObjectM66276a2, "currentCredentialContext");
                        m66601f(jsonObjectM66578b8);
                        String strM66594b = m66594b(jsonObjectM66276a2, jsonObjectM66276a2.has("currentCredentialRecoverySequence") ? "currentCredentialRecoverySequence" : "credentialRecoverySequence");
                        BigInteger bigIntegerM66591a = m66591a(strM66594b);
                        BigInteger bigIntegerM66591a2 = m66591a(C12055c.m66269f(jsonObjectM66590a, "sequence"));
                        if (bigIntegerM66591a.compareTo(bigIntegerM66591a2) < 0) {
                            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                            return null;
                        }
                        if (C12055c.m66269f(jsonObjectM66578b8, "id").equals(C12055c.m66269f(C12140m.m66578b(jsonObjectM66590a, C11869f.f67397X), "id"))) {
                            if (bigIntegerM66591a.compareTo(bigIntegerM66591a2) != 0) {
                                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                                return null;
                            }
                            if (C12055c.m66266b(jsonObjectM66276a2, "contextSuperseded")) {
                                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                                return null;
                            }
                        } else {
                            if (bigIntegerM66591a.compareTo(bigIntegerM66591a2) <= 0) {
                                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                                return null;
                            }
                            String str = "credentialReference_" + C12055c.m66269f(jsonObjectM66578b8, "id");
                            JsonObject jsonObjectM66578b9 = C12140m.m66578b(jsonObjectM66450a, "data");
                            if (jsonObjectM66578b9.has(str)) {
                                jsonObjectM66578b = C12140m.m66578b(jsonObjectM66578b9, str);
                            } else {
                                JsonObject jsonObjectM66590a3 = m66590a(jsonObjectM66578b8, m66600d(jsonObjectM66578b8), strM66594b);
                                JsonObject jsonObject5 = new JsonObject();
                                jsonObject5.add(str, jsonObjectM66590a3);
                                this.f69187b.m66451a(strM66269f, C12072K.m66443a(jsonObjectM66450a, "revision"), 8, jsonObject5);
                                jsonObjectM66578b = jsonObjectM66590a3;
                            }
                            InterfaceC12138k interfaceC12138k = this.f69186a;
                            String strM66269f3 = C12055c.m66269f(jsonObjectM66578b8, "id");
                            JsonObject jsonObjectM66578b10 = C12140m.m66578b(jsonObjectM66578b, "proof");
                            JsonObject jsonObject6 = new JsonObject();
                            jsonObject6.addProperty("operationId", strM66269f);
                            jsonObject6.addProperty("contextId", strM66269f3);
                            jsonObject6.add("proof", jsonObjectM66578b10.deepCopy());
                            jsonObjectM66276a = ((C12061i) interfaceC12138k).f68977a.m66276a("results", jsonObject6, (String) null);
                            jsonObjectM66590a = jsonObjectM66578b;
                            jsonObjectM66276a2 = jsonObjectM66276a;
                        }
                    }
                    if (!C12055c.m66266b(jsonObjectM66276a2, "credentialRecoveryRequired") || !C12055c.m66266b(jsonObjectM66276a2, "targetGenerationCurrent")) {
                        throw C12140m.m66574a();
                    }
                    JsonObject jsonObjectDeepCopy = this.f69192g.deepCopy();
                    jsonObjectDeepCopy.addProperty("phase", "credential-recovery");
                    jsonObjectDeepCopy.addProperty("recoveryRequestId", UUID.randomUUID().toString());
                    jsonObjectDeepCopy.addProperty("parentContextId", C12055c.m66269f(C12140m.m66578b(jsonObjectM66590a, C11869f.f67397X), "id"));
                    jsonObjectDeepCopy.add("parentProof", C12140m.m66578b(jsonObjectM66590a, "proof").deepCopy());
                    C12072K c12072k = this.f69187b;
                    long jM66443a = C12072K.m66443a(jsonObjectM66450a, "revision");
                    synchronized (c12072k) {
                        JsonObject jsonObjectM66450a2 = c12072k.m66450a();
                        if (jsonObjectM66450a2 == null || !strM66269f.equals(C12072K.m66446b(jsonObjectM66450a2, "operationId")) || C12072K.m66443a(jsonObjectM66450a2, "revision") != jM66443a || jM66443a == Long.MAX_VALUE || C12072K.m66445b(jsonObjectM66450a2) != 8 || !strM66269f.equals(C12072K.m66446b(jsonObjectDeepCopy, "operationId")) || !"credential-recovery".equals(C12072K.m66446b(jsonObjectDeepCopy, "phase")) || !C12072K.m66449d(C12072K.m66446b(jsonObjectDeepCopy, "recoveryRequestId")) || !strM66269f.equals(C12072K.m66446b(jsonObjectM66276a2, "operationId")) || !"business_committed".equals(C12072K.m66446b(jsonObjectM66276a2, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || !"committed".equals(C12072K.m66446b(jsonObjectM66276a2, "claimSubmissionState"))) {
                            throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                        }
                        JsonObject jsonObjectDeepCopy2 = c12072k.f69043f.deepCopy();
                        JsonObject asJsonObject4 = jsonObjectDeepCopy2.getAsJsonObject("active");
                        JsonObject asJsonObject5 = asJsonObject4.getAsJsonObject("data");
                        JsonArray asJsonArray = asJsonObject5.has("credentialRecoveries") ? asJsonObject5.getAsJsonArray("credentialRecoveries") : new JsonArray();
                        Iterator<JsonElement> it3 = asJsonArray.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                if (asJsonArray.size() >= 32) {
                                    throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_HISTORY_LIMIT");
                                }
                                JsonObject jsonObject7 = new JsonObject();
                                jsonObject7.addProperty("requestId", C12072K.m66446b(jsonObjectDeepCopy, "recoveryRequestId"));
                                jsonObject7.addProperty(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "ALLOCATED");
                                jsonObject7.add("allocation", jsonObjectDeepCopy.deepCopy());
                                jsonObject7.add("allocationDecision", jsonObjectM66276a2.deepCopy());
                                asJsonArray.add(jsonObject7);
                                asJsonObject5.add("credentialRecoveries", asJsonArray);
                                asJsonObject4.addProperty("revision", Long.valueOf(jM66443a + 1));
                                c12072k.m66454a(jsonObjectDeepCopy2);
                                asJsonObject4.deepCopy();
                                break;
                            }
                            String strM66446b = C12072K.m66446b(it3.next().getAsJsonObject(), LocationConst.HDYawConst.KEY_HD_YAW_STATE);
                            if (!"COMMITTED".equals(strM66446b) && !"EXPIRED_UNCOMMITTED".equals(strM66446b) && !"SUPERSEDED_UNCOMMITTED".equals(strM66446b)) {
                                break;
                            }
                        }
                    }
                } else {
                    InterfaceC12138k interfaceC12138k2 = this.f69186a;
                    String strM66269f4 = C12055c.m66269f(C12140m.m66578b(jsonObject3, C11869f.f67397X), "id");
                    JsonObject jsonObjectM66578b11 = C12140m.m66578b(jsonObject3, "proof");
                    JsonObject jsonObject8 = new JsonObject();
                    jsonObject8.addProperty("operationId", strM66269f);
                    jsonObject8.addProperty("contextId", strM66269f4);
                    jsonObject8.add("proof", jsonObjectM66578b11.deepCopy());
                    jsonObjectM66276a2 = ((C12061i) interfaceC12138k2).f68977a.m66276a("results", jsonObject8, (String) null);
                    jsonObjectM66590a = jsonObject3;
                }
            } else {
                String strM66269f5 = C12055c.m66269f(jsonObject2, "requestId");
                String strM66269f6 = C12055c.m66269f(jsonObject2, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
                if ("ALLOCATED".equals(strM66269f6)) {
                    JsonObject jsonObjectM66276a3 = ((C12061i) this.f69186a).f68977a.m66276a("contexts", C12140m.m66578b(jsonObject2, "allocation"), (String) null);
                    m66593a(jsonObjectM66276a3, strM66269f);
                    if (!"credential_recovery_context_ready".equals(C12055c.m66269f(jsonObjectM66276a3, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || !strM66269f5.equals(C12055c.m66269f(jsonObjectM66276a3, "recoveryRequestId")) || !"committed".equals(C12055c.m66269f(jsonObjectM66276a3, "claimSubmissionState"))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                        return null;
                    }
                    m66601f(C12140m.m66578b(jsonObjectM66276a3, C11869f.f67397X));
                    if (m66591a(m66594b(jsonObjectM66276a3, "credentialRecoverySequence")).signum() <= 0) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                        return null;
                    }
                    if (!C12055c.m66269f(C12140m.m66578b(C12140m.m66578b(jsonObjectM66450a, "data"), "claimContextResponse"), "capabilityDigest").equals(C12055c.m66269f(jsonObjectM66276a3, "capabilityDigest")) || !C12055c.m66269f(this.f69188c, "admissionManifestSHA256").equals(C12055c.m66269f(jsonObjectM66276a3, "admissionManifestSHA256"))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                        return null;
                    }
                    m66597a(jsonObjectM66450a, jsonObject2, "CONTEXT", "allocationResponse", jsonObjectM66276a3);
                } else if ("CONTEXT".equals(strM66269f6)) {
                    JsonObject jsonObjectM66578b12 = C12140m.m66578b(C12140m.m66578b(jsonObject2, "allocationResponse"), C11869f.f67397X);
                    JsonObject jsonObjectM66600d = m66600d(jsonObjectM66578b12);
                    JsonObject jsonObject9 = new JsonObject();
                    jsonObject9.addProperty("operationId", strM66269f);
                    jsonObject9.addProperty("recoveryRequestId", strM66269f5);
                    jsonObject9.addProperty("contextId", C12055c.m66269f(jsonObjectM66578b12, "id"));
                    jsonObject9.add("proof", jsonObjectM66600d);
                    m66597a(jsonObjectM66450a, jsonObject2, "SUBMITTED", "commitRequest", jsonObject9);
                } else {
                    if (!"SUBMITTED".equals(strM66269f6)) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                        return null;
                    }
                    JsonObject jsonObjectM66578b13 = C12140m.m66578b(jsonObject2, "commitRequest");
                    InterfaceC12138k interfaceC12138k3 = this.f69186a;
                    String strM66269f7 = C12055c.m66269f(jsonObjectM66578b13, "contextId");
                    JsonObject jsonObjectM66578b14 = C12140m.m66578b(jsonObjectM66578b13, "proof");
                    JsonObject jsonObject10 = new JsonObject();
                    jsonObject10.addProperty("operationId", strM66269f);
                    jsonObject10.addProperty("contextId", strM66269f7);
                    jsonObject10.add("proof", jsonObjectM66578b14.deepCopy());
                    JsonObject jsonObjectM66276a4 = ((C12061i) interfaceC12138k3).f68977a.m66276a("results", jsonObject10, (String) null);
                    m66593a(jsonObjectM66276a4, strM66269f);
                    if ("committed".equals(C12055c.m66269f(jsonObjectM66276a4, "credentialRecoverySubmissionState"))) {
                        m66592a(jsonObject2, jsonObjectM66276a4);
                        m66597a(jsonObjectM66450a, jsonObject2, "COMMITTED", "completion", m66596e(jsonObjectM66276a4));
                        jsonObjectM66578b4 = C12140m.m66578b(C12140m.m66578b(jsonObject2, "allocationResponse"), C11869f.f67397X);
                        jsonObjectM66578b2 = C12140m.m66578b(jsonObjectM66578b13, "proof");
                        jsonObjectM66578b3 = C12140m.m66578b(jsonObject2, "allocationResponse");
                    } else {
                        if (!"not_committed".equals(C12055c.m66269f(jsonObjectM66276a4, "credentialRecoverySubmissionState"))) {
                            throw C12140m.m66574a();
                        }
                        JsonObject jsonObjectM66578b15 = C12140m.m66578b(C12140m.m66578b(jsonObject2, "allocationResponse"), C11869f.f67397X);
                        boolean z10 = jsonObjectM66276a4.has("currentCredentialContext") && !C12055c.m66269f(C12140m.m66578b(jsonObject2, "allocation"), "parentContextId").equals(C12055c.m66269f(C12140m.m66578b(jsonObjectM66276a4, "currentCredentialContext"), "id"));
                        if (z10 && C12055c.m66269f(jsonObjectM66578b15, "id").equals(C12055c.m66269f(C12140m.m66578b(jsonObjectM66276a4, "currentCredentialContext"), "id"))) {
                            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                            return null;
                        }
                        if (m66598a(jsonObjectM66578b15) || z10) {
                            m66597a(jsonObjectM66450a, jsonObject2, m66598a(jsonObjectM66578b15) ? "EXPIRED_UNCOMMITTED" : "SUPERSEDED_UNCOMMITTED", "notCommittedDecision", jsonObjectM66276a4);
                            jsonObjectM66578b = m66590a(this.f69189d, this.f69190e, "0");
                            InterfaceC12138k interfaceC12138k4 = this.f69186a;
                            String strM66269f8 = C12055c.m66269f(this.f69189d, "id");
                            JsonObject jsonObject11 = this.f69190e;
                            JsonObject jsonObject12 = new JsonObject();
                            jsonObject12.addProperty("operationId", strM66269f);
                            jsonObject12.addProperty("contextId", strM66269f8);
                            jsonObject12.add("proof", jsonObject11.deepCopy());
                            jsonObjectM66276a = ((C12061i) interfaceC12138k4).f68977a.m66276a("results", jsonObject12, (String) null);
                            jsonObjectM66590a = jsonObjectM66578b;
                            jsonObjectM66276a2 = jsonObjectM66276a;
                        } else {
                            jsonObjectM66276a4 = ((C12061i) this.f69186a).f68977a.m66276a("credential-recoveries", jsonObjectM66578b13, (String) null);
                            m66593a(jsonObjectM66276a4, strM66269f);
                            if (!"committed".equals(C12055c.m66269f(jsonObjectM66276a4, "credentialRecoverySubmissionState"))) {
                                throw C12140m.m66574a();
                            }
                            m66592a(jsonObject2, jsonObjectM66276a4);
                            m66597a(jsonObjectM66450a, jsonObject2, "COMMITTED", "completion", m66596e(jsonObjectM66276a4));
                            jsonObjectM66578b2 = C12140m.m66578b(jsonObjectM66578b13, "proof");
                            jsonObjectM66578b3 = C12140m.m66578b(jsonObject2, "allocationResponse");
                            jsonObjectM66578b4 = jsonObjectM66578b15;
                        }
                    }
                    jsonObjectM66276a2 = jsonObjectM66276a4;
                    jsonObjectM66590a = m66590a(jsonObjectM66578b4, jsonObjectM66578b2, C12055c.m66269f(jsonObjectM66578b3, "credentialRecoverySequence"));
                }
            }
            try {
            } catch (Throwable th2) {
                throw th2;
            }
        }
        throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_CREDENTIAL_RECOVERY_PENDING", true, 3000L, null);
    }

    /* JADX INFO: renamed from: d */
    public final JsonObject m66600d(JsonObject jsonObject) {
        InterfaceC12138k interfaceC12138k = this.f69186a;
        WaTypes.AccountSlot accountSlot = this.f69191f;
        C12055c c12055c = ((C12061i) interfaceC12138k).f68977a;
        c12055c.m66280a(jsonObject, accountSlot, "claim", true);
        JsonObject jsonObjectM66260a = c12055c.f68916c.m66260a(accountSlot, null, jsonObject);
        if (C12055c.m66269f(this.f69190e, "publicKey").equals(C12055c.m66269f(jsonObjectM66260a, "publicKey")) && C12055c.m66269f(this.f69190e, "certificateSha256").equals(C12055c.m66269f(jsonObjectM66260a, "certificateSha256"))) {
            return jsonObjectM66260a;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m66601f(JsonObject jsonObject) {
        if (!this.f69191f.equals(C12055c.m66263a(jsonObject))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return;
        }
        String[] strArr = {"environment", "appId", "deviceMac", "sn", "client_device_id", "accountSlot", "accountEpoch", "installationGeneration", "purpose"};
        for (int i10 = 0; i10 < 9; i10++) {
            String str = strArr[i10];
            if (!C12055c.m66269f(this.f69189d, str).equals(C12055c.m66269f(jsonObject, str))) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                return;
            }
        }
        if (C12055c.m66269f(jsonObject, "id").matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}")) {
            return;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
    }

    /* JADX INFO: renamed from: b */
    public static String m66594b(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null || !jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        String asString = jsonElement.getAsString();
        m66591a(asString);
        return asString;
    }

    /* JADX INFO: renamed from: a */
    public static void m66593a(JsonObject jsonObject, String str) {
        if (str.equals(C12055c.m66269f(jsonObject, "operationId"))) {
            if (!"obsolete".equals(C12055c.m66269f(jsonObject, "credentialState")) && (!jsonObject.has("targetGenerationCurrent") || C12055c.m66266b(jsonObject, "targetGenerationCurrent"))) {
                if ("authorization_unavailable".equals(C12055c.m66269f(jsonObject, "credentialState"))) {
                    C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_INDEPENDENT_AUTHORIZATION_DENIED");
                    return;
                } else {
                    if (!"business_committed".equals(C12055c.m66269f(jsonObject, LocationConst.HDYawConst.KEY_HD_YAW_STATE)) || m66595b(jsonObject) || "committed".equals(C12055c.m66269f(jsonObject, "claimSubmissionState"))) {
                        return;
                    }
                    C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                    return;
                }
            }
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_INDEPENDENT_AUTHORIZATION_OBSOLETE");
            return;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66598a(JsonObject jsonObject) {
        JsonObject jsonObjectM66289c = ((C12061i) this.f69186a).f68977a.m66289c();
        return C12055c.m66268d(jsonObject, "expiresAt") <= C12055c.m66268d(jsonObjectM66289c, "serverTimeMs") + Math.max(0L, C12125t.m66562a() - C12055c.m66268d(jsonObjectM66289c, "sampledAtElapsedMs"));
    }

    /* JADX INFO: renamed from: a */
    public static JsonObject m66590a(JsonObject jsonObject, JsonObject jsonObject2, String str) {
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add(C11869f.f67397X, jsonObject.deepCopy());
        jsonObject3.add("proof", jsonObject2.deepCopy());
        jsonObject3.addProperty("sequence", str);
        return jsonObject3;
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m66591a(String str) {
        return "0".equals(str) ? BigInteger.ZERO : C12072K.m66444a(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m66592a(JsonObject jsonObject, JsonObject jsonObject2) {
        if (C12055c.m66269f(jsonObject, "requestId").equals(C12055c.m66269f(jsonObject2, "recoveryRequestId"))) {
            if (C12055c.m66269f(C12140m.m66578b(jsonObject, "allocationResponse"), "credentialRecoverySequence").equals(m66594b(jsonObject2, "credentialRecoverySequence"))) {
                return;
            }
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
    }
}
