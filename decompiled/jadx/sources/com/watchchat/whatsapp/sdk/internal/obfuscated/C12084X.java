package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import android.util.Base64;
import com.baidu.p055ar.C3007c0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.X */
/* JADX INFO: loaded from: classes5.dex */
public final class C12084X {

    /* JADX INFO: renamed from: a */
    public final Context f69058a;

    /* JADX INFO: renamed from: b */
    public final WaEnvironment f69059b;

    /* JADX INFO: renamed from: c */
    public final String f69060c;

    /* JADX INFO: renamed from: d */
    public final String f69061d;

    /* JADX INFO: renamed from: e */
    public final C12103i f69062e;

    public C12084X(Context context, WaEnvironment waEnvironment, String str) {
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f69058a = context;
        this.f69059b = waEnvironment;
        this.f69060c = str;
        this.f69062e = new C12103i(context, waEnvironment, true);
        StringBuilder sb2 = new StringBuilder("wa1_");
        sb2.append(m66483a(("WC-ANDROID-EVIDENCE-KEY/2\n" + waEnvironment.origin() + "\n" + context.getPackageName() + "\n" + str).getBytes(StandardCharsets.UTF_8)));
        this.f69061d = sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static JsonObject m66484b(String str) {
        JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
        if (asJsonObject.has("ok") && asJsonObject.get("ok").getAsBoolean()) {
            return asJsonObject;
        }
        String strM66482a = m66482a(asJsonObject, "code");
        if (!strM66482a.matches("E_[A-Z0-9_]{1,90}")) {
            strM66482a = "E_ANDROID_ADMISSION_REJECTED";
        }
        String str2 = strM66482a;
        boolean z10 = str2.contains("BUSY") || str2.contains("DRAIN") || str2.contains("CLOCK") || str2.contains("STORAGE") || str2.contains("EXPIRED");
        throw new WaException(z10 ? WaErrorCode.NOT_READY : WaErrorCode.UNAUTHORIZED, str2, z10, z10 ? 1000L : 0L, null);
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66485a(JsonObject jsonObject) {
        JsonObject asJsonObject = m66484b(NativeWaPoc.nativeIndependentAdmissionChallenge(jsonObject.toString(), this.f69059b.origin(), this.f69060c, m66486a(this.f69061d, true))).getAsJsonObject("challenge");
        String strM66486a = m66486a(m66482a(asJsonObject.getAsJsonObject("targetIdentity"), "accountSlot"), true);
        String str = "";
        if ("existing_slot_link".equals(m66482a(asJsonObject, "registrationMode"))) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
            Iterator<JsonElement> it = asJsonObject.getAsJsonArray("sourceScopes").iterator();
            while (it.hasNext()) {
                linkedHashSet.add(m66482a(it.next().getAsJsonObject().getAsJsonObject("identity"), "accountSlot"));
            }
            if (jsonObject.has("installationLinkHints") && jsonObject.get("installationLinkHints").isJsonArray()) {
                JsonArray asJsonArray = jsonObject.getAsJsonArray("installationLinkHints");
                if (asJsonArray.size() > 64) {
                    throw m66481a("E_ANDROID_ADMISSION_LINK_HINTS");
                }
                for (JsonElement jsonElement : asJsonArray) {
                    String strM66482a = jsonElement.isJsonObject() ? m66482a(jsonElement.getAsJsonObject(), "accountSlot") : jsonElement.isJsonPrimitive() ? jsonElement.getAsString() : "";
                    if (strM66482a.matches("wa1_[0-9a-f]{64}")) {
                        linkedHashSet.add(strM66482a);
                    }
                }
            }
            for (String str2 : linkedHashSet) {
                StringBuilder sb2 = new StringBuilder("wa1_");
                sb2.append(m66483a(("WC-WA-INDEPENDENT-OLD-KEY/1\n" + str2).getBytes(StandardCharsets.UTF_8)));
                String[] strArr = {str2, sb2.toString()};
                for (int i10 = 0; i10 < 2; i10++) {
                    String strM66538d = this.f69062e.m66538d(strArr[i10]);
                    if (!strM66538d.isEmpty()) {
                        String strM66483a = m66483a(Base64.decode(m66482a(m66484b(NativeWaPoc.nativeIndependentAdmissionIdentity(this.f69059b.origin(), this.f69060c, strM66538d)), "evidencePublicKey"), 11));
                        Iterator<JsonElement> it2 = asJsonObject.getAsJsonArray("registrationLinkKeySHA256s").iterator();
                        while (it2.hasNext()) {
                            if (strM66483a.equals(it2.next().getAsString())) {
                                str = strM66538d;
                            }
                        }
                        if (!str.isEmpty()) {
                            break;
                        }
                    }
                }
                if (!str.isEmpty()) {
                    break;
                }
            }
            if (str.isEmpty()) {
                throw m66481a("E_ANDROID_ADMISSION_LINK_KEY_REQUIRED");
            }
        }
        return m66484b(NativeWaPoc.nativeIndependentAdmissionProof(jsonObject.toString(), this.f69059b.origin(), this.f69060c, m66486a(this.f69061d, true), strM66486a, str)).getAsJsonObject("proof");
    }

    /* JADX INFO: renamed from: b */
    public final String m66487b(JsonObject jsonObject) {
        String strM66486a = m66486a(m66482a(JsonParser.parseString(new String(Base64.decode(m66482a(jsonObject.getAsJsonObject("challenge"), "payload"), 11), StandardCharsets.UTF_8)).getAsJsonObject().getAsJsonObject("targetIdentity"), "accountSlot"), false);
        if (strM66486a.isEmpty()) {
            throw m66481a("E_ANDROID_ADMISSION_TARGET_KEY_REQUIRED");
        }
        return strM66486a;
    }

    /* JADX INFO: renamed from: a */
    public final String m66486a(String str, boolean z10) {
        String strM66541g;
        File file = new File(this.f69058a.getNoBackupFilesDir(), "watchchat-wa-admission-evidence-v2");
        if (!file.isDirectory() && !file.mkdirs()) {
            throw m66481a("E_ANDROID_ADMISSION_STORAGE");
        }
        try {
            File file2 = new File(file, str + ".lock");
            synchronized (file2.getCanonicalPath().intern()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    FileLock fileLockTryLock = randomAccessFile.getChannel().tryLock();
                    try {
                        if (fileLockTryLock == null) {
                            throw m66481a("E_ANDROID_ADMISSION_OWNER_BUSY");
                        }
                        C12103i c12103i = this.f69062e;
                        strM66541g = z10 ? c12103i.m66541g(str) : c12103i.m66538d(str);
                        fileLockTryLock.close();
                        randomAccessFile.close();
                    } catch (Throwable th2) {
                        if (fileLockTryLock != null) {
                            try {
                                fileLockTryLock.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            }
            return strM66541g;
        } catch (WaException e10) {
            throw e10;
        } catch (Exception unused) {
            throw m66481a("E_ANDROID_ADMISSION_STORAGE");
        }
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66481a(String str) {
        return new WaException(WaErrorCode.NOT_READY, str, true, 1000L, null);
    }

    /* JADX INFO: renamed from: a */
    public static String m66483a(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
            StringBuilder sb2 = new StringBuilder();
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
    public static String m66482a(JsonObject jsonObject, String str) {
        return (!jsonObject.has(str) || jsonObject.get(str).isJsonNull()) ? "" : jsonObject.get(str).getAsString();
    }
}
