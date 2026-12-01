package com.watchchat.whatsapp.sdk;

import com.baidu.p055ar.constants.HttpConstants;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import p015ak.C0315s1;

/* JADX INFO: loaded from: classes5.dex */
public final class WaDirectCapabilities {

    /* JADX INFO: renamed from: a */
    public final JsonObject f68851a;
    public final String availability;
    public final boolean available;
    public final String enforcement;
    public final String latestValidatedSdkVersion;
    public final String minimumSupportedSdkVersion;

    public WaDirectCapabilities(boolean z10, String str, String str2, String str3, String str4, JsonObject jsonObject) {
        this.available = z10;
        this.availability = str;
        this.latestValidatedSdkVersion = str2;
        this.minimumSupportedSdkVersion = str3;
        this.enforcement = str4;
        this.f68851a = jsonObject.deepCopy();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX INFO: renamed from: a */
    public static WaDirectCapabilities m66194a(JsonObject jsonObject) {
        WaErrorCode waErrorCode;
        String str;
        int asInt;
        int asInt2;
        if (jsonObject != null && "whatsapp".equals(m66195a(jsonObject, "platform")) && "device-direct".equals(m66195a(jsonObject, "executionMode")) && "android-sdk-artifact".equals(m66195a(jsonObject, "capabilityScope")) && HttpConstants.OS_TYPE_VALUE.equals(m66195a(jsonObject, "targetSdkPlatform"))) {
            try {
                asInt = jsonObject.get("contractVersion").getAsInt();
            } catch (RuntimeException unused) {
                asInt = 0;
            }
            if (asInt == 1 && jsonObject.has("features") && jsonObject.get("features").isJsonObject() && jsonObject.has("sdkCompatibility") && jsonObject.get("sdkCompatibility").isJsonObject()) {
                JsonObject asJsonObject = jsonObject.getAsJsonObject("sdkCompatibility");
                try {
                    asInt2 = asJsonObject.get("schemaVersion").getAsInt();
                } catch (RuntimeException unused2) {
                    asInt2 = 0;
                }
                if (asInt2 == 1 && HttpConstants.OS_TYPE_VALUE.equals(m66195a(asJsonObject, "sdkPlatform")) && "whatsapp".equals(m66195a(asJsonObject, "platform")) && "device-direct".equals(m66195a(asJsonObject, "executionMode"))) {
                    JsonElement jsonElement = jsonObject.get("available");
                    return new WaDirectCapabilities(jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean() && jsonElement.getAsBoolean(), m66195a(jsonObject, "availability"), m66195a(asJsonObject, "latestValidatedSdkVersion"), m66195a(asJsonObject, "minimumSupportedSdkVersion"), m66195a(asJsonObject, "enforcement"), jsonObject.getAsJsonObject("features"));
                }
                waErrorCode = WaErrorCode.NOT_READY;
                str = "incompatible SDK capability metadata";
            } else {
                waErrorCode = WaErrorCode.NOT_READY;
                str = "incompatible device-direct capability contract";
            }
        } else {
            waErrorCode = WaErrorCode.NOT_READY;
            str = "incompatible device-direct capability contract";
        }
        C0315s1.m1252a(waErrorCode, str);
        return null;
    }

    public boolean supports(String str) {
        if (this.available && str != null && str.matches("[A-Za-z][A-Za-z0-9]*(\\.[A-Za-z][A-Za-z0-9]*)?")) {
            String[] strArrSplit = str.split("\\.");
            JsonElement jsonElement = this.f68851a.get(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                if (jsonElement == null || !jsonElement.isJsonObject()) {
                    return false;
                }
                jsonElement = jsonElement.getAsJsonObject().get(strArrSplit[1]);
            }
            if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean() && jsonElement.getAsBoolean()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m66195a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        return (jsonElement == null || jsonElement.isJsonNull() || !jsonElement.isJsonPrimitive()) ? "" : jsonElement.getAsString();
    }
}
