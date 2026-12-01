package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import com.baidu.p055ar.C3007c0;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.umeng.analytics.pro.C11807bt;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.WaInstallationIdentity;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Locale;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.c0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12092c0 {
    /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x012b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0131  */
    /* JADX INFO: renamed from: a */
    public static JsonObject m66505a(Context context, WaEnvironment waEnvironment, WaTypes.AccountSlot accountSlot, WaTypes.AccountSlot accountSlot2, JsonObject jsonObject) {
        WaErrorCode waErrorCode;
        String str;
        boolean zEquals;
        String str2;
        String strM66538d;
        JsonObject asJsonObject;
        if (accountSlot.appId.equals(m66507a(jsonObject, "appId")) && accountSlot.deviceMac.equals(m66507a(jsonObject, "deviceMac")) && accountSlot.serverSn.equals(m66507a(jsonObject, "sn")) && accountSlot.slotId.equals(m66507a(jsonObject, "accountSlot"))) {
            boolean z10 = jsonObject.has("lifecycleVersion") && jsonObject.get("lifecycleVersion").getAsInt() == 2;
            if (!z10 || WaInstallationIdentity.getOrCreate(context).clientDeviceId.equals(m66507a(jsonObject, "client_device_id"))) {
                C12103i c12103i = new C12103i(context, waEnvironment, true);
                if (accountSlot2 == null) {
                    zEquals = "claim".equals(m66507a(jsonObject, "purpose"));
                    str2 = accountSlot.slotId;
                    if (zEquals) {
                        strM66538d = c12103i.m66541g(str2);
                    } else {
                        strM66538d = c12103i.m66538d(str2);
                    }
                    if (strM66538d.isEmpty()) {
                        waErrorCode = WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE;
                        str = "existing lifecycle signing identity is unavailable";
                    } else {
                        asJsonObject = JsonParser.parseString(NativeWaPoc.nativeAccountLifecycleProof(jsonObject.toString(), waEnvironment.origin(), strM66538d)).getAsJsonObject();
                        if (asJsonObject.has("ok") || !asJsonObject.get("ok").getAsBoolean()) {
                            waErrorCode = WaErrorCode.UNAUTHORIZED;
                            str = "native lifecycle signature was rejected";
                        } else {
                            JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("proof");
                            if (!z10 || (asJsonObject2.has(C11807bt.f67027aK) && asJsonObject2.get(C11807bt.f67027aK).getAsInt() == 2 && m66507a(jsonObject, "client_device_id").equals(m66507a(asJsonObject2, "client_device_id")))) {
                                return asJsonObject2;
                            }
                            waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
                            str = "native lifecycle protocol mismatch";
                        }
                    }
                } else if (accountSlot.partnerId.equals(accountSlot2.partnerId) && accountSlot.appId.equals(accountSlot2.appId) && accountSlot.deviceMac.equals(accountSlot2.deviceMac) && accountSlot.serverSn.equals(accountSlot2.serverSn)) {
                    boolean zM66539e = c12103i.m66539e(accountSlot2.slotId);
                    String strM66508a = accountSlot2.slotId;
                    if (!zM66539e) {
                        strM66508a = m66508a(strM66508a);
                    }
                    c12103i.m66534a(strM66508a, accountSlot.slotId);
                    zEquals = "claim".equals(m66507a(jsonObject, "purpose"));
                    str2 = accountSlot.slotId;
                    if (zEquals) {
                        strM66538d = c12103i.m66541g(str2);
                    } else {
                        strM66538d = c12103i.m66538d(str2);
                    }
                    if (strM66538d.isEmpty()) {
                        asJsonObject = JsonParser.parseString(NativeWaPoc.nativeAccountLifecycleProof(jsonObject.toString(), waEnvironment.origin(), strM66538d)).getAsJsonObject();
                        if (asJsonObject.has("ok")) {
                            waErrorCode = WaErrorCode.UNAUTHORIZED;
                            str = "native lifecycle signature was rejected";
                        } else {
                            waErrorCode = WaErrorCode.UNAUTHORIZED;
                            str = "native lifecycle signature was rejected";
                        }
                    } else {
                        waErrorCode = WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE;
                        str = "existing lifecycle signing identity is unavailable";
                    }
                } else {
                    waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
                    str = "installation migration identity mismatch";
                }
            } else {
                waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
                str = "lifecycle installation UUID mismatch";
            }
        } else {
            waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
            str = "lifecycle context identity mismatch";
        }
        C0315s1.m1252a(waErrorCode, str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m66508a(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(("WC-WA-INDEPENDENT-OLD-KEY/1\n" + str).getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder("wa1_");
            for (byte b10 : bArrDigest) {
                sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b10 & 255)));
            }
            return sb2.toString();
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66509a(Context context, WaEnvironment waEnvironment, WaTypes.AccountSlot accountSlot) {
        C12103i c12103i = new C12103i(context, waEnvironment, true);
        String strM66508a = m66508a(accountSlot.slotId);
        synchronized (C12103i.class) {
            try {
                if (c12103i.m66539e(accountSlot.slotId)) {
                    c12103i.m66534a(accountSlot.slotId, strM66508a);
                } else if (!c12103i.m66539e(strM66508a)) {
                    throw new WaException(WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE, "original identity unavailable");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66506a(Context context, WaEnvironment waEnvironment, WaTypes.AccountSlot accountSlot, JsonObject jsonObject) {
        WaErrorCode waErrorCode;
        String str;
        if (accountSlot.appId.equals(m66507a(jsonObject, "appId")) && accountSlot.deviceMac.equals(m66507a(jsonObject, "deviceMac")) && accountSlot.serverSn.equals(m66507a(jsonObject, "sn")) && accountSlot.slotId.equals(m66507a(jsonObject, "accountSlot")) && WaInstallationIdentity.getOrCreate(context).clientDeviceId.equals(m66507a(jsonObject, "client_device_id")) && ("logout".equals(m66507a(jsonObject, "purpose")) || "handover".equals(m66507a(jsonObject, "purpose")))) {
            String strM66538d = new C12103i(context, waEnvironment, true).m66538d(accountSlot.slotId);
            if (!strM66538d.isEmpty()) {
                JsonObject asJsonObject = JsonParser.parseString(NativeWaPoc.nativeLicenseStopProofV4(jsonObject.toString(), waEnvironment.origin(), strM66538d)).getAsJsonObject();
                if (!asJsonObject.has("ok") || !asJsonObject.get("ok").getAsBoolean()) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_STOP_PENDING", true, 3000L, null);
                }
                String strM66507a = m66507a(asJsonObject, "nativeStopProof");
                if (!strM66507a.startsWith((jsonObject.has("nativeStopProofVersion") && jsonObject.get("nativeStopProofVersion").getAsInt() == 2) ? "wc_wa_stop2." : "wc_wa_stop1.") || strM66507a.length() > 8192) {
                    throw new WaException(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_STOP_PENDING", true, 3000L, null);
                }
                return strM66507a;
            }
            waErrorCode = WaErrorCode.LOCAL_KEY_CLEANUP_INCOMPLETE;
            str = "native stop identity is unavailable";
        } else {
            waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
            str = "native stop context identity mismatch";
        }
        C0315s1.m1252a(waErrorCode, str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m66507a(JsonObject jsonObject, String str) {
        return (!jsonObject.has(str) || jsonObject.get(str).isJsonNull()) ? "" : jsonObject.get(str).getAsString();
    }
}
