package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.K */
/* JADX INFO: loaded from: classes5.dex */
public final class C12072K {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12071J f69038a;

    /* JADX INFO: renamed from: b */
    public final String f69039b;

    /* JADX INFO: renamed from: c */
    public final String f69040c;

    /* JADX INFO: renamed from: d */
    public final String f69041d;

    /* JADX INFO: renamed from: e */
    public final String f69042e;

    /* JADX INFO: renamed from: f */
    public JsonObject f69043f;

    /* JADX INFO: renamed from: g */
    public JsonObject f69044g;

    public C12072K(C12101h c12101h, String str, String str2, String str3, String str4) {
        this.f69038a = c12101h;
        if (!Arrays.asList("test", "production").contains(str) || str2 == null || str2.isEmpty() || str3 == null || !str3.matches("[0-9A-F]{12}") || !m66449d(str4)) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            throw null;
        }
        this.f69039b = str;
        this.f69040c = str2;
        this.f69041d = str3;
        this.f69042e = str4;
        JsonObject jsonObjectM66523a = c12101h.m66523a();
        if (jsonObjectM66523a == null) {
            JsonObject jsonObject = new JsonObject();
            this.f69043f = jsonObject;
            jsonObject.addProperty("schemaVersion", (Number) 1);
            this.f69043f.addProperty("environment", str);
            this.f69043f.addProperty("appId", str2);
            this.f69043f.addProperty("deviceMac", str3);
            this.f69043f.addProperty("client_device_id", str4);
            this.f69043f.add("coverage", new JsonObject());
        } else {
            m66459c(jsonObjectM66523a);
            this.f69043f = jsonObjectM66523a.deepCopy();
        }
        this.f69044g = jsonObjectM66523a == null ? null : jsonObjectM66523a.deepCopy();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m66449d(String str) {
        return str != null && str.matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}");
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66452a(String str, long j10, boolean z10, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, String str2, JsonObject jsonObject4) {
        JsonObject jsonObjectM66450a = m66450a();
        if (jsonObjectM66450a == null || !str.equals(m66446b(jsonObjectM66450a, "operationId")) || m66443a(jsonObjectM66450a, "revision") != j10 || j10 == Long.MAX_VALUE || !str.equals(m66446b(jsonObject4, "operationId"))) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return null;
        }
        int iM66445b = m66445b(jsonObjectM66450a);
        if (!z10 ? iM66445b == 6 || iM66445b == 7 : AbstractC12119q.m66555a(iM66445b) >= 1 && AbstractC12119q.m66555a(iM66445b) <= 3) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return null;
        }
        boolean z11 = jsonObject4.has("contextSuperseded") && jsonObject4.get("contextSuperseded").isJsonPrimitive() && jsonObject4.get("contextSuperseded").getAsJsonPrimitive().isBoolean() && jsonObject4.get("contextSuperseded").getAsBoolean();
        if (!z11) {
            if (!"not_committed".equals(m66446b(jsonObject4, z10 ? "retirementSubmissionState" : "claimSubmissionState"))) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return null;
            }
        }
        if (z10 && !z11 && (!jsonObject4.has("oldGenerationCurrent") || !jsonObject4.get("oldGenerationCurrent").isJsonPrimitive() || !jsonObject4.get("oldGenerationCurrent").getAsJsonPrimitive().isBoolean() || !jsonObject4.get("oldGenerationCurrent").getAsBoolean())) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return null;
        }
        JsonObject asJsonObject = jsonObjectM66450a.getAsJsonObject("data");
        JsonObject asJsonObject2 = z10 ? asJsonObject.getAsJsonObject("retirementContext") : asJsonObject.getAsJsonObject("claimContextResponse").getAsJsonObject(C11869f.f67397X);
        String str3 = z10 ? "retirementContextSequence" : "claimContextSequence";
        if (m66444a(str2).compareTo(m66444a(m66446b(asJsonObject, str3))) <= 0 || jsonObject == null || m66446b(asJsonObject2, "id").equals(m66446b(jsonObject, "id")) || !m66449d(m66446b(jsonObject, "id"))) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return null;
        }
        String[] strArr = {"appId", "deviceMac", "sn", "accountSlot", "accountEpoch", "installationGeneration", "client_device_id", "purpose", "environment"};
        int i10 = 0;
        while (i10 < 9) {
            String str4 = strArr[i10];
            String[] strArr2 = strArr;
            if (!m66446b(asJsonObject2, str4).equals(m66446b(jsonObject, str4))) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return null;
            }
            i10++;
            strArr = strArr2;
        }
        JsonObject jsonObjectDeepCopy = this.f69043f.deepCopy();
        JsonObject asJsonObject3 = jsonObjectDeepCopy.getAsJsonObject("active");
        JsonObject asJsonObject4 = asJsonObject3.getAsJsonObject("data");
        String str5 = z10 ? "retirementContextHistory" : "claimContextHistory";
        JsonArray asJsonArray = asJsonObject4.has(str5) ? asJsonObject4.getAsJsonArray(str5) : new JsonArray();
        JsonObject jsonObject5 = asJsonObject2;
        if (asJsonArray.size() >= 32) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_HISTORY_LIMIT");
            return null;
        }
        JsonObject jsonObject6 = new JsonObject();
        jsonObject6.add(C11869f.f67397X, jsonObject5.deepCopy());
        jsonObject6.addProperty("sequence", m66446b(asJsonObject, str3));
        jsonObject6.add("readback", jsonObject4.deepCopy());
        String str6 = z10 ? "retirementRequest" : "commitRequest";
        if (asJsonObject.has(str6)) {
            jsonObject6.add("request", asJsonObject.get(str6).deepCopy());
        }
        if (z10 && asJsonObject.has("nativeStopProof")) {
            jsonObject6.add("nativeStopProof", asJsonObject.get("nativeStopProof").deepCopy());
        }
        asJsonArray.add(jsonObject6);
        asJsonObject4.add(str5, asJsonArray);
        asJsonObject4.addProperty(str3, str2);
        if (!z10) {
            asJsonObject4.add("claimContextResponse", jsonObject2.deepCopy());
            asJsonObject4.remove("commitRequest");
        } else {
            if (jsonObject3 == null || !m66446b(jsonObject, "id").equals(m66446b(jsonObject3, "contextId"))) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return null;
            }
            asJsonObject4.add("retirementContext", jsonObject.deepCopy());
            asJsonObject4.add("retirementRequest", jsonObject3.deepCopy());
            asJsonObject4.remove("nativeStopProof");
        }
        asJsonObject3.addProperty("stage", AbstractC12070I.m66442a(z10 ? 2 : 6));
        asJsonObject3.addProperty("revision", Long.valueOf(j10 + 1));
        m66454a(jsonObjectDeepCopy);
        return asJsonObject3.deepCopy();
    }

    /* JADX INFO: renamed from: b */
    public final void m66458b() {
        JsonObject jsonObjectM66523a = ((C12101h) this.f69038a).m66523a();
        JsonObject jsonObject = this.f69044g;
        if (jsonObjectM66523a == null) {
            if (jsonObject == null) {
                return;
            }
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_MISSING");
        } else {
            if (jsonObjectM66523a.equals(jsonObject)) {
                return;
            }
            m66459c(jsonObjectM66523a);
            this.f69043f = jsonObjectM66523a.deepCopy();
            this.f69044g = jsonObjectM66523a.deepCopy();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m66459c(JsonObject jsonObject) {
        if (jsonObject.size() < 6 || m66443a(jsonObject, "schemaVersion") != 1 || !this.f69039b.equals(m66446b(jsonObject, "environment")) || !this.f69040c.equals(m66446b(jsonObject, "appId")) || !this.f69041d.equals(m66446b(jsonObject, "deviceMac")) || !this.f69042e.equals(m66446b(jsonObject, "client_device_id")) || !jsonObject.has("coverage") || !jsonObject.get("coverage").isJsonObject() || jsonObject.getAsJsonObject("coverage").size() > 128) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return;
        }
        HashSet hashSet = new HashSet(Arrays.asList("schemaVersion", "environment", "appId", "deviceMac", "client_device_id", "coverage", "active"));
        Iterator<String> it = jsonObject.keySet().iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return;
            }
        }
        if (jsonObject.has("active")) {
            if (!jsonObject.get("active").isJsonObject()) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return;
            }
            JsonObject asJsonObject = jsonObject.getAsJsonObject("active");
            String[] strArr = {"operationId", "retirementRequestId", "oldSlot", "oldFingerprint", "stage", "revision", "data"};
            if (asJsonObject.size() != 7) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return;
            }
            for (int i10 = 0; i10 < 7; i10++) {
                if (!asJsonObject.has(strArr[i10])) {
                    C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                    return;
                }
            }
            if (!m66449d(m66446b(asJsonObject, "operationId")) || !m66449d(m66446b(asJsonObject, "retirementRequestId")) || !m66448c(m66446b(asJsonObject, "oldSlot")) || !m66447b(m66446b(asJsonObject, "oldFingerprint")) || !asJsonObject.has("data") || !asJsonObject.get("data").isJsonObject() || m66443a(asJsonObject, "revision") < 0 || m66445b(asJsonObject) == 0) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return;
            }
        }
        for (Map.Entry<String, JsonElement> entry : jsonObject.getAsJsonObject("coverage").entrySet()) {
            if (!entry.getValue().isJsonObject()) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return;
            }
            JsonObject asJsonObject2 = entry.getValue().getAsJsonObject();
            String[] strArr2 = {"operationId", "oldSlot", "retirementRequestId", "oldFingerprint", "targetSlot", "admissionSha256", "resetId"};
            if (asJsonObject2.size() != 7) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                return;
            }
            for (int i11 = 0; i11 < 7; i11++) {
                if (!asJsonObject2.has(strArr2[i11])) {
                    C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                    return;
                }
            }
            if (m66449d(m66446b(asJsonObject2, "operationId")) && m66449d(m66446b(asJsonObject2, "retirementRequestId")) && m66449d(m66446b(asJsonObject2, "resetId")) && m66448c(m66446b(asJsonObject2, "oldSlot")) && m66448c(m66446b(asJsonObject2, "targetSlot")) && !m66446b(asJsonObject2, "oldSlot").equals(m66446b(asJsonObject2, "targetSlot")) && m66447b(m66446b(asJsonObject2, "admissionSha256")) && m66447b(m66446b(asJsonObject2, "oldFingerprint"))) {
                if (entry.getKey().equals(m66446b(asJsonObject2, "oldSlot") + WatchConstant.FAT_FS_ROOT + m66446b(asJsonObject2, "retirementRequestId") + WatchConstant.FAT_FS_ROOT + m66446b(asJsonObject2, "oldFingerprint"))) {
                }
            }
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m66447b(String str) {
        return str != null && str.matches("[0-9a-f]{64}");
    }

    /* JADX INFO: renamed from: b */
    public static int m66445b(JsonObject jsonObject) {
        try {
            return AbstractC12070I.m66441a(m66446b(jsonObject, "stage"));
        } catch (RuntimeException unused) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m66446b(JsonObject jsonObject, String str) {
        return (jsonObject.has(str) && jsonObject.get(str).isJsonPrimitive() && jsonObject.get(str).getAsJsonPrimitive().isString()) ? jsonObject.get(str).getAsString() : "";
    }

    /* JADX INFO: renamed from: c */
    public static boolean m66448c(String str) {
        return str != null && str.matches("wa1_[0-9a-f]{64}");
    }

    /* JADX INFO: renamed from: a */
    public final synchronized JsonObject m66451a(String str, long j10, int i10, JsonObject jsonObject) {
        JsonObject asJsonObject;
        try {
            m66458b();
            JsonObject asJsonObject2 = this.f69043f.has("active") ? this.f69043f.getAsJsonObject("active") : null;
            if (asJsonObject2 == null || !str.equals(m66446b(asJsonObject2, "operationId")) || m66443a(asJsonObject2, "revision") != j10) {
                throw new WaException(WaErrorCode.CLOSED, "E_INDEPENDENT_AUTHORIZATION_CHANGED");
            }
            int iM66445b = m66445b(asJsonObject2);
            if (j10 == Long.MAX_VALUE || AbstractC12119q.m66555a(i10) < AbstractC12119q.m66555a(iM66445b) || AbstractC12119q.m66555a(i10) > AbstractC12119q.m66555a(iM66445b) + 1 || i10 == 9) {
                throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            }
            JsonObject jsonObjectDeepCopy = this.f69043f.deepCopy();
            asJsonObject = jsonObjectDeepCopy.getAsJsonObject("active");
            JsonObject asJsonObject3 = asJsonObject.getAsJsonObject("data");
            if (jsonObject != null) {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    if (asJsonObject3.has(entry.getKey()) && !asJsonObject3.get(entry.getKey()).equals(entry.getValue())) {
                        throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IMMUTABLE");
                    }
                    asJsonObject3.add(entry.getKey(), entry.getValue().deepCopy());
                }
            }
            asJsonObject.addProperty("stage", AbstractC12070I.m66442a(i10));
            asJsonObject.addProperty("revision", Long.valueOf(j10 + 1));
            m66454a(jsonObjectDeepCopy);
        } catch (Throwable th2) {
            throw th2;
        }
        return asJsonObject.deepCopy();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized JsonObject m66453a(String str, String str2, String str3) {
        try {
            m66458b();
            if (!m66449d(str) || !m66448c(str2) || !m66447b(str3)) {
                throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            }
            JsonObject asJsonObject = this.f69043f.has("active") ? this.f69043f.getAsJsonObject("active") : null;
            if (asJsonObject != null && (m66445b(asJsonObject) != 9 || str.equals(m66446b(asJsonObject, "retirementRequestId")))) {
                if (str.equals(m66446b(asJsonObject, "retirementRequestId")) && str2.equals(m66446b(asJsonObject, "oldSlot")) && str3.equals(m66446b(asJsonObject, "oldFingerprint"))) {
                    return asJsonObject.deepCopy();
                }
                throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_PENDING");
            }
            JsonObject jsonObjectDeepCopy = this.f69043f.deepCopy();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("operationId", UUID.randomUUID().toString());
            jsonObject.addProperty("retirementRequestId", str);
            jsonObject.addProperty("oldSlot", str2);
            jsonObject.addProperty("oldFingerprint", str3);
            jsonObject.addProperty("stage", "ALLOCATED");
            jsonObject.addProperty("revision", (Number) 0);
            jsonObject.add("data", new JsonObject());
            jsonObjectDeepCopy.add("active", jsonObject);
            m66454a(jsonObjectDeepCopy);
            return jsonObject.deepCopy();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized JsonObject m66450a() {
        m66458b();
        return this.f69043f.has("active") ? this.f69043f.getAsJsonObject("active").deepCopy() : null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66455a(String str, long j10, JsonObject jsonObject, JsonObject jsonObject2) {
        m66452a(str, j10, false, jsonObject.getAsJsonObject(C11869f.f67397X), jsonObject, null, m66446b(jsonObject, "claimContextSequence"), jsonObject2);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66456a(String str, long j10, String str2, String str3, String str4) {
        try {
            m66458b();
            JsonObject asJsonObject = this.f69043f.has("active") ? this.f69043f.getAsJsonObject("active") : null;
            if (asJsonObject != null && str.equals(m66446b(asJsonObject, "operationId")) && m66443a(asJsonObject, "revision") == j10 && j10 != Long.MAX_VALUE && m66445b(asJsonObject) == 8 && m66448c(str2) && !str2.equals(m66446b(asJsonObject, "oldSlot")) && m66447b(str3) && m66449d(str4)) {
                JsonObject jsonObjectDeepCopy = this.f69043f.deepCopy();
                JsonObject asJsonObject2 = jsonObjectDeepCopy.getAsJsonObject("coverage");
                String str5 = m66446b(asJsonObject, "oldSlot") + WatchConstant.FAT_FS_ROOT + m66446b(asJsonObject, "retirementRequestId") + WatchConstant.FAT_FS_ROOT + m66446b(asJsonObject, "oldFingerprint");
                if (!asJsonObject2.has(str5) && asJsonObject2.size() >= 128) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_HISTORY_LIMIT");
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("operationId", str);
                jsonObject.addProperty("oldSlot", m66446b(asJsonObject, "oldSlot"));
                jsonObject.addProperty("retirementRequestId", m66446b(asJsonObject, "retirementRequestId"));
                jsonObject.addProperty("oldFingerprint", m66446b(asJsonObject, "oldFingerprint"));
                jsonObject.addProperty("targetSlot", str2);
                jsonObject.addProperty("admissionSha256", str3);
                jsonObject.addProperty("resetId", str4);
                if (asJsonObject2.has(str5) && !asJsonObject2.get(str5).equals(jsonObject)) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
                }
                asJsonObject2.add(str5, jsonObject);
                JsonObject asJsonObject3 = jsonObjectDeepCopy.getAsJsonObject("active");
                asJsonObject3.addProperty("stage", "INSTALLED");
                asJsonObject3.addProperty("revision", Long.valueOf(j10 + 1));
                m66454a(jsonObjectDeepCopy);
            } else {
                throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m66443a(JsonObject jsonObject, String str) {
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber() && jsonElement.toString().matches("0|[1-9][0-9]*")) {
                return Long.parseLong(jsonElement.toString());
            }
            throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
        } catch (RuntimeException unused) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66457a(HashSet hashSet) {
        try {
            m66458b();
            JsonObject jsonObjectDeepCopy = this.f69043f.deepCopy();
            JsonObject asJsonObject = jsonObjectDeepCopy.getAsJsonObject("coverage");
            for (String str : new ArrayList(asJsonObject.keySet())) {
                if (!hashSet.contains(m66446b(asJsonObject.getAsJsonObject(str), "oldSlot"))) {
                    asJsonObject.remove(str);
                }
            }
            if (!jsonObjectDeepCopy.equals(this.f69043f)) {
                m66454a(jsonObjectDeepCopy);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66454a(JsonObject jsonObject) {
        m66459c(jsonObject);
        ((C12101h) this.f69038a).m66526a(this.f69044g, jsonObject.deepCopy());
        this.f69043f = jsonObject;
        this.f69044g = jsonObject.deepCopy();
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m66444a(String str) {
        if (str == null || !str.matches("[1-9][0-9]{0,19}")) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
            return null;
        }
        BigInteger bigInteger = new BigInteger(str);
        if (bigInteger.compareTo(new BigInteger("18446744073709551615")) <= 0) {
            return bigInteger;
        }
        C0315s1.m1252a(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_JOURNAL_INVALID");
        return null;
    }
}
