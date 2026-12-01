package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.baidu.p055ar.C3007c0;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12088a0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12092c0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12093d;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12125t;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12095e;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12123s;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12133x;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import p015ak.C0268f;
import p015ak.C0284j;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12055c {

    /* JADX INFO: renamed from: a */
    public final WaEnvironment f68914a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12095e f68915b;

    /* JADX INFO: renamed from: c */
    public final C12053a f68916c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12054b f68917d;

    /* JADX INFO: renamed from: e */
    public final WaDiagnostics f68918e;

    /* JADX INFO: renamed from: f */
    public final Context f68919f;

    /* JADX INFO: renamed from: g */
    public final int f68920g;

    /* JADX INFO: renamed from: h */
    public final String f68921h;

    /* JADX INFO: renamed from: j */
    public volatile boolean f68923j;

    /* JADX INFO: renamed from: l */
    public final InterfaceC12133x f68925l;

    /* JADX INFO: renamed from: m */
    public volatile long f68926m;

    /* JADX INFO: renamed from: n */
    public volatile long f68927n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f68928o;

    /* JADX INFO: renamed from: p */
    public volatile boolean f68929p;

    /* JADX INFO: renamed from: q */
    public volatile boolean f68930q;

    /* JADX INFO: renamed from: r */
    public JsonObject f68931r;

    /* JADX INFO: renamed from: s */
    public JsonObject f68932s;

    /* JADX INFO: renamed from: t */
    public JsonObject f68933t;

    /* JADX INFO: renamed from: i */
    public final C12125t f68922i = new C12125t(new InterfaceC12123s() { // from class: ak.t1
        @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12123s
        /* JADX INFO: renamed from: a */
        public final long mo1247a() {
            return System.currentTimeMillis();
        }
    }, new C0268f());

    /* JADX INFO: renamed from: k */
    public final Object f68924k = new Object();

    public C12055c(Context context, final WaEnvironment waEnvironment, WaDiagnostics waDiagnostics) {
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f68919f = context;
        this.f68914a = waEnvironment;
        this.f68918e = waDiagnostics;
        this.f68920g = 2;
        this.f68925l = new C0284j();
        this.f68921h = WaInstallationIdentity.getOrCreate(context).clientDeviceId;
        this.f68923j = context.getSharedPreferences("watchchat_wa_lifecycle_" + waEnvironment.name(), 0).getBoolean("v2_seen", false);
        this.f68928o = context.getSharedPreferences("watchchat_wa_lifecycle_" + waEnvironment.name(), 0).getBoolean("native_v4_seen", false);
        this.f68929p = context.getSharedPreferences("watchchat_wa_lifecycle_" + waEnvironment.name(), 0).getBoolean("native_extended_seen", false);
        this.f68930q = context.getSharedPreferences("watchchat_wa_lifecycle_" + waEnvironment.name(), 0).getBoolean("native_no_renewal_seen", false);
        this.f68915b = new InterfaceC12095e() { // from class: ak.u1
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12095e
            /* JADX INFO: renamed from: a */
            public final JsonObject mo1253a(String str, String str2, JsonObject jsonObject, String str3) {
                return this.f1124a.m66277a(str, str2, jsonObject, str3);
            }
        };
        this.f68916c = new C12053a(this, waEnvironment);
        this.f68917d = new InterfaceC12054b() { // from class: ak.v1
            @Override // com.watchchat.whatsapp.sdk.InterfaceC12054b
            /* JADX INFO: renamed from: a */
            public final String mo1254a(WaTypes.AccountSlot accountSlot, JsonObject jsonObject) {
                return this.f1127a.m66279a(waEnvironment, accountSlot, jsonObject);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:284:0x0381  */
    /* JADX WARN: Code duplicated, block: B:286:0x038d  */
    /* JADX INFO: renamed from: a */
    public final JsonObject m66277a(String str, String str2, JsonObject jsonObject, String str3) throws Throwable {
        long j10;
        HttpsURLConnection httpsURLConnection;
        int i10;
        WaDiagnostics waDiagnostics;
        boolean z10;
        long j11;
        WaErrorCode waErrorCode;
        long jNanoTime = System.nanoTime();
        String headerField = "";
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) URI.create(this.f68914a.origin()).resolve(str2).toURL().openConnection();
                try {
                    httpsURLConnection.setConnectTimeout(5000);
                    httpsURLConnection.setReadTimeout(5000);
                    httpsURLConnection.setInstanceFollowRedirects(false);
                    httpsURLConnection.setRequestMethod(str);
                    httpsURLConnection.setRequestProperty("X-SDK-Platform", HttpConstants.OS_TYPE_VALUE);
                    httpsURLConnection.setRequestProperty("X-SDK-Version", WhatsAppSdk.version());
                    httpsURLConnection.setRequestProperty("X-WatchChat-Android-Authorization-Version", "6");
                    boolean zStartsWith = str2.startsWith("/api/v3/android/whatsapp/independent-reauthorizations-v2/");
                    if (zStartsWith) {
                        z10 = true;
                    } else {
                        try {
                            if (str2.startsWith("/api/v3/android/whatsapp/independent-reauthorizations/")) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } catch (WaException e10) {
                            e = e10;
                            throw e;
                        } catch (IOException e11) {
                            e = e11;
                            throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                        } catch (RuntimeException e12) {
                            e = e12;
                            throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                        } catch (Throwable th2) {
                            th = th2;
                            headerField = "";
                            i10 = 0;
                            httpsURLConnection = httpsURLConnection;
                            j10 = 1000000;
                            waDiagnostics = this.f68918e;
                            if (waDiagnostics != null) {
                                waDiagnostics.recordHttp(headerField, i10, (System.nanoTime() - jNanoTime) / j10, null);
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                    j10 = 1000000;
                    try {
                        httpsURLConnection.setRequestProperty("X-Account-Lifecycle-Version", (str2.startsWith("/api/v2/") || z10) ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1");
                        httpsURLConnection.setRequestProperty("Cache-Control", "no-store");
                        if (z10) {
                            try {
                                try {
                                    httpsURLConnection.setRequestProperty("X-WatchChat-Android-Independent-Authorization-Version", zStartsWith ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1");
                                    httpsURLConnection.setRequestProperty("X-Request-Id", UUID.randomUUID().toString());
                                } catch (Throwable th3) {
                                    th = th3;
                                    headerField = "";
                                    i10 = 0;
                                    httpsURLConnection = httpsURLConnection;
                                    waDiagnostics = this.f68918e;
                                    if (waDiagnostics != null) {
                                        waDiagnostics.recordHttp(headerField, i10, (System.nanoTime() - jNanoTime) / j10, null);
                                    }
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    throw th;
                                }
                            } catch (WaException e13) {
                                e = e13;
                                throw e;
                            } catch (IOException e14) {
                                e = e14;
                                throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                            } catch (RuntimeException e15) {
                                e = e15;
                                throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                            }
                        }
                        httpsURLConnection.setRequestProperty("Accept", "application/json");
                        httpsURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                        if (str3 != null) {
                            httpsURLConnection.setRequestProperty("Authorization", "Bearer ".concat(str3));
                        }
                        if (jsonObject != null) {
                            byte[] bytes = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
                            if (bytes.length > (zStartsWith ? 65536 : 16384)) {
                                try {
                                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                                } catch (WaException e16) {
                                    e = e16;
                                    httpsURLConnection = httpsURLConnection;
                                    throw e;
                                } catch (IOException e17) {
                                    e = e17;
                                    httpsURLConnection = httpsURLConnection;
                                    throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                } catch (RuntimeException e18) {
                                    e = e18;
                                    httpsURLConnection = httpsURLConnection;
                                    throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                }
                            }
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setFixedLengthStreamingMode(bytes.length);
                            OutputStream outputStream = httpsURLConnection.getOutputStream();
                            try {
                                outputStream.write(bytes);
                                outputStream.close();
                            } catch (Throwable th4) {
                                if (outputStream == null) {
                                    throw th4;
                                }
                                try {
                                    outputStream.close();
                                    throw th4;
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                    throw th4;
                                }
                            }
                        }
                        int responseCode = httpsURLConnection.getResponseCode();
                        try {
                            headerField = httpsURLConnection.getHeaderField("X-Request-Id");
                            if (z10) {
                                try {
                                    try {
                                        C12125t c12125t = this.f68922i;
                                        j11 = 0;
                                        long headerFieldDate = httpsURLConnection.getHeaderFieldDate("Date", -1L);
                                        try {
                                            synchronized (c12125t) {
                                                if (headerFieldDate > 0) {
                                                    c12125t.f69136c = headerFieldDate + 1000;
                                                    c12125t.f69137d = c12125t.f69135b.mo1247a();
                                                }
                                            }
                                        } catch (WaException e19) {
                                            e = e19;
                                            httpsURLConnection = httpsURLConnection;
                                            throw e;
                                        } catch (IOException e20) {
                                            e = e20;
                                            httpsURLConnection = httpsURLConnection;
                                            throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                        } catch (RuntimeException e21) {
                                            e = e21;
                                            httpsURLConnection = httpsURLConnection;
                                            throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        headerField = headerField;
                                        httpsURLConnection = httpsURLConnection;
                                        i10 = responseCode;
                                        waDiagnostics = this.f68918e;
                                        if (waDiagnostics != null) {
                                            waDiagnostics.recordHttp(headerField, i10, (System.nanoTime() - jNanoTime) / j10, null);
                                        }
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        throw th;
                                    }
                                } catch (WaException e22) {
                                    e = e22;
                                    throw e;
                                } catch (IOException e23) {
                                    e = e23;
                                    throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                } catch (RuntimeException e24) {
                                    e = e24;
                                    throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                }
                            } else {
                                j11 = 0;
                            }
                            if (!z10 && str2.endsWith("/capabilities") && (responseCode == 404 || responseCode == 503)) {
                                WaDiagnostics waDiagnostics2 = this.f68918e;
                                if (waDiagnostics2 != null) {
                                    waDiagnostics2.recordHttp(headerField, responseCode, (System.nanoTime() - jNanoTime) / 1000000, null);
                                }
                                httpsURLConnection.disconnect();
                                return null;
                            }
                            httpsURLConnection = httpsURLConnection;
                            try {
                                try {
                                    InputStream errorStream = responseCode >= 400 ? httpsURLConnection.getErrorStream() : httpsURLConnection.getInputStream();
                                    if (errorStream == null) {
                                        throw new IOException("missing lifecycle response");
                                    }
                                    try {
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        byte[] bArr = new byte[2048];
                                        while (true) {
                                            int i11 = errorStream.read(bArr);
                                            if (i11 == -1) {
                                                JsonObject asJsonObject = JsonParser.parseString(byteArrayOutputStream.toString("UTF-8")).getAsJsonObject();
                                                errorStream.close();
                                                if (responseCode == 200 && m66266b(asJsonObject, "ok")) {
                                                    if (asJsonObject.has("data") && asJsonObject.get("data").isJsonObject()) {
                                                        JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("data");
                                                        WaDiagnostics waDiagnostics3 = this.f68918e;
                                                        if (waDiagnostics3 != null) {
                                                            waDiagnostics3.recordHttp(headerField, responseCode, (System.nanoTime() - jNanoTime) / 1000000, null);
                                                        }
                                                        httpsURLConnection.disconnect();
                                                        return asJsonObject2;
                                                    }
                                                    try {
                                                        throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                                                    } catch (WaException e25) {
                                                        e = e25;
                                                        throw e;
                                                    } catch (IOException e26) {
                                                        e = e26;
                                                        throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                                    } catch (RuntimeException e27) {
                                                        e = e27;
                                                        throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                                                    }
                                                }
                                                if (zStartsWith && ((str2.endsWith("/challenges") || str2.endsWith("/rebind-preflights")) && m66264a(responseCode, asJsonObject, jsonObject))) {
                                                    throw new WaException(WaErrorCode.NOT_READY, "admission_controlled_rebind_required", false, 0L, new C12093d());
                                                }
                                                WaException waExceptionM66262a = m66262a(responseCode, asJsonObject);
                                                if (waExceptionM66262a != null) {
                                                    throw waExceptionM66262a;
                                                }
                                                String strM66269f = (asJsonObject.has(C11869f.f67394U) && asJsonObject.get(C11869f.f67394U).isJsonObject()) ? m66269f(asJsonObject.getAsJsonObject(C11869f.f67394U), "code") : "";
                                                boolean z11 = responseCode == 429 || responseCode >= 500;
                                                if (z11) {
                                                    waErrorCode = responseCode == 429 ? WaErrorCode.RATE_LIMITED : WaErrorCode.NETWORK;
                                                } else {
                                                    waErrorCode = WaErrorCode.UNAUTHORIZED;
                                                }
                                                if ("lifecycle_not_ready".equals(strM66269f) || "lifecycle_v2_unavailable".equals(strM66269f) || "lifecycle_upgrade_required".equals(strM66269f)) {
                                                    waErrorCode = WaErrorCode.NOT_READY;
                                                }
                                                WaErrorCode waErrorCode2 = waErrorCode;
                                                if (!strM66269f.matches("[a-z_]{1,80}")) {
                                                    strM66269f = "lifecycle_request_rejected";
                                                }
                                                throw new WaException(waErrorCode2, strM66269f, z11, z11 ? 3000L : j11, null);
                                            }
                                            if (byteArrayOutputStream.size() > (zStartsWith ? 65536 : 16384) - i11) {
                                                throw new IOException("response too large");
                                            }
                                            byteArrayOutputStream.write(bArr, 0, i11);
                                        }
                                    } catch (Throwable th7) {
                                        try {
                                            errorStream.close();
                                        } catch (Throwable th8) {
                                            th7.addSuppressed(th8);
                                        }
                                        throw th7;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    headerField = headerField;
                                    i10 = responseCode;
                                    waDiagnostics = this.f68918e;
                                    if (waDiagnostics != null) {
                                        waDiagnostics.recordHttp(headerField, i10, (System.nanoTime() - jNanoTime) / j10, null);
                                    }
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    throw th;
                                }
                            } catch (WaException e28) {
                                e = e28;
                                throw e;
                            } catch (IOException e29) {
                                e = e29;
                                throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                            } catch (RuntimeException e30) {
                                e = e30;
                                throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                            }
                        } catch (WaException e31) {
                            e = e31;
                            httpsURLConnection = httpsURLConnection;
                        } catch (IOException e32) {
                            e = e32;
                            httpsURLConnection = httpsURLConnection;
                        } catch (RuntimeException e33) {
                            e = e33;
                            httpsURLConnection = httpsURLConnection;
                        } catch (Throwable th10) {
                            th = th10;
                            httpsURLConnection = httpsURLConnection;
                        }
                    } catch (WaException e34) {
                        e = e34;
                        httpsURLConnection = httpsURLConnection;
                    } catch (IOException e35) {
                        e = e35;
                        throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                    } catch (RuntimeException e36) {
                        e = e36;
                        throw new WaException(WaErrorCode.NETWORK, "lifecycle request failed", true, 3000L, null);
                    } catch (Throwable th11) {
                        th = th11;
                        i10 = 0;
                        waDiagnostics = this.f68918e;
                        if (waDiagnostics != null) {
                            waDiagnostics.recordHttp(headerField, i10, (System.nanoTime() - jNanoTime) / j10, null);
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (WaException e37) {
                    e = e37;
                    httpsURLConnection = httpsURLConnection;
                } catch (IOException e38) {
                    e = e38;
                } catch (RuntimeException e39) {
                    e = e39;
                } catch (Throwable th12) {
                    th = th12;
                    j10 = 1000000;
                }
            } catch (Throwable th13) {
                th = th13;
                httpsURLConnection = null;
                i10 = 0;
                waDiagnostics = this.f68918e;
                if (waDiagnostics != null) {
                    waDiagnostics.recordHttp(headerField, i10, (System.nanoTime() - jNanoTime) / j10, null);
                }
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                throw th;
            }
        } catch (WaException e40) {
            e = e40;
        } catch (IOException e41) {
            e = e41;
        } catch (RuntimeException e42) {
            e = e42;
        } catch (Throwable th14) {
            th = th14;
            j10 = 1000000;
            httpsURLConnection = null;
            i10 = 0;
            waDiagnostics = this.f68918e;
            if (waDiagnostics != null) {
                waDiagnostics.recordHttp(headerField, i10, (System.nanoTime() - jNanoTime) / j10, null);
            }
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final JsonObject m66284b(WaTypes.AccountSlot accountSlot, String str) throws Throwable {
        if (this.f68920g != 2) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
            return null;
        }
        if (!m66288b()) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
            return null;
        }
        JsonObject jsonObjectM66274a = m66274a(accountSlot, str);
        if (m66266b(jsonObjectM66274a, "cleanupRequired")) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "account_reset_required");
            return null;
        }
        String strM66269f = m66269f(jsonObjectM66274a, "client_device_id");
        if (strM66269f.isEmpty()) {
            JsonObject jsonObjectM66286b = m66286b("POST", "contexts", m66275a("status"), str);
            m66280a(jsonObjectM66286b, accountSlot, "status", false);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("contextId", m66269f(jsonObjectM66286b, "id"));
            jsonObject.add("proof", this.f68916c.m66260a(accountSlot, null, jsonObjectM66286b));
            JsonObject jsonObjectM66286b2 = m66286b("POST", "instances", jsonObject, str);
            if (!this.f68921h.equals(m66269f(jsonObjectM66286b2, "client_device_id")) || m66268d(jsonObjectM66286b2, "accountLifecycleVersion") != 2 || !m66269f(jsonObjectM66286b, "accountEpoch").equals(m66269f(jsonObjectM66286b2, "accountEpoch")) || !m66269f(jsonObjectM66286b, "installationGeneration").equals(m66269f(jsonObjectM66286b2, "installationGeneration")) || !m66266b(jsonObjectM66286b2, "accountPreserved") || !m66266b(jsonObjectM66286b2, "entitlementPreserved")) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                return null;
            }
            jsonObjectM66274a = m66274a(accountSlot, str);
            strM66269f = m66269f(jsonObjectM66274a, "client_device_id");
        }
        if (!this.f68921h.equals(strM66269f) || m66266b(jsonObjectM66274a, "serverCompleted")) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        JsonElement jsonElement = jsonObjectM66274a.get("accountSlot");
        if (jsonElement == null) {
            if (m66291d() != null) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                return null;
            }
        } else if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString() || !accountSlot.slotId.equals(jsonElement.getAsString())) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        return jsonObjectM66274a;
    }

    /* JADX INFO: renamed from: c */
    public final JsonObject m66290c(WaTypes.AccountSlot accountSlot, String str) throws Throwable {
        JsonObject jsonObjectM66286b = m66286b("POST", "contexts", m66275a("status"), str);
        m66280a(jsonObjectM66286b, accountSlot, "status", false);
        if ((!jsonObjectM66286b.has("sdkPlatform") || HttpConstants.OS_TYPE_VALUE.equals(m66269f(jsonObjectM66286b, "sdkPlatform"))) && (!jsonObjectM66286b.has("client_device_id") || jsonObjectM66286b.get("client_device_id").isJsonNull() || m66265a(jsonObjectM66286b.get("client_device_id")))) {
            return jsonObjectM66286b;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final JsonObject m66291d() {
        JsonObject jsonObjectDeepCopy;
        synchronized (this.f68924k) {
            try {
                if (this.f68928o && this.f68932s == null && !m66288b()) {
                    throw new WaException(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                }
                JsonObject jsonObject = this.f68932s;
                jsonObjectDeepCopy = jsonObject == null ? null : jsonObject.deepCopy();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jsonObjectDeepCopy;
    }

    /* JADX INFO: renamed from: e */
    public final JsonObject m66293e(JsonObject jsonObject, String str) {
        JsonObject jsonObjectM66285b = m66285b("reset", jsonObject.getAsJsonObject("request"), str);
        if (!m66269f(jsonObjectM66285b, "resetId").matches("[a-f0-9-]{36}") || !"completed".equals(m66269f(jsonObjectM66285b, "serverStatus")) || !m66266b(jsonObjectM66285b, "entitlementPreserved") || !m66266b(jsonObjectM66285b, "originalExpiryPreserved")) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        if (this.f68920g != 2 || m66268d(jsonObject.getAsJsonObject("request").getAsJsonObject("proof"), C11807bt.f67027aK) != 2 || !jsonObjectM66285b.has("claimCode")) {
            return jsonObjectM66285b;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m66294f() throws Throwable {
        WaErrorCode waErrorCode;
        String str;
        boolean z10;
        JsonObject jsonObjectM66488a;
        JsonObject jsonObjectDeepCopy;
        boolean z11;
        JsonObject jsonObjectM66488a2 = null;
        JsonObject jsonObjectM66286b = m66286b("GET", "capabilities", null, null);
        if (jsonObjectM66286b != null && !m66295g().equals(m66269f(jsonObjectM66286b, "environment"))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return false;
        }
        boolean z12 = jsonObjectM66286b != null && m66266b(jsonObjectM66286b, "available") && m66268d(jsonObjectM66286b, "accountLifecycleVersion") == ((long) this.f68920g) && m66295g().equals(m66269f(jsonObjectM66286b, "environment"));
        if (this.f68920g == 2) {
            if (jsonObjectM66286b != null && jsonObjectM66286b.has("accountLifecycleVersions") && jsonObjectM66286b.get("accountLifecycleVersions").isJsonArray()) {
                z11 = false;
                for (JsonElement jsonElement : jsonObjectM66286b.getAsJsonArray("accountLifecycleVersions")) {
                    if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber() && jsonElement.getAsInt() == 2) {
                        z11 = true;
                    }
                }
            } else {
                z11 = false;
            }
            z12 = z12 && z11 && HttpConstants.OS_TYPE_VALUE.equals(m66269f(jsonObjectM66286b, "sdkPlatform")) && m66268d(jsonObjectM66286b, "installationIdVersion") == 1 && m66266b(jsonObjectM66286b, "noCodeHandover") && m66268d(jsonObjectM66286b, "nativeIdentityVersion") == 3 && "client_device_id".equals(m66269f(jsonObjectM66286b, "clientDeviceIdField")) && "WC-ANDROID-ACCOUNT-LIFECYCLE-V2".equals(m66269f(jsonObjectM66286b, "installationClaimProof")) && "android-installation-lifecycle-v2.1".equals(m66269f(jsonObjectM66286b, "contractRevision"));
            if (!z12) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                return false;
            }
        }
        if (z12) {
            if (jsonObjectM66286b.has("platforms") && jsonObjectM66286b.get("platforms").isJsonArray()) {
                Iterator<JsonElement> it = jsonObjectM66286b.getAsJsonArray("platforms").iterator();
                z10 = false;
                while (it.hasNext()) {
                    if ("whatsapp".equals(it.next().getAsString())) {
                        z10 = true;
                    }
                }
            } else {
                z10 = false;
            }
            if (z10) {
                if (jsonObjectM66286b.has("whatsappNativeLease")) {
                    JsonElement jsonElement2 = jsonObjectM66286b.get("whatsappNativeLease");
                    if (this.f68920g != 2 || !jsonElement2.isJsonObject()) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                        return false;
                    }
                    jsonObjectM66488a = AbstractC12088a0.m66488a(jsonElement2, "wa-lease-600000-120000-v1");
                    if (jsonObjectM66286b.has("whatsappNativeLeaseExtended")) {
                        jsonObjectM66488a = AbstractC12088a0.m66488a(jsonObjectM66286b.get("whatsappNativeLeaseExtended"), "wa-lease-3600000-900000-v1");
                    } else if (this.f68929p) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                        return false;
                    }
                } else {
                    if (this.f68928o || jsonObjectM66286b.has("whatsappNativeLeaseExtended") || jsonObjectM66286b.has("whatsappNativeNoRenewal")) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                        return false;
                    }
                    jsonObjectM66488a = null;
                }
                JsonElement jsonElement3 = jsonObjectM66286b.get("whatsappAuthorizationMode");
                if (jsonElement3 == null) {
                    jsonObjectDeepCopy = null;
                } else {
                    if (!jsonElement3.isJsonObject()) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                        return false;
                    }
                    JsonObject asJsonObject = jsonElement3.getAsJsonObject();
                    if (asJsonObject.entrySet().size() != 4 || !"wa-android-authorization-mode-v6.1".equals(AbstractC12088a0.m66489a(asJsonObject, "contractRevision")) || !AbstractC12088a0.m66490a("version", asJsonObject, "6") || !"wa-android-native-requirement-v1".equals(AbstractC12088a0.m66489a(asJsonObject, "requirementPolicyId")) || !"/api/v1/whatsapp/direct/authorization-mode".equals(AbstractC12088a0.m66489a(asJsonObject, "endpoint"))) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                        return false;
                    }
                    jsonObjectDeepCopy = asJsonObject.deepCopy();
                }
                if (jsonObjectDeepCopy != null && (this.f68920g != 2 || jsonObjectM66488a == null)) {
                    C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                    return false;
                }
                if (jsonObjectM66286b.has("whatsappNativeNoRenewal")) {
                    if (jsonObjectM66488a == null || !"wa-lease-3600000-900000-v1".equals(m66269f(jsonObjectM66488a, "policyId"))) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                        return false;
                    }
                    jsonObjectM66488a2 = AbstractC12088a0.m66488a(jsonObjectM66286b.get("whatsappNativeNoRenewal"), this.f68914a == WaEnvironment.PRODUCTION ? "wa-production-no-renewal-v1" : "wa-test-no-renewal-v1");
                } else if (this.f68930q) {
                    C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                    return false;
                }
                this.f68923j = true;
                if (jsonObjectM66488a != null) {
                    this.f68928o = true;
                }
                if (jsonObjectM66488a != null && "wa-lease-3600000-900000-v1".equals(m66269f(jsonObjectM66488a, "policyId"))) {
                    this.f68929p = true;
                }
                if (jsonObjectM66488a2 != null) {
                    this.f68930q = true;
                }
                Context context = this.f68919f;
                if (context != null) {
                    if (!context.getSharedPreferences("watchchat_wa_lifecycle_" + this.f68914a.name(), 0).edit().putBoolean(C11807bt.f67027aK + this.f68920g + "_seen", true).putBoolean("native_v4_seen", this.f68928o).putBoolean("native_extended_seen", this.f68929p).putBoolean("native_no_renewal_seen", this.f68930q).commit()) {
                        C0315s1.m1252a(WaErrorCode.INTERNAL, "cannot persist protocol boundary");
                        return false;
                    }
                }
                this.f68932s = jsonObjectM66488a;
                this.f68931r = jsonObjectM66488a2;
                this.f68933t = jsonObjectDeepCopy;
                long jMo1248a = this.f68925l.mo1248a();
                this.f68927n = jMo1248a;
                this.f68926m = jMo1248a > 9223372036854745807L ? Long.MAX_VALUE : jMo1248a + 30000;
                return z12;
            }
            waErrorCode = WaErrorCode.NOT_READY;
            str = "WhatsApp lifecycle service not enabled";
        } else {
            if (!this.f68923j) {
                return z12;
            }
            waErrorCode = WaErrorCode.NOT_READY;
            str = "lifecycle service temporarily unavailable";
        }
        C0315s1.m1252a(waErrorCode, str);
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final String m66295g() {
        return this.f68914a == WaEnvironment.TEST ? "test" : "production";
    }

    /* JADX INFO: renamed from: d */
    public static long m66268d(JsonObject jsonObject, String str) {
        try {
            return jsonObject.get(str).getAsLong();
        } catch (RuntimeException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public final JsonObject m66289c() {
        JsonObject jsonObject;
        C12125t c12125t = this.f68922i;
        synchronized (c12125t) {
            long jMo1247a = c12125t.f69135b.mo1247a();
            if (c12125t.f69136c < 0 || jMo1247a < c12125t.f69137d) {
                throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_CLOCK");
            }
            jsonObject = new JsonObject();
            jsonObject.addProperty("serverTimeMs", Long.valueOf(c12125t.f69136c));
            jsonObject.addProperty("sampledAtElapsedMs", Long.valueOf(c12125t.f69137d));
        }
        return jsonObject;
    }

    /* JADX INFO: renamed from: c */
    public static String m66267c(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString() && jsonElement.getAsString().matches("[1-9][0-9]{0,19}")) {
            return jsonElement.getAsString();
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final JsonObject m66292e() {
        JsonObject jsonObjectDeepCopy;
        synchronized (this.f68924k) {
            JsonObject jsonObject = this.f68931r;
            jsonObjectDeepCopy = jsonObject == null ? null : jsonObject.deepCopy();
        }
        return jsonObjectDeepCopy;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m66266b(JsonObject jsonObject, String str) {
        try {
            return jsonObject.get(str).getAsBoolean();
        } catch (RuntimeException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m66288b() {
        long jMo1248a = this.f68925l.mo1248a();
        if (jMo1248a >= this.f68927n && this.f68926m > jMo1248a) {
            return true;
        }
        synchronized (this.f68924k) {
            try {
                long jMo1248a2 = this.f68925l.mo1248a();
                if (jMo1248a2 >= this.f68927n && this.f68926m > jMo1248a2) {
                    return true;
                }
                return m66283a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final JsonObject m66286b(String str, String str2, JsonObject jsonObject, String str3) throws Throwable {
        Throwable th2;
        WaDiagnostics waDiagnostics;
        long jNanoTime = System.nanoTime();
        RuntimeException runtimeException = null;
        try {
            JsonObject jsonObjectMo1253a = this.f68915b.mo1253a(str, "/api/v" + this.f68920g + "/android/accounts/" + str2, jsonObject, str3);
            WaDiagnostics waDiagnostics2 = this.f68918e;
            if (waDiagnostics2 != null) {
                waDiagnostics2.record(WaDiagnostics.Event.AUTHORIZATION, null, null, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, false);
            }
            return jsonObjectMo1253a;
        } catch (RuntimeException e10) {
            runtimeException = e10;
            try {
                throw runtimeException;
            } catch (Throwable th3) {
                th = th3;
                th2 = th;
                waDiagnostics = this.f68918e;
                if (waDiagnostics != null) {
                    throw th2;
                }
                waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, null, runtimeException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, false);
                throw th2;
            }
        } catch (Throwable th4) {
            th = th4;
            th2 = th;
            waDiagnostics = this.f68918e;
            if (waDiagnostics != null) {
                throw th2;
            }
            waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, null, runtimeException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, false);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final JsonObject m66285b(String str, JsonObject jsonObject, String str2) {
        int iM66268d = (jsonObject == null || !jsonObject.has("proof")) ? this.f68920g : (int) m66268d(jsonObject.getAsJsonObject("proof"), C11807bt.f67027aK);
        if (iM66268d == 0) {
            iM66268d = this.f68920g;
        }
        if (iM66268d != 1 && iM66268d != 2) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        if (iM66268d == this.f68920g) {
            return m66286b("POST", str, jsonObject, str2);
        }
        return this.f68915b.mo1253a("POST", "/api/v" + iM66268d + "/android/accounts/" + str, jsonObject, str2);
    }

    /* JADX INFO: renamed from: b */
    public final void m66287b(WaTypes.AccountSlot accountSlot, JsonObject jsonObject) {
        m66282a(accountSlot, jsonObject, false);
        String[] strArr = {"client_device_id", "oldClientDeviceId"};
        for (int i10 = 0; i10 < 2; i10++) {
            String str = strArr[i10];
            if (jsonObject.has(str)) {
                JsonElement jsonElement = jsonObject.get(str);
                if (!jsonElement.isJsonNull() && (!m66265a(jsonElement) || (this.f68920g == 2 && !this.f68921h.equals(jsonElement.getAsString())))) {
                    C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                    return;
                }
            }
        }
        if (jsonObject.has("client_device_id") && jsonObject.has("oldClientDeviceId") && !jsonObject.get("client_device_id").equals(jsonObject.get("oldClientDeviceId"))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m66269f(JsonObject jsonObject, String str) {
        try {
            return jsonObject.get(str).getAsString();
        } catch (RuntimeException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66283a() {
        boolean zM66294f;
        synchronized (this.f68924k) {
            this.f68926m = 0L;
            this.f68932s = null;
            this.f68931r = null;
            this.f68933t = null;
            zM66294f = m66294f();
        }
        return zM66294f;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66275a(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("purpose", str);
        jsonObject.addProperty("platform", "whatsapp");
        jsonObject.addProperty("environment", m66295g());
        if (this.f68920g == 2) {
            jsonObject.addProperty("client_device_id", this.f68921h);
            jsonObject.addProperty("sdkVersion", WhatsAppSdk.version());
        }
        return jsonObject;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66274a(WaTypes.AccountSlot accountSlot, String str) throws Throwable {
        String str2;
        if (this.f68920g == 2) {
            str2 = "&client_device_id=" + this.f68921h;
        } else {
            str2 = "";
        }
        JsonObject jsonObjectM66286b = m66286b("GET", "state?platform=whatsapp".concat(str2), null, str);
        if (accountSlot.partnerId.equals(m66269f(jsonObjectM66286b, "partnerId")) && accountSlot.appId.equals(m66269f(jsonObjectM66286b, "appId")) && accountSlot.deviceMac.equals(m66269f(jsonObjectM66286b, "deviceMac")) && accountSlot.serverSn.equals(m66269f(jsonObjectM66286b, "sn")) && "whatsapp".equals(m66269f(jsonObjectM66286b, "platform")) && HttpConstants.OS_TYPE_VALUE.equals(m66269f(jsonObjectM66286b, "sdkPlatform")) && m66295g().equals(m66269f(jsonObjectM66286b, "environment")) && m66269f(jsonObjectM66286b, "accountEpoch").matches("[1-9][0-9]{0,19}") && m66269f(jsonObjectM66286b, "installationGeneration").matches("[1-9][0-9]{0,19}")) {
            return jsonObjectM66286b;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66278a(String str, String str2, String str3, String str4, WaTypes.AccountSlot accountSlot, boolean z10) {
        JsonObject jsonObjectM66260a;
        if (this.f68920g == 2 && str4 != null && !str4.isEmpty()) {
            C0315s1.m1252a(WaErrorCode.INVALID_ARGUMENT, "Use normal login after completed handover; registration/claim codes are not accepted by lifecycle v2");
            return null;
        }
        JsonObject jsonObjectM66275a = m66275a("claim");
        jsonObjectM66275a.addProperty("appId", str);
        jsonObjectM66275a.addProperty("mac", str2);
        jsonObjectM66275a.addProperty("channel", str3);
        JsonObject jsonObjectM66286b = m66286b("POST", "contexts", jsonObjectM66275a, null);
        WaTypes.AccountSlot accountSlotM66263a = m66263a(jsonObjectM66286b);
        if (accountSlotM66263a.appId.equals(str) && accountSlotM66263a.deviceMac.equals(str2)) {
            m66280a(jsonObjectM66286b, accountSlotM66263a, "claim", false);
            if (this.f68920g == 1 && m66266b(jsonObjectM66286b, "claimRequired") && (str4 == null || !str4.matches("wci1_[A-Za-z0-9_-]{43}"))) {
                C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "installation_claim_required");
                return null;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("contextId", m66269f(jsonObjectM66286b, "id"));
            boolean zM66266b = m66266b(jsonObjectM66286b, this.f68920g == 2 ? "reenrollmentRequired" : "claimRequired");
            if (z10 && !zM66266b) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                return null;
            }
            C12053a c12053a = this.f68916c;
            if (z10) {
                c12053a.getClass();
                JsonObject jsonObjectDeepCopy = jsonObjectM66286b.deepCopy();
                jsonObjectDeepCopy.addProperty("releaseTemporaryClaimState", Boolean.TRUE);
                jsonObjectM66260a = AbstractC12092c0.m66505a(c12053a.f68913b.f68919f, c12053a.f68912a, accountSlotM66263a, null, jsonObjectDeepCopy);
            } else {
                jsonObjectM66260a = c12053a.m66260a(accountSlotM66263a, zM66266b ? null : accountSlot, jsonObjectM66286b);
            }
            jsonObject.add("proof", jsonObjectM66260a);
            if (this.f68920g == 1 && str4 != null && str4.matches("wci1_[A-Za-z0-9_-]{43}")) {
                jsonObject.addProperty("claimCode", str4);
            }
            JsonObject jsonObjectM66286b2 = m66286b("POST", "claim", jsonObject, null);
            if (!accountSlotM66263a.slotId.equals(m66269f(jsonObjectM66286b2, "accountSlot")) || !m66269f(jsonObjectM66286b, "accountEpoch").equals(m66269f(jsonObjectM66286b2, "accountEpoch")) || !m66269f(jsonObjectM66286b, "installationGeneration").equals(m66269f(jsonObjectM66286b2, "installationGeneration")) || !m66266b(jsonObjectM66286b2, "requiresPlatformPermit")) {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                return null;
            }
            if (this.f68920g != 2 || (this.f68921h.equals(m66269f(jsonObjectM66286b2, "client_device_id")) && m66268d(jsonObjectM66286b2, "accountLifecycleVersion") == 2 && !jsonObjectM66286b2.has("claimCode"))) {
                return jsonObjectM66286b2;
            }
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66271a(WaTypes.AccountSlot accountSlot, JsonObject jsonObject, JsonObject jsonObject2) {
        if (!jsonObject.has("cleanupTarget") || !jsonObject.get("cleanupTarget").isJsonObject()) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "cleanup_target_unavailable_backend_upgrade_required");
            return null;
        }
        JsonObject asJsonObject = jsonObject.getAsJsonObject("cleanupTarget");
        if (!asJsonObject.has("version") || !asJsonObject.get("version").isJsonPrimitive() || !asJsonObject.get("version").getAsJsonPrimitive().isNumber() || !"1".equals(m66269f(asJsonObject, "version")) || !asJsonObject.has("serverCompleted") || !asJsonObject.get("serverCompleted").isJsonPrimitive() || !asJsonObject.get("serverCompleted").getAsJsonPrimitive().isBoolean() || !m66266b(asJsonObject, "serverCompleted") || !m66269f(asJsonObject, "resetId").matches("[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}") || ((!"handover".equals(m66269f(asJsonObject, "mode")) && !"logout".equals(m66269f(asJsonObject, "mode"))) || !"completed".equals(m66269f(asJsonObject, "serverStatus")))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        m66282a(accountSlot, asJsonObject, true);
        if (!m66267c(asJsonObject, "oldAccountEpoch").equals(m66267c(jsonObject2, "accountEpoch")) || !m66267c(asJsonObject, "oldInstallationGeneration").equals(m66267c(jsonObject2, "installationGeneration")) || !accountSlot.slotId.equals(m66269f(asJsonObject, "oldAccountSlot"))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        BigInteger bigInteger = new BigInteger(m66267c(asJsonObject, "oldAccountEpoch"));
        BigInteger bigInteger2 = new BigInteger(m66267c(asJsonObject, "oldInstallationGeneration"));
        BigInteger bigInteger3 = new BigInteger(m66267c(asJsonObject, "accountEpoch"));
        BigInteger bigInteger4 = new BigInteger(m66267c(asJsonObject, "installationGeneration"));
        BigInteger bigInteger5 = BigInteger.ONE;
        if (bigInteger3.equals(bigInteger.add(bigInteger5)) && (!"handover".equals(m66269f(asJsonObject, "mode")) ? bigInteger4.equals(bigInteger2) : bigInteger4.equals(bigInteger2.add(bigInteger5)))) {
            String[] strArr = {"bindingId", "customerId", "applicationId", "deviceId"};
            for (int i10 = 0; i10 < 4; i10++) {
                String str = strArr[i10];
                String strM66267c = m66267c(asJsonObject, str);
                if (jsonObject2.has(str) && !m66267c(jsonObject2, str).equals(strM66267c)) {
                    C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                    return null;
                }
            }
            if (asJsonObject.has("oldClientDeviceId") && jsonObject2.has("oldClientDeviceId")) {
                JsonElement jsonElement = asJsonObject.get("oldClientDeviceId");
                if (jsonElement.isJsonNull() || m66265a(jsonElement)) {
                    if (!jsonObject2.get("oldClientDeviceId").equals(jsonElement)) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                        return null;
                    }
                    JsonElement jsonElement2 = asJsonObject.get("client_device_id");
                    if (jsonElement2 != null && jsonElement2.equals(jsonElement) && (jsonElement.isJsonNull() || this.f68920g != 2 || this.f68921h.equals(jsonElement.getAsString()))) {
                        JsonObject jsonObject3 = new JsonObject();
                        String[] strArr2 = {"version", "resetId", "mode", "serverCompleted", "partnerId", "appId", "deviceMac", "sn", "platform", "sdkPlatform", "environment", "bindingId", "customerId", "applicationId", "deviceId", "oldAccountEpoch", "oldInstallationGeneration", "oldAccountSlot", "oldClientDeviceId", "client_device_id", "accountEpoch", "installationGeneration", "lifecycleVersion", "serverStatus", "clientStatus", "thirdPartyStatus", "entitlementExpiresAt", "newClaimRequired", "reenrollmentRequired", "nativeStopConfirmed", "rebindReady", "availableAt", "retryAfterMs", "forceRebindMode", "previousNativeLeaseMayRemain", "previousNativeLeaseUnbounded", "previousNativeLeaseValidUntil", "nativeResidualMs"};
                        for (int i11 = 0; i11 < 38; i11++) {
                            String str2 = strArr2[i11];
                            if (asJsonObject.has(str2)) {
                                jsonObject3.add(str2, asJsonObject.get(str2).deepCopy());
                            }
                        }
                        return jsonObject3;
                    }
                    C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                    return null;
                }
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                return null;
            }
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66264a(int i10, JsonObject jsonObject, JsonObject jsonObject2) {
        if (i10 == 409 && jsonObject != null && jsonObject2 != null && jsonObject.has(C11869f.f67394U) && jsonObject.get(C11869f.f67394U).isJsonObject()) {
            JsonObject asJsonObject = jsonObject.getAsJsonObject(C11869f.f67394U);
            if ("admission_controlled_rebind_required".equals(m66269f(asJsonObject, "code")) && asJsonObject.has("controlledRebind") && asJsonObject.get("controlledRebind").isJsonObject()) {
                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("controlledRebind");
                if (asJsonObject2.size() == 10 && "WC-ANDROID-ACCOUNT-LIFECYCLE-V2".equals(m66269f(asJsonObject2, "protocol")) && "/api/v2/android/accounts/contexts".equals(m66269f(asJsonObject2, "endpoint")) && "claim".equals(m66269f(asJsonObject2, "purpose")) && "1.0.5".equals(m66269f(asJsonObject2, "sdkVersion")) && "1.0.5".equals(m66269f(jsonObject2, "sdkVersion"))) {
                    String[] strArr = {"environment", "appId", "client_device_id"};
                    for (int i11 = 0; i11 < 3; i11++) {
                        String str = strArr[i11];
                        if (m66269f(jsonObject2, str).isEmpty() || !m66269f(jsonObject2, str).equals(m66269f(asJsonObject2, str))) {
                            return false;
                        }
                    }
                    if (!m66269f(jsonObject2, "mac").isEmpty() && m66269f(jsonObject2, "mac").equals(m66269f(asJsonObject2, "deviceMac")) && asJsonObject2.has("freshContextRequired") && asJsonObject2.get("freshContextRequired").isJsonPrimitive() && asJsonObject2.getAsJsonPrimitive("freshContextRequired").isBoolean() && asJsonObject2.get("freshContextRequired").getAsBoolean() && asJsonObject2.has("oldPhysicalStopConfirmed") && asJsonObject2.get("oldPhysicalStopConfirmed").isJsonPrimitive() && asJsonObject2.getAsJsonPrimitive("oldPhysicalStopConfirmed").isBoolean() && !asJsonObject2.get("oldPhysicalStopConfirmed").getAsBoolean()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m66281a(JsonObject jsonObject, String str) {
        JsonObject jsonObjectM66285b = m66285b("ack", jsonObject.getAsJsonObject("request"), null);
        if (m66266b(jsonObjectM66285b, "accepted") && str.equals(m66269f(jsonObjectM66285b, "resetId")) && m66266b(jsonObjectM66285b, "appliesToOldGenerationOnly")) {
            return;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66276a(String str, JsonObject jsonObject, String str2) {
        if (str.matches("(contexts|prepare|commit|results|credential-recoveries|client-reports|capabilities\\?appId=[A-Za-z0-9%_.-]+&deviceMac=[0-9A-F]{12})")) {
            return this.f68915b.mo1253a(jsonObject == null ? "GET" : "POST", "/api/v3/android/whatsapp/independent-reauthorizations/".concat(str), jsonObject, str2);
        }
        C16412h0.m82600a("independent endpoint");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String m66279a(WaEnvironment waEnvironment, WaTypes.AccountSlot accountSlot, JsonObject jsonObject) {
        return AbstractC12092c0.m66506a(this.f68919f, waEnvironment, accountSlot, jsonObject);
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66262a(int i10, JsonObject jsonObject) {
        if (i10 != 409 || jsonObject == null || !jsonObject.has(C11869f.f67394U) || !jsonObject.get(C11869f.f67394U).isJsonObject()) {
            return null;
        }
        JsonObject asJsonObject = jsonObject.getAsJsonObject(C11869f.f67394U);
        if (!"native_lease_handover_pending".equals(m66269f(asJsonObject, "code"))) {
            return null;
        }
        long jM66268d = m66268d(asJsonObject, "retryAfterMs");
        if (jM66268d <= 0) {
            jM66268d = 3000;
        }
        return new WaException(WaErrorCode.NOT_READY, "E_AUTH_NATIVE_LEASE_HANDOVER_PENDING", true, jM66268d, null);
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66272a(WaTypes.AccountSlot accountSlot, JsonObject jsonObject, WaExitResult waExitResult, String str, int i10) throws Throwable {
        JsonObject jsonObjectM66275a = m66275a("ack");
        jsonObjectM66275a.addProperty("resetId", m66269f(jsonObject, "resetId"));
        WaExitResult.Phase phase = waExitResult.localCleanup;
        WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
        jsonObjectM66275a.addProperty("clientStatus", phase == phase2 ? "confirmed" : "failed");
        jsonObjectM66275a.addProperty("thirdPartyStatus", waExitResult.thirdPartyLogout != phase2 ? NetworkUtil.NETWORK_CLASS_UNKNOWN : "confirmed");
        jsonObjectM66275a.addProperty("attempt", Integer.valueOf(i10));
        JsonObject jsonObjectM66286b = m66286b("POST", "contexts", jsonObjectM66275a, str);
        m66280a(jsonObjectM66286b, accountSlot, "ack", false);
        if (jsonObject.has("targets")) {
            if (jsonObject.get("targets").isJsonArray() && jsonObject.getAsJsonArray("targets").size() == 1 && jsonObject.getAsJsonArray("targets").get(0).isJsonObject()) {
                JsonObject asJsonObject = jsonObject.getAsJsonArray("targets").get(0).getAsJsonObject();
                m66287b(accountSlot, asJsonObject);
                if ((asJsonObject.has("oldAccountEpoch") || asJsonObject.has("oldInstallationGeneration") || asJsonObject.has("oldAccountSlot")) && !(m66267c(asJsonObject, "oldAccountEpoch").equals(m66267c(jsonObjectM66286b, "accountEpoch")) && m66267c(asJsonObject, "oldInstallationGeneration").equals(m66267c(jsonObjectM66286b, "installationGeneration")) && accountSlot.slotId.equals(m66269f(asJsonObject, "oldAccountSlot")))) {
                    C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                    return null;
                }
                if (asJsonObject.has("oldClientDeviceId")) {
                    if (jsonObjectM66286b.has("oldClientDeviceId") && !asJsonObject.get("oldClientDeviceId").equals(jsonObjectM66286b.get("oldClientDeviceId"))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                        return null;
                    }
                    JsonElement jsonElement = asJsonObject.get("oldClientDeviceId");
                    if (!jsonElement.isJsonNull() && (!m66265a(jsonElement) || (this.f68920g == 2 && !this.f68921h.equals(jsonElement.getAsString())))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                        return null;
                    }
                }
                if (asJsonObject.has("resetId") && !m66269f(jsonObject, "resetId").equals(m66269f(asJsonObject, "resetId"))) {
                    C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                    return null;
                }
                String[] strArr = {"bindingId", "customerId", "applicationId", "deviceId"};
                for (int i11 = 0; i11 < 4; i11++) {
                    String str2 = strArr[i11];
                    if (asJsonObject.has(str2) && jsonObjectM66286b.has(str2) && !m66269f(asJsonObject, str2).equals(m66269f(jsonObjectM66286b, str2))) {
                        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                        return null;
                    }
                }
            } else {
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                return null;
            }
        }
        JsonObject asJsonObject2 = jsonObjectM66286b.getAsJsonObject(C11902a.f67838w);
        if (!m66269f(jsonObject, "resetId").equals(m66269f(asJsonObject2, "resetId")) || !m66269f(jsonObjectM66275a, "clientStatus").equals(m66269f(asJsonObject2, "clientStatus")) || !m66269f(jsonObjectM66275a, "thirdPartyStatus").equals(m66269f(asJsonObject2, "thirdPartyStatus")) || m66268d(asJsonObject2, "attempt") != i10) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("contextId", m66269f(jsonObjectM66286b, "id"));
        jsonObject2.add("proof", this.f68916c.m66260a(accountSlot, null, jsonObjectM66286b));
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add("request", jsonObject2);
        jsonObject3.addProperty("expiresAt", Long.valueOf(m66268d(jsonObjectM66286b, "expiresAt")));
        return jsonObject3;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66270a(WaTypes.AccountSlot accountSlot, JsonObject jsonObject) {
        InterfaceC12054b interfaceC12054b = this.f68917d;
        JsonObject jsonObjectDeepCopy = jsonObject.deepCopy();
        if (interfaceC12054b != null && this.f68920g == 2 && this.f68928o && !m66266b(jsonObjectDeepCopy, "nativeStopAttempted") && jsonObjectDeepCopy.has("nativeStopContext")) {
            jsonObjectDeepCopy.addProperty("nativeStopAttempted", Boolean.TRUE);
            try {
                JsonObject asJsonObject = jsonObjectDeepCopy.getAsJsonObject("nativeStopContext");
                String strM66269f = m66269f(asJsonObject, "purpose");
                if (!"handover".equals(strM66269f) && !"logout".equals(strM66269f)) {
                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                }
                m66280a(asJsonObject, accountSlot, strM66269f, false);
                JsonObject asJsonObject2 = jsonObjectDeepCopy.getAsJsonObject("request");
                if (!m66269f(asJsonObject2, "contextId").equals(m66269f(asJsonObject, "id")) || !m66269f(jsonObjectDeepCopy, "accountEpoch").equals(m66269f(asJsonObject, "accountEpoch")) || !m66269f(jsonObjectDeepCopy, "installationGeneration").equals(m66269f(asJsonObject, "installationGeneration"))) {
                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
                }
                String strMo1254a = interfaceC12054b.mo1254a(accountSlot, asJsonObject.deepCopy());
                long jM66268d = asJsonObject.has("nativeStopProofVersion") ? m66268d(asJsonObject, "nativeStopProofVersion") : 1L;
                if ((jM66268d == 1 || jM66268d == 2) && strMo1254a != null && strMo1254a.length() <= 16384) {
                    if (strMo1254a.matches("wc_wa_stop" + jM66268d + "\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+")) {
                        asJsonObject2.addProperty("nativeStopProof", strMo1254a);
                        jsonObjectDeepCopy.remove("nativeStopContext");
                    }
                }
                throw new WaException(WaErrorCode.NOT_READY, "native stop proof unavailable");
            } catch (RuntimeException e10) {
                WaDiagnostics waDiagnostics = this.f68918e;
                if (waDiagnostics != null) {
                    waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, accountSlot, e10, 0L, System.nanoTime(), true);
                }
            }
        }
        return jsonObjectDeepCopy;
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66273a(WaTypes.AccountSlot accountSlot, WaExitIntent waExitIntent, String str) {
        WaExitIntent.Mode mode = waExitIntent.mode;
        WaExitIntent.Mode mode2 = WaExitIntent.Mode.UNBIND;
        String str2 = mode == mode2 ? "handover" : "logout";
        JsonObject jsonObjectM66275a = m66275a(str2);
        jsonObjectM66275a.addProperty("idempotencyKey", waExitIntent.requestId);
        jsonObjectM66275a.addProperty("reason", waExitIntent.mode == mode2 ? "account_handover" : "logout");
        JsonObject jsonObjectM66286b = m66286b("POST", "contexts", jsonObjectM66275a, str);
        m66280a(jsonObjectM66286b, accountSlot, str2, false);
        JsonObject asJsonObject = jsonObjectM66286b.getAsJsonObject(C11902a.f67838w);
        if (!waExitIntent.requestId.equals(m66269f(asJsonObject, "idempotencyKey")) || !str2.equals(m66269f(asJsonObject, "mode"))) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("contextId", m66269f(jsonObjectM66286b, "id"));
        jsonObject.add("proof", this.f68916c.m66260a(accountSlot, null, jsonObjectM66286b));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("request", jsonObject);
        jsonObject2.addProperty("expiresAt", Long.valueOf(m66268d(jsonObjectM66286b, "expiresAt")));
        jsonObject2.addProperty("accountEpoch", m66269f(jsonObjectM66286b, "accountEpoch"));
        jsonObject2.addProperty("installationGeneration", m66269f(jsonObjectM66286b, "installationGeneration"));
        if (this.f68920g == 2 && this.f68928o) {
            jsonObject2.add("nativeStopContext", jsonObjectM66286b.deepCopy());
        }
        return jsonObject2;
    }

    /* JADX INFO: renamed from: a */
    public static WaTypes.AccountSlot m66263a(JsonObject jsonObject) {
        return new WaTypes.AccountSlot(m66269f(jsonObject, "partnerId"), m66269f(jsonObject, "appId"), m66269f(jsonObject, "deviceMac"), m66269f(jsonObject, "sn"), m66269f(jsonObject, "accountSlot"));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66265a(JsonElement jsonElement) {
        return jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString() && jsonElement.getAsString().matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}");
    }

    /* JADX INFO: renamed from: a */
    public final void m66280a(JsonObject jsonObject, WaTypes.AccountSlot accountSlot, String str, boolean z10) {
        if (!accountSlot.equals(m66263a(jsonObject)) || !str.equals(m66269f(jsonObject, "purpose")) || !m66295g().equals(m66269f(jsonObject, "environment")) || !"whatsapp".equals(m66269f(jsonObject, "platform")) || !m66269f(jsonObject, "id").matches("[0-9a-f-]{36}") || !m66269f(jsonObject, "accountEpoch").matches("[1-9][0-9]{0,19}") || !m66269f(jsonObject, "installationGeneration").matches("[1-9][0-9]{0,19}") || m66268d(jsonObject, "expiresAt") <= 0 || ((!z10 && m66268d(jsonObject, "expiresAt") <= System.currentTimeMillis()) || !jsonObject.has(C11902a.f67838w) || !jsonObject.get(C11902a.f67838w).isJsonObject())) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            return;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(jsonObject.get(C11902a.f67838w).toString().getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b10 & 255)));
            }
            if (!sb2.toString().equals(m66269f(jsonObject, "actionHash"))) {
                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            }
            if (this.f68920g == 2) {
                if (m66268d(jsonObject, "lifecycleVersion") == 2 && this.f68921h.equals(m66269f(jsonObject, "client_device_id")) && HttpConstants.OS_TYPE_VALUE.equals(m66269f(jsonObject, "sdkPlatform")) && "WC-ANDROID-ACCOUNT-LIFECYCLE-V2".equals(m66269f(jsonObject, "proofContract"))) {
                    return;
                }
                C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
            }
        } catch (NoSuchAlgorithmException e10) {
            C3007c0.m13286a(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66282a(WaTypes.AccountSlot accountSlot, JsonObject jsonObject, boolean z10) {
        if (accountSlot.partnerId.equals(m66269f(jsonObject, "partnerId")) && accountSlot.appId.equals(m66269f(jsonObject, "appId")) && accountSlot.deviceMac.equals(m66269f(jsonObject, "deviceMac")) && accountSlot.serverSn.equals(m66269f(jsonObject, "sn")) && "whatsapp".equals(m66269f(jsonObject, "platform")) && (((!z10 && !jsonObject.has("sdkPlatform")) || HttpConstants.OS_TYPE_VALUE.equals(m66269f(jsonObject, "sdkPlatform"))) && (((!z10 && !jsonObject.has("environment")) || m66295g().equals(m66269f(jsonObject, "environment"))) && ((!jsonObject.has("oldAccountSlot") || accountSlot.slotId.equals(m66269f(jsonObject, "oldAccountSlot"))) && (!jsonObject.has("accountSlot") || accountSlot.slotId.equals(m66269f(jsonObject, "accountSlot"))))))) {
            return;
        }
        C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "lifecycle response identity mismatch");
    }
}
