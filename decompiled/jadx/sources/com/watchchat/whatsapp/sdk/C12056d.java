package com.watchchat.whatsapp.sdk;

import android.content.Context;
import android.util.AtomicFile;
import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.C3007c0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12080T;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12082V;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12083W;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12081U;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12135y;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C12056d implements InterfaceC12135y {

    /* JADX INFO: renamed from: f */
    public static final Pattern f68948f = Pattern.compile("session-[0-9a-f]{64}\\.bin");

    /* JADX INFO: renamed from: a */
    public final Context f68949a;

    /* JADX INFO: renamed from: b */
    public final File f68950b;

    /* JADX INFO: renamed from: c */
    public final String f68951c;

    /* JADX INFO: renamed from: d */
    public final String f68952d;

    /* JADX INFO: renamed from: e */
    public int f68953e;

    public C12056d(String str, Context context) {
        if (context == null) {
            C16412h0.m82600a("context is required");
            throw null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b10 : bArrDigest) {
                sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b10 & 255)));
            }
            String string = sb2.toString();
            context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
            this.f68949a = context;
            this.f68950b = new File(context.getNoBackupFilesDir(), "watchchat-wa-direct-sessions/".concat(string));
            this.f68951c = "watchchat.wa.direct.v1.".concat(string.substring(0, 24));
            this.f68952d = string;
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m66341c(String str) {
        if (str == null || !str.matches("wa1_[0-9a-f]{64}")) {
            C16412h0.m82600a("invalid direct account slot");
            return null;
        }
        StringBuilder sb2 = new StringBuilder("session-");
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb3 = new StringBuilder(bArrDigest.length * 2);
            for (byte b10 : bArrDigest) {
                sb3.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b10 & 255)));
            }
            sb2.append(sb3.toString());
            sb2.append(".bin");
            return sb2.toString();
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final ArrayList m66342a() {
        Iterator it;
        byte b10;
        byte b11;
        byte[] bArrM66345a;
        byte b12;
        WaExitIntent waExitIntent;
        WaTypes.AccountSlot accountSlot;
        String str = "exitIntent";
        ArrayList arrayList = new ArrayList();
        byte b13 = 0;
        this.f68953e = 0;
        if (this.f68950b.exists()) {
            File[] fileArrListFiles = this.f68950b.listFiles();
            if (fileArrListFiles == null) {
                throw m66336a("saved session directory is unavailable", (Exception) null);
            }
            HashSet hashSet = new HashSet();
            for (File file : fileArrListFiles) {
                String name = file.getName();
                String strSubstring = name.endsWith(".bak") ? name.substring(0, name.length() - 4) : name;
                if (f68948f.matcher(strSubstring).matches() && (name.equals(strSubstring) || name.equals(strSubstring.concat(".bak")))) {
                    hashSet.add(strSubstring);
                }
            }
            if (hashSet.size() > 128) {
                throw m66336a("too many saved sessions", (Exception) null);
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                File file2 = new File(this.f68950b, str2);
                try {
                    FileInputStream fileInputStreamOpenRead = new AtomicFile(file2).openRead();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i10 = fileInputStreamOpenRead.read(bArr);
                            if (i10 != -1) {
                                try {
                                    Iterator it3 = it2;
                                    if (byteArrayOutputStream.size() > 8192 - i10) {
                                        throw new IOException("encrypted session too large");
                                    }
                                    try {
                                        byteArrayOutputStream.write(bArr, b13, i10);
                                        it2 = it3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    th = th2;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                Throwable th4 = th;
                                if (fileInputStreamOpenRead == null) {
                                    throw th4;
                                }
                                try {
                                    fileInputStreamOpenRead.close();
                                    throw th4;
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                    throw th4;
                                }
                            }
                            it = it2;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                fileInputStreamOpenRead.close();
                                if (byteArray.length < 1) {
                                    throw new IOException("empty encrypted session");
                                }
                                byte b14 = (byteArray[b13] & 255) == 2 ? (byte) 1 : b13;
                                if (b14 != 0) {
                                    b11 = b13;
                                    try {
                                        bArrM66345a = AbstractC12082V.m66477a(byteArray, (this.f68952d + SystemInfoUtil.COLON + str2).getBytes(StandardCharsets.UTF_8), new C12081U(this.f68951c + ".rsa21", this.f68949a));
                                    } catch (IOException | RuntimeException | GeneralSecurityException unused) {
                                        str = str;
                                        b10 = b11;
                                    }
                                } else {
                                    b11 = b13;
                                    bArrM66345a = m66345a(str2, byteArray);
                                }
                                try {
                                    Charset charset = StandardCharsets.UTF_8;
                                    JsonObject asJsonObject = JsonParser.parseString(new String(bArrM66345a, charset)).getAsJsonObject();
                                    WaTypes.AccountSlot accountSlot2 = new WaTypes.AccountSlot(m66340c(asJsonObject, "partnerId"), m66340c(asJsonObject, "appId"), m66340c(asJsonObject, "deviceMac"), m66340c(asJsonObject, "serverSn"), m66340c(asJsonObject, "accountSlot"));
                                    if (!str2.equals(m66341c(accountSlot2.slotId))) {
                                        throw new IOException("encrypted session identity mismatch");
                                    }
                                    String strM66340c = m66340c(asJsonObject, "refreshToken");
                                    if (asJsonObject.has(str)) {
                                        try {
                                            JsonObject asJsonObject2 = asJsonObject.getAsJsonObject(str);
                                            try {
                                                waExitIntent = new WaExitIntent(WaExitIntent.Mode.valueOf(m66340c(asJsonObject2, "mode")), m66340c(asJsonObject2, "requestId"), m66337a(asJsonObject2), asJsonObject2.has("wireData") ? asJsonObject2.getAsJsonObject("wireData") : new JsonObject());
                                                accountSlot = accountSlot2;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                b12 = b11;
                                                Arrays.fill(bArrM66345a, b12);
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                        }
                                    } else {
                                        accountSlot = accountSlot2;
                                        waExitIntent = null;
                                    }
                                    try {
                                        arrayList.add(new C12058f(accountSlot, strM66340c, waExitIntent, m66340c(asJsonObject, "stateBearer"), (asJsonObject.has("terminalRejected") && asJsonObject.get("terminalRejected").getAsBoolean()) ? 1 : b11, (asJsonObject.has("retainedTestNoRenewal") && asJsonObject.get("retainedTestNoRenewal").getAsBoolean()) ? 1 : b11));
                                        if (b14 != 0) {
                                            try {
                                                byte[] bArrM66480b = AbstractC12083W.m66480b(this.f68951c, bArrM66345a, (this.f68952d + SystemInfoUtil.COLON + str2).getBytes(charset));
                                                byte[] bArr2 = new byte[bArrM66480b.length + 1];
                                                bArr2[b11] = 1;
                                                System.arraycopy(bArrM66480b, b11, bArr2, 1, bArrM66480b.length);
                                                AtomicFile atomicFile = new AtomicFile(file2);
                                                FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                                                try {
                                                    fileOutputStreamStartWrite.write(bArr2);
                                                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                                                } catch (IOException | RuntimeException e10) {
                                                    atomicFile.failWrite(fileOutputStreamStartWrite);
                                                    throw e10;
                                                }
                                            } catch (IOException | GeneralSecurityException unused2) {
                                                this.f68953e++;
                                            }
                                        }
                                        b10 = 0;
                                        try {
                                            Arrays.fill(bArrM66345a, (byte) 0);
                                            it2 = it;
                                            str = str;
                                            b13 = 0;
                                            break;
                                        } catch (IOException | RuntimeException | GeneralSecurityException unused3) {
                                            this.f68953e++;
                                            b13 = b10;
                                            it2 = it;
                                            str = str;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                    th = th8;
                                } catch (Throwable th9) {
                                    th = th9;
                                }
                                b12 = 0;
                                Arrays.fill(bArrM66345a, b12);
                                throw th;
                            } catch (IOException | RuntimeException | GeneralSecurityException unused4) {
                                b10 = b13;
                            }
                            this.f68953e++;
                            b13 = b10;
                            it2 = it;
                            str = str;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                    }
                } catch (IOException | RuntimeException | GeneralSecurityException unused5) {
                    it = it2;
                }
            }
            try {
                if (!AbstractC12080T.m66471a(this.f68950b, f68948f, 30, 8192)) {
                    new C12081U(this.f68951c + ".rsa21", this.f68949a).m66473a();
                }
            } catch (IOException | GeneralSecurityException unused6) {
                this.f68953e++;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m66347b(C12058f c12058f) {
        if (c12058f.f68963a == null || c12058f.f68964b == null) {
            C16412h0.m82600a("session is required");
            return;
        }
        if (!this.f68950b.isDirectory() && !this.f68950b.mkdirs()) {
            throw m66336a("cannot create direct authorization directory", (Exception) null);
        }
        File file = new File(this.f68950b, m66341c(c12058f.f68963a.slotId));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("partnerId", c12058f.f68963a.partnerId);
        jsonObject.addProperty("appId", c12058f.f68963a.appId);
        jsonObject.addProperty("deviceMac", c12058f.f68963a.deviceMac);
        jsonObject.addProperty("serverSn", c12058f.f68963a.serverSn);
        jsonObject.addProperty("accountSlot", c12058f.f68963a.slotId);
        jsonObject.addProperty("refreshToken", c12058f.f68964b);
        jsonObject.addProperty("stateBearer", c12058f.f68966d);
        jsonObject.addProperty("terminalRejected", Boolean.valueOf(c12058f.f68967e));
        jsonObject.addProperty("retainedTestNoRenewal", Boolean.valueOf(c12058f.f68968f));
        WaExitIntent waExitIntent = c12058f.f68965c;
        if (waExitIntent != null) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("mode", waExitIntent.mode.name());
            jsonObject2.addProperty("requestId", waExitIntent.requestId);
            WaExitResult waExitResult = waExitIntent.result;
            jsonObject2.addProperty("local", waExitResult.localCleanup.name());
            jsonObject2.addProperty("server", waExitResult.serverUnbind.name());
            jsonObject2.addProperty("remote", waExitResult.thirdPartyLogout.name());
            WaErrorCode waErrorCode = waExitResult.localError;
            jsonObject2.addProperty("localError", waErrorCode == null ? "" : waErrorCode.name());
            WaErrorCode waErrorCode2 = waExitResult.serverError;
            jsonObject2.addProperty("serverError", waErrorCode2 != null ? waErrorCode2.name() : "");
            jsonObject2.addProperty("attempted", Boolean.valueOf(waExitResult.remoteAttempted));
            jsonObject2.addProperty("acknowledged", waExitResult.cleanupAcknowledgement.name());
            jsonObject2.addProperty("resetId", waExitResult.resetId);
            jsonObject2.addProperty("claimCode", waExitResult.claimCode);
            jsonObject2.addProperty("claimExpiresAt", Long.valueOf(waExitResult.claimExpiresAtMillis));
            Boolean bool = waExitResult.nativeStopConfirmed;
            if (bool != null) {
                jsonObject2.addProperty("nativeStopConfirmed", bool);
            }
            Boolean bool2 = waExitResult.rebindReady;
            if (bool2 != null) {
                jsonObject2.addProperty("rebindReady", bool2);
            }
            long j10 = waExitResult.rebindAvailableAtMillis;
            if (j10 > 0) {
                jsonObject2.addProperty("rebindAvailableAt", Long.valueOf(j10));
            }
            long j11 = waExitResult.rebindRetryAfterMillis;
            if (j11 > 0) {
                jsonObject2.addProperty("rebindRetryAfter", Long.valueOf(j11));
            }
            if (!waExitResult.forceRebindMode.isEmpty()) {
                jsonObject2.addProperty("forceRebindMode", waExitResult.forceRebindMode);
            }
            Boolean bool3 = waExitResult.previousNativeLeaseMayRemain;
            if (bool3 != null) {
                jsonObject2.addProperty("previousNativeLeaseMayRemain", bool3);
            }
            Boolean bool4 = waExitResult.previousNativeLeaseUnbounded;
            if (bool4 != null) {
                jsonObject2.addProperty("previousNativeLeaseUnbounded", bool4);
            }
            Long l10 = waExitResult.previousNativeLeaseValidUntilMillis;
            if (l10 != null) {
                jsonObject2.addProperty("previousNativeLeaseValidUntil", l10);
            }
            Long l11 = waExitResult.nativeResidualMillis;
            if (l11 != null) {
                jsonObject2.addProperty("nativeResidualMs", l11);
            }
            jsonObject2.add("wireData", waExitIntent.f68860a);
            jsonObject.add("exitIntent", jsonObject2);
        }
        String string = jsonObject.toString();
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = string.getBytes(charset);
        try {
            try {
                try {
                    String name = file.getName();
                    byte[] bArrM66480b = AbstractC12083W.m66480b(this.f68951c, bytes, (this.f68952d + SystemInfoUtil.COLON + name).getBytes(charset));
                    int length = bArrM66480b.length + 1;
                    byte[] bArr = new byte[length];
                    bArr[0] = 1;
                    System.arraycopy(bArrM66480b, 0, bArr, 1, bArrM66480b.length);
                    if (length > 8192) {
                        throw new IOException("encrypted session is too large");
                    }
                    AtomicFile atomicFile = new AtomicFile(file);
                    FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                    try {
                        fileOutputStreamStartWrite.write(bArr);
                        atomicFile.finishWrite(fileOutputStreamStartWrite);
                        Arrays.fill(bytes, (byte) 0);
                    } catch (IOException | RuntimeException e10) {
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                        throw e10;
                    }
                } catch (GeneralSecurityException e11) {
                    e = e11;
                    throw m66336a("cannot save direct authorization", e);
                }
            } catch (IOException e12) {
                e = e12;
                throw m66336a("cannot save direct authorization", e);
            } catch (RuntimeException e13) {
                e = e13;
                throw m66336a("cannot save direct authorization", e);
            }
        } catch (Throwable th2) {
            Arrays.fill(bytes, (byte) 0);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m66340c(JsonObject jsonObject, String str) {
        try {
            return jsonObject.get(str).getAsString();
        } catch (RuntimeException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m66346b() {
        return this.f68953e;
    }

    /* JADX INFO: renamed from: b */
    public static long m66339b(JsonObject jsonObject, String str) {
        if (!jsonObject.has(str)) {
            return 0L;
        }
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber() && jsonElement.getAsString().matches("0|[1-9][0-9]{0,18}")) {
            return jsonElement.getAsLong();
        }
        C16412h0.m82600a("invalid saved rebind timing");
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m66348b(String str) {
        File file = new File(this.f68950b, m66341c(str));
        new AtomicFile(file).delete();
        if (!file.exists()) {
            if (!new File(file.getPath() + ".bak").exists()) {
                if (!new File(file.getPath() + ".new").exists()) {
                    try {
                        if (AbstractC12080T.m66471a(this.f68950b, f68948f, 30, 8192)) {
                            return;
                        }
                        new C12081U(this.f68951c + ".rsa21", this.f68949a).m66473a();
                        return;
                    } catch (IOException | GeneralSecurityException e10) {
                        throw m66336a("cannot remove legacy direct authorization key", e10);
                    }
                }
            }
        }
        throw m66336a("cannot remove direct authorization", (Exception) null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66344a(String str) {
        synchronized (C12056d.class) {
            m66348b(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m66345a(String str, byte[] bArr) throws IOException {
        if ((bArr[0] & 255) != 1 || bArr.length <= 29) {
            C2923a0.m12816a("invalid encrypted session version or size");
            return null;
        }
        return AbstractC12083W.m66479a(this.f68951c, Arrays.copyOfRange(bArr, 1, bArr.length), (this.f68952d + SystemInfoUtil.COLON + str).getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m66338a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean()) {
            return Boolean.valueOf(jsonElement.getAsBoolean());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static WaExitResult m66337a(JsonObject jsonObject) {
        long j10;
        long j11;
        Boolean bool;
        Long lValueOf;
        WaExitResult.Phase phaseValueOf = WaExitResult.Phase.valueOf(m66340c(jsonObject, "local"));
        WaExitResult.Phase phaseValueOf2 = WaExitResult.Phase.valueOf(m66340c(jsonObject, "server"));
        WaExitResult.Phase phaseValueOf3 = WaExitResult.Phase.valueOf(m66340c(jsonObject, "remote"));
        String strM66340c = m66340c(jsonObject, "localError");
        WaErrorCode waErrorCodeValueOf = strM66340c.isEmpty() ? null : WaErrorCode.valueOf(strM66340c);
        String strM66340c2 = m66340c(jsonObject, "serverError");
        WaErrorCode waErrorCodeValueOf2 = strM66340c2.isEmpty() ? null : WaErrorCode.valueOf(strM66340c2);
        boolean z10 = jsonObject.has("attempted") && jsonObject.get("attempted").getAsBoolean();
        WaExitResult.Phase phaseValueOf4 = jsonObject.has("acknowledged") ? WaExitResult.Phase.valueOf(m66340c(jsonObject, "acknowledged")) : WaExitResult.Phase.NOT_REQUESTED;
        String strM66340c3 = m66340c(jsonObject, "resetId");
        String strM66340c4 = m66340c(jsonObject, "claimCode");
        long asLong = jsonObject.has("claimExpiresAt") ? jsonObject.get("claimExpiresAt").getAsLong() : 0L;
        Boolean boolM66338a = m66338a(jsonObject, "nativeStopConfirmed");
        Boolean boolM66338a2 = m66338a(jsonObject, "rebindReady");
        long jM66339b = m66339b(jsonObject, "rebindAvailableAt");
        long jM66339b2 = m66339b(jsonObject, "rebindRetryAfter");
        String strM66340c5 = m66340c(jsonObject, "forceRebindMode");
        Boolean boolM66338a3 = m66338a(jsonObject, "previousNativeLeaseMayRemain");
        Boolean boolM66338a4 = m66338a(jsonObject, "previousNativeLeaseUnbounded");
        Long lValueOf2 = (!jsonObject.has("previousNativeLeaseValidUntil") || jsonObject.get("previousNativeLeaseValidUntil").isJsonNull()) ? null : Long.valueOf(m66339b(jsonObject, "previousNativeLeaseValidUntil"));
        if (!jsonObject.has("nativeResidualMs") || jsonObject.get("nativeResidualMs").isJsonNull()) {
            j10 = jM66339b;
            j11 = jM66339b2;
            bool = boolM66338a3;
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(m66339b(jsonObject, "nativeResidualMs"));
            j10 = jM66339b;
            bool = boolM66338a3;
            j11 = jM66339b2;
        }
        return new WaExitResult(phaseValueOf, phaseValueOf2, phaseValueOf3, waErrorCodeValueOf, waErrorCodeValueOf2, z10, phaseValueOf4, strM66340c3, strM66340c4, asLong, boolM66338a, boolM66338a2, j10, j11, strM66340c5, bool, boolM66338a4, lValueOf2, lValueOf);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66343a(C12058f c12058f) {
        synchronized (C12056d.class) {
            m66347b(c12058f);
        }
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66336a(String str, Exception exc) {
        return new WaException(WaErrorCode.INTERNAL, str, false, 0L, exc);
    }
}
