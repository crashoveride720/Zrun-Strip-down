package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.baidu.tts.client.SpeechSynthesizer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.a0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12088a0 {
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x0119  */
    /* JADX WARN: Code duplicated, block: B:78:0x012e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0133  */
    /* JADX WARN: Code duplicated, block: B:86:0x0107 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static JsonObject m66488a(JsonElement jsonElement, String str) {
        String str2;
        HashSet hashSet;
        List listAsList;
        if (jsonElement == null || !jsonElement.isJsonObject()) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
            return null;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        boolean z10 = "wa-test-no-renewal-v1".equals(str) || "wa-production-no-renewal-v1".equals(str);
        boolean zEquals = "wa-lease-3600000-900000-v1".equals(str);
        if ("wa-production-no-renewal-v1".equals(str)) {
            str2 = "wa-native-production-no-renewal-v5.1";
        } else if (z10) {
            str2 = "wa-native-no-renewal-v5.1";
        } else {
            str2 = zEquals ? "wa-native-lease-v4.2" : "wa-native-lease-v4.1";
        }
        if (asJsonObject.entrySet().size() == 6 && str2.equals(m66489a(asJsonObject, "contractRevision")) && str.equals(m66489a(asJsonObject, "policyId"))) {
            if (m66490a("refreshIntervalMs", asJsonObject, z10 ? "0" : zEquals ? "900000" : "120000")) {
                if (m66490a("stopProofVersion", asJsonObject, z10 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1")) {
                    if (!z10) {
                        if (m66490a("maximumLeaseMs", asJsonObject, zEquals ? "3600000" : "600000")) {
                            if (z10) {
                                hashSet = new HashSet();
                                while (r2.hasNext()) {
                                    if (jsonElement.isJsonPrimitive()) {
                                    }
                                    C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                                    return null;
                                }
                                if (z10) {
                                    listAsList = Collections.singletonList("5");
                                } else {
                                    listAsList = Arrays.asList(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", "4");
                                }
                                if (hashSet.equals(new HashSet(listAsList))) {
                                    return asJsonObject.deepCopy();
                                }
                                C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                                return null;
                            }
                            hashSet = new HashSet();
                            while (r2.hasNext()) {
                                if (jsonElement.isJsonPrimitive()) {
                                }
                                C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                                return null;
                            }
                            if (z10) {
                                listAsList = Collections.singletonList("5");
                            } else {
                                listAsList = Arrays.asList(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", "4");
                            }
                            if (hashSet.equals(new HashSet(listAsList))) {
                                return asJsonObject.deepCopy();
                            }
                            C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                            return null;
                        }
                    } else if ((z10 || (asJsonObject.has("renewalRequired") && asJsonObject.get("renewalRequired").isJsonPrimitive() && asJsonObject.get("renewalRequired").getAsJsonPrimitive().isBoolean() && !asJsonObject.get("renewalRequired").getAsBoolean())) && asJsonObject.has("nativeLicenseVersions") && asJsonObject.get("nativeLicenseVersions").isJsonArray()) {
                        hashSet = new HashSet();
                        for (JsonElement jsonElement2 : asJsonObject.getAsJsonArray("nativeLicenseVersions")) {
                            if (jsonElement2.isJsonPrimitive() || !jsonElement2.getAsJsonPrimitive().isNumber() || !hashSet.add(jsonElement2.getAsString())) {
                                C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                                return null;
                            }
                        }
                        if (z10) {
                            listAsList = Collections.singletonList("5");
                        } else {
                            listAsList = Arrays.asList(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", "4");
                        }
                        if (hashSet.equals(new HashSet(listAsList))) {
                            return asJsonObject.deepCopy();
                        }
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                        return null;
                    }
                }
            }
        }
        C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m66489a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        return (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) ? jsonElement.getAsString() : "";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66490a(String str, JsonObject jsonObject, String str2) {
        JsonElement jsonElement = jsonObject.get(str);
        return jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber() && str2.equals(jsonElement.getAsString());
    }
}
