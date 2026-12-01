package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.baidu.location.LocationConst;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12089b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12071J f69066a;

    /* JADX INFO: renamed from: b */
    public final C12127u f69067b;

    /* JADX INFO: renamed from: c */
    public final C12129v f69068c;

    /* JADX INFO: renamed from: d */
    public final String f69069d;

    /* JADX INFO: renamed from: e */
    public final String f69070e;

    /* JADX INFO: renamed from: f */
    public final String f69071f;

    /* JADX INFO: renamed from: g */
    public final String f69072g;

    /* JADX INFO: renamed from: h */
    public volatile JsonObject f69073h;

    public C12089b(C12101h c12101h, C12127u c12127u, C12129v c12129v, String str, String str2, String str3, String str4) {
        this.f69066a = c12101h;
        this.f69067b = c12127u;
        this.f69068c = c12129v;
        this.f69069d = str;
        this.f69070e = str2;
        this.f69071f = str3;
        this.f69072g = str4;
        this.f69073h = c12101h.m66523a();
        if (this.f69073h != null) {
            if (!str.equals(m66492b(this.f69073h, "environment")) || !str2.equals(m66492b(this.f69073h, "appId")) || !str3.equals(m66492b(this.f69073h, "mac")) || !str4.equals(m66492b(this.f69073h, "client"))) {
                throw m66493c("E_ANDROID_ADMISSION_JOURNAL_IDENTITY");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static WaException m66493c(String str) {
        return new WaException(WaErrorCode.NOT_READY, str, true, 1000L, null);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0208 A[PHI: r0
      0x0208: PHI (r0v63 com.google.gson.JsonObject) = (r0v24 com.google.gson.JsonObject), (r0v23 com.google.gson.JsonObject) binds: [B:90:0x022b, B:81:0x0205] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final C12087a m66495a(int i10) {
        JsonElement jsonElementM66566a;
        if (this.f69073h.has("challenge")) {
            try {
                this.f69067b.m66565a();
            } catch (WaException e10) {
                if (!"E_INDEPENDENT_AUTHORIZATION_CLOCK".equals(e10.getMessage()) && !"E_ANDROID_ADMISSION_CLOCK".equals(e10.getMessage())) {
                    throw e10;
                }
                if (this.f69073h.has("proof") && this.f69073h.has("verifiedChallenge")) {
                    try {
                        m66497a(this.f69067b.m66566a(m66499b(), "results"), "response");
                    } catch (WaException e11) {
                        if (!"admission_not_committed".equals(e11.getMessage())) {
                            throw e11;
                        }
                    }
                } else {
                    JsonObject jsonObjectM66566a = this.f69067b.m66566a(this.f69073h.getAsJsonObject("request"), "challenges");
                    if (!jsonObjectM66566a.has("challenge")) {
                        throw m66493c("E_ANDROID_ADMISSION_CHALLENGE_REQUIRED");
                    }
                    m66497a(jsonObjectM66566a.get("challenge"), "challenge");
                    if (jsonObjectM66566a.has("installationLinkHints")) {
                        m66497a(jsonObjectM66566a.get("installationLinkHints"), "installationLinkHints");
                    }
                }
                this.f69067b.m66565a();
            }
        }
        if (!this.f69073h.has("challenge")) {
            JsonObject jsonObjectM66566a2 = this.f69067b.m66566a(this.f69073h.getAsJsonObject("request"), "challenges");
            if (!jsonObjectM66566a2.has("challenge")) {
                throw m66493c("E_ANDROID_ADMISSION_CHALLENGE_REQUIRED");
            }
            m66497a(jsonObjectM66566a2.get("challenge"), "challenge");
            if (jsonObjectM66566a2.has("installationLinkHints")) {
                m66497a(jsonObjectM66566a2.get("installationLinkHints"), "installationLinkHints");
            }
        }
        if (!this.f69073h.has("proof")) {
            C12129v c12129v = this.f69068c;
            JsonObject jsonObjectM66494a = m66494a();
            C12084X c12084x = c12129v.f69148a;
            c12084x.getClass();
            JsonObject asJsonObject = C12084X.m66484b(NativeWaPoc.nativeIndependentAdmissionChallenge(jsonObjectM66494a.toString(), c12084x.f69059b.origin(), c12084x.f69060c, c12084x.m66486a(c12084x.f69061d, true))).getAsJsonObject("challenge");
            if (!m66492b(this.f69073h.getAsJsonObject("request"), "operationId").equals(m66492b(asJsonObject, "operationId")) || !this.f69069d.equals(m66492b(asJsonObject, "environment")) || !this.f69070e.equals(m66492b(asJsonObject.getAsJsonObject("targetIdentity"), "appId")) || !this.f69071f.equals(m66492b(asJsonObject.getAsJsonObject("targetIdentity"), "deviceMac"))) {
                throw m66493c("E_ANDROID_ADMISSION_IDENTITY");
            }
            m66497a((JsonElement) asJsonObject, "verifiedChallenge");
            m66497a(new JsonPrimitive(m66492b(asJsonObject.getAsJsonObject("targetIdentity"), "accountSlot")), "targetSlot");
            try {
                m66497a(this.f69068c.f69148a.m66485a(m66494a()), "proof");
                m66501d("proof_saved");
            } catch (WaException e12) {
                if (!"E_ANDROID_ADMISSION_LINK_KEY_REQUIRED".equals(e12.getMessage())) {
                    throw e12;
                }
                this.f69067b.m66566a(this.f69073h.getAsJsonObject("request"), "rebind-preflights");
                throw m66493c("E_ANDROID_ADMISSION_REBIND_REQUIRED");
            }
        }
        if (!this.f69073h.has("response")) {
            boolean zEquals = "commit_submitted".equals(m66492b(this.f69073h, "stage"));
            m66501d("commit_submitted");
            try {
                jsonElementM66566a = this.f69067b.m66566a(m66499b(), zEquals ? "results" : "commit");
            } catch (WaException e13) {
                if (!zEquals || !"admission_not_committed".equals(e13.getMessage())) {
                    throw e13;
                }
                jsonElementM66566a = this.f69067b.m66566a(m66499b(), "commit");
            }
            m66497a(jsonElementM66566a, "response");
            m66501d("business_committed");
        }
        JsonObject asJsonObject2 = this.f69073h.getAsJsonObject("response");
        if (!asJsonObject2.has("businessSession") || m66491a(asJsonObject2, "receiptOnly")) {
            if (!asJsonObject2.has("recoveryChallenge")) {
                asJsonObject2 = this.f69067b.m66566a(m66499b(), "results");
                m66497a((JsonElement) asJsonObject2, "response");
            }
            if (!asJsonObject2.has("businessSession") || m66491a(asJsonObject2, "receiptOnly")) {
                if (!asJsonObject2.has("recoveryChallenge")) {
                    C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_ANDROID_ADMISSION_OBSOLETE");
                    return null;
                }
                JsonObject jsonObjectM66494a2 = m66494a();
                jsonObjectM66494a2.add("recoveryChallenge", asJsonObject2.get("recoveryChallenge"));
                C12084X c12084x2 = this.f69068c.f69148a;
                c12084x2.getClass();
                JsonElement asJsonObject3 = C12084X.m66484b(NativeWaPoc.nativeIndependentAdmissionRecoveryProof(jsonObjectM66494a2.toString(), c12084x2.f69059b.origin(), c12084x2.f69060c, c12084x2.m66486a(c12084x2.f69061d, true), c12084x2.m66487b(jsonObjectM66494a2))).getAsJsonObject("proof");
                m66497a(asJsonObject2.get("recoveryChallenge"), "recoveryChallenge");
                m66497a(asJsonObject3, "recoveryProof");
                try {
                    JsonObject asJsonObject4 = JsonParser.parseString(new String(AbstractC12074M.m66460a(m66492b(asJsonObject2.getAsJsonObject("recoveryChallenge"), "payload"), 65536), StandardCharsets.UTF_8)).getAsJsonObject();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("operationId", m66492b(asJsonObject4, "operationId"));
                    jsonObject.addProperty("recoveryContextId", m66492b(asJsonObject4, "recoveryContextId"));
                    jsonObject.add("proof", asJsonObject3);
                    asJsonObject2 = this.f69067b.m66566a(jsonObject, "recover");
                    m66497a((JsonElement) asJsonObject2, "response");
                } catch (RuntimeException unused) {
                    throw m66493c("E_ANDROID_ADMISSION_RESPONSE");
                }
            }
        }
        JsonObject jsonObjectM66494a3 = m66494a();
        JsonObject asJsonObject5 = asJsonObject2.getAsJsonObject("businessSession");
        jsonObjectM66494a3.add("receipt", asJsonObject2.get("receipt"));
        jsonObjectM66494a3.addProperty("accessToken", m66492b(asJsonObject5, "accessToken"));
        if (this.f69073h.has("recoveryChallenge")) {
            jsonObjectM66494a3.add("recoveryChallenge", this.f69073h.get("recoveryChallenge"));
            jsonObjectM66494a3.add("recoveryProof", this.f69073h.get("recoveryProof"));
        }
        try {
            C12084X c12084x3 = this.f69068c.f69148a;
            c12084x3.getClass();
            JsonObject jsonObjectM66484b = C12084X.m66484b(NativeWaPoc.nativeIndependentAdmissionApply(jsonObjectM66494a3.toString(), c12084x3.f69059b.origin(), c12084x3.f69060c, c12084x3.m66486a(c12084x3.f69061d, true), c12084x3.m66487b(jsonObjectM66494a3)));
            m66501d("native_applied");
            this.f69073h.getAsJsonObject("verifiedChallenge");
            return new C12087a(asJsonObject5, jsonObjectM66484b);
        } catch (WaException e14) {
            if (!"E_ANDROID_ADMISSION_STALE".equals(e14.getMessage()) && !"E_ANDROID_ADMISSION_EXPIRED".equals(e14.getMessage())) {
                throw e14;
            }
            JsonObject jsonObjectM66566a3 = this.f69067b.m66566a(m66499b(), "results");
            m66497a((JsonElement) jsonObjectM66566a3, "response");
            if (jsonObjectM66566a3.has("targetGenerationCurrent") && !m66491a(jsonObjectM66566a3, "targetGenerationCurrent") && m66491a(jsonObjectM66566a3, "receiptOnly")) {
                C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_ANDROID_ADMISSION_OBSOLETE");
                return null;
            }
            if (!jsonObjectM66566a3.has("recoveryChallenge") || i10 >= 1) {
                throw m66493c("E_ANDROID_ADMISSION_RECOVERY_REQUIRED");
            }
            return m66495a(i10 + 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m66500b(String str) {
        C12084X c12084x = this.f69068c.f69148a;
        JsonObject jsonObjectM66484b = C12084X.m66484b(NativeWaPoc.nativeIndependentAdmissionIdentity(c12084x.f69059b.origin(), c12084x.f69060c, c12084x.m66486a(c12084x.f69061d, true)));
        if (!this.f69070e.equals(m66492b(jsonObjectM66484b, "appId")) || !this.f69069d.equals(m66492b(jsonObjectM66484b, "environment")) || !this.f69072g.equals(m66492b(jsonObjectM66484b, "client_device_id"))) {
            throw m66493c("E_ANDROID_ADMISSION_IDENTITY");
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("operationId", UUID.randomUUID().toString());
        jsonObject.addProperty("requestId", UUID.randomUUID().toString());
        jsonObject.addProperty("environment", this.f69069d);
        jsonObject.addProperty("appId", this.f69070e);
        jsonObject.addProperty("mac", this.f69071f);
        jsonObject.addProperty("channel", str);
        jsonObject.addProperty("client_device_id", this.f69072g);
        jsonObject.addProperty("sdkVersion", "1.0.5");
        jsonObject.addProperty("demoVersion", "");
        jsonObject.addProperty("nativeRequested", Boolean.FALSE);
        jsonObject.addProperty("certificateSha256", m66492b(jsonObjectM66484b, "certificateSha256"));
        jsonObject.addProperty("evidencePublicKey", m66492b(jsonObjectM66484b, "evidencePublicKey"));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("schema", (Number) 2);
        jsonObject2.addProperty("environment", this.f69069d);
        jsonObject2.addProperty("appId", this.f69070e);
        if (this.f69073h != null && this.f69073h.has(BluetoothConstant.HISTORY_FUNCTION)) {
            jsonObject2.add(BluetoothConstant.HISTORY_FUNCTION, this.f69073h.get(BluetoothConstant.HISTORY_FUNCTION).deepCopy());
        }
        jsonObject2.addProperty("mac", this.f69071f);
        jsonObject2.addProperty("client", this.f69072g);
        jsonObject2.addProperty("stage", "challenge_pending");
        jsonObject2.add("request", jsonObject);
        m66498a(jsonObject2);
    }

    /* JADX INFO: renamed from: d */
    public final void m66501d(String str) {
        JsonObject jsonObjectDeepCopy = this.f69073h.deepCopy();
        jsonObjectDeepCopy.addProperty("stage", str);
        m66498a(jsonObjectDeepCopy);
    }

    /* JADX INFO: renamed from: b */
    public final JsonObject m66499b() {
        JsonObject jsonObject = new JsonObject();
        JsonObject asJsonObject = this.f69073h.getAsJsonObject("verifiedChallenge");
        jsonObject.addProperty("operationId", m66492b(asJsonObject, "operationId"));
        jsonObject.addProperty("challengeId", m66492b(asJsonObject, "challengeId"));
        jsonObject.add("proof", this.f69073h.get("proof"));
        return jsonObject;
    }

    /* JADX INFO: renamed from: b */
    public static String m66492b(JsonObject jsonObject, String str) {
        try {
            return jsonObject.get(str).getAsString();
        } catch (RuntimeException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66491a(JsonObject jsonObject, String str) {
        try {
            return jsonObject.get(str).getAsBoolean();
        } catch (RuntimeException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66494a() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("challenge", this.f69073h.get("challenge"));
        if (this.f69073h.has("installationLinkHints")) {
            jsonObject.add("installationLinkHints", this.f69073h.get("installationLinkHints"));
        }
        if (this.f69073h.has("proof")) {
            jsonObject.add("proof", this.f69073h.get("proof"));
        }
        jsonObject.add("clock", this.f69067b.m66565a());
        return jsonObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m66497a(JsonElement jsonElement, String str) {
        JsonObject jsonObjectDeepCopy = this.f69073h.deepCopy();
        jsonObjectDeepCopy.add(str, jsonElement);
        m66498a(jsonObjectDeepCopy);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0142  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final C12087a m66496a(String str) {
        int i10;
        char c10;
        int i11;
        this.f69073h = ((C12101h) this.f69066a).m66523a();
        char c11 = 16;
        int i12 = 0;
        if (this.f69073h != null && !"installed".equals(m66492b(this.f69073h, "stage"))) {
            if (!str.equals(m66492b(this.f69073h.getAsJsonObject("request"), "channel"))) {
                if (this.f69073h.has("proof") || this.f69073h.has("response")) {
                    C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_ANDROID_ADMISSION_PENDING_CHANNEL");
                    return null;
                }
                JsonObject jsonObjectDeepCopy = this.f69073h.deepCopy();
                JsonArray asJsonArray = jsonObjectDeepCopy.has(BluetoothConstant.HISTORY_FUNCTION) ? jsonObjectDeepCopy.getAsJsonArray(BluetoothConstant.HISTORY_FUNCTION) : new JsonArray();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "uncommitted_channel_changed");
                jsonObject.addProperty("operationId", m66492b(jsonObjectDeepCopy.getAsJsonObject("request"), "operationId"));
                asJsonArray.add(jsonObject);
                while (asJsonArray.size() > 16) {
                    asJsonArray.remove(0);
                }
                jsonObjectDeepCopy.add(BluetoothConstant.HISTORY_FUNCTION, asJsonArray);
                m66498a(jsonObjectDeepCopy);
            }
            i10 = 0;
            while (i10 < 3) {
                try {
                    return m66495a(i12);
                } catch (WaException e10) {
                    String message = e10.getMessage();
                    if ("E_ANDROID_ADMISSION_OBSOLETE".equals(message) && this.f69073h.has("response") && i10 < 2) {
                        JsonObject asJsonObject = this.f69073h.getAsJsonObject("response");
                        if (!asJsonObject.has("targetGenerationCurrent") || m66491a(asJsonObject, "targetGenerationCurrent") || !m66491a(asJsonObject, "receiptOnly")) {
                            int i13 = i12;
                            c10 = c11;
                            i11 = i13;
                            if ("admission_snapshot_changed".equals(message)) {
                                JsonObject jsonObjectDeepCopy2 = this.f69073h.deepCopy();
                                jsonObjectDeepCopy2.getAsJsonObject("request").addProperty("requestId", UUID.randomUUID().toString());
                                jsonObjectDeepCopy2.addProperty("stage", "challenge_pending");
                                jsonObjectDeepCopy2.remove("challenge");
                                jsonObjectDeepCopy2.remove("verifiedChallenge");
                                jsonObjectDeepCopy2.remove("proof");
                                jsonObjectDeepCopy2.remove("targetSlot");
                                m66498a(jsonObjectDeepCopy2);
                            } else {
                                JsonObject jsonObjectDeepCopy3 = this.f69073h.deepCopy();
                                jsonObjectDeepCopy3.getAsJsonObject("request").addProperty("requestId", UUID.randomUUID().toString());
                                jsonObjectDeepCopy3.addProperty("stage", "challenge_pending");
                                jsonObjectDeepCopy3.remove("challenge");
                                jsonObjectDeepCopy3.remove("verifiedChallenge");
                                jsonObjectDeepCopy3.remove("proof");
                                jsonObjectDeepCopy3.remove("targetSlot");
                                m66498a(jsonObjectDeepCopy3);
                            }
                            throw e10;
                        }
                        JsonObject jsonObjectDeepCopy4 = this.f69073h.deepCopy();
                        JsonArray asJsonArray2 = jsonObjectDeepCopy4.has(BluetoothConstant.HISTORY_FUNCTION) ? jsonObjectDeepCopy4.getAsJsonArray(BluetoothConstant.HISTORY_FUNCTION) : new JsonArray();
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("operationId", m66492b(jsonObjectDeepCopy4.getAsJsonObject("request"), "operationId"));
                        jsonObject2.addProperty("proofSHA256", C12101h.m66521a(jsonObjectDeepCopy4.get("proof").toString()));
                        jsonObject2.addProperty("resultSHA256", C12101h.m66521a(asJsonObject.toString()));
                        jsonObject2.addProperty(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "superseded_receipt_only");
                        asJsonArray2.add(jsonObject2);
                        while (true) {
                            c10 = 16;
                            if (asJsonArray2.size() <= 16) {
                                break;
                            }
                            asJsonArray2.remove(0);
                        }
                        i11 = 0;
                        jsonObjectDeepCopy4.add(BluetoothConstant.HISTORY_FUNCTION, asJsonArray2);
                        m66498a(jsonObjectDeepCopy4);
                        m66500b(str);
                    } else {
                        int i14 = i12;
                        c10 = c11;
                        i11 = i14;
                        if (("admission_snapshot_changed".equals(message) && !"admission_challenge_expired".equals(message) && !"E_ANDROID_ADMISSION_EXPIRED".equals(message)) || this.f69073h.has("response") || i10 == 2) {
                            throw e10;
                        }
                        JsonObject jsonObjectDeepCopy5 = this.f69073h.deepCopy();
                        jsonObjectDeepCopy5.getAsJsonObject("request").addProperty("requestId", UUID.randomUUID().toString());
                        jsonObjectDeepCopy5.addProperty("stage", "challenge_pending");
                        jsonObjectDeepCopy5.remove("challenge");
                        jsonObjectDeepCopy5.remove("verifiedChallenge");
                        jsonObjectDeepCopy5.remove("proof");
                        jsonObjectDeepCopy5.remove("targetSlot");
                        m66498a(jsonObjectDeepCopy5);
                    }
                    i10++;
                    char c12 = c10;
                    i12 = i11;
                    c11 = c12;
                }
            }
            throw m66493c("E_ANDROID_ADMISSION_RETRY");
        }
        m66500b(str);
        i10 = 0;
        while (i10 < 3) {
            return m66495a(i12);
        }
        throw m66493c("E_ANDROID_ADMISSION_RETRY");
    }

    /* JADX INFO: renamed from: a */
    public final void m66498a(JsonObject jsonObject) {
        ((C12101h) this.f69066a).m66526a(this.f69073h, jsonObject);
        this.f69073h = jsonObject.deepCopy();
    }
}
