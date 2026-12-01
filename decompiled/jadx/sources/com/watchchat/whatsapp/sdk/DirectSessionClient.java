package com.watchchat.whatsapp.sdk;

import android.content.Context;
import com.baidu.location.LocationConst;
import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import com.watchchat.whatsapp.sdk.internal.NativeDirectEngine;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12068G;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12088a0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12092c0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12121r;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12131w;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12087a;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12089b;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12090b0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12093d;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12101h;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12103i;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12125t;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12123s;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12133x;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12135y;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12136z;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import p015ak.C0268f;
import p015ak.C0315s1;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public final class DirectSessionClient implements DirectAuthorization.AccessTokenProvider {

    /* JADX INFO: renamed from: a */
    public final URI f68781a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12135y f68782b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12136z f68783c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12133x f68784d;

    /* JADX INFO: renamed from: e */
    public final C12125t f68785e;

    /* JADX INFO: renamed from: f */
    public final int f68786f;

    /* JADX INFO: renamed from: g */
    public final String f68787g;

    /* JADX INFO: renamed from: h */
    public final Context f68788h;

    /* JADX INFO: renamed from: i */
    public final HashMap f68789i;

    /* JADX INFO: renamed from: j */
    public final HashMap f68790j;

    /* JADX INFO: renamed from: k */
    public C12055c f68791k;

    /* JADX INFO: renamed from: l */
    public InterfaceC12059g f68792l;

    /* JADX INFO: renamed from: m */
    public final HashMap f68793m;

    /* JADX INFO: renamed from: n */
    public final HashMap f68794n;

    /* JADX INFO: renamed from: o */
    public final HashMap f68795o;

    /* JADX INFO: renamed from: p */
    public final HashMap f68796p;

    /* JADX INFO: renamed from: q */
    public volatile WaDiagnostics f68797q;

    /* JADX INFO: renamed from: r */
    public final ThreadLocal f68798r;

    public static final class Session {

        /* JADX INFO: renamed from: a */
        public volatile String f68799a;

        /* JADX INFO: renamed from: b */
        public String f68800b;

        /* JADX INFO: renamed from: c */
        public volatile long f68801c;

        /* JADX INFO: renamed from: d */
        public boolean f68802d;

        /* JADX INFO: renamed from: e */
        public WaExitIntent f68803e;

        /* JADX INFO: renamed from: f */
        public String f68804f;

        /* JADX INFO: renamed from: g */
        public boolean f68805g;

        /* JADX INFO: renamed from: h */
        public long f68806h;

        /* JADX INFO: renamed from: i */
        public JsonObject f68807i;

        /* JADX INFO: renamed from: j */
        public int f68808j;

        /* JADX INFO: renamed from: k */
        public boolean f68809k;

        /* JADX INFO: renamed from: l */
        public long f68810l;

        /* JADX INFO: renamed from: m */
        public long f68811m;

        /* JADX INFO: renamed from: n */
        public JsonObject f68812n;

        /* JADX INFO: renamed from: o */
        public long f68813o;
        public final WaTypes.AccountSlot slot;

        public Session(WaTypes.AccountSlot accountSlot, String str, String str2, long j10) {
            this.f68804f = "";
            this.slot = accountSlot;
            this.f68799a = str;
            this.f68800b = str2;
            this.f68801c = j10;
            this.f68804f = str;
        }

        public long accessExpiresAtMillis() {
            return this.f68801c;
        }

        public boolean requiresServerRefresh() {
            return this.f68799a.isEmpty();
        }
    }

    public DirectSessionClient(String str, C12056d c12056d, InterfaceC12133x interfaceC12133x) {
        ArrayList<C12058f> arrayListM66342a;
        WaTypes.AccountSlot accountSlot;
        this.f68789i = new HashMap();
        this.f68790j = new HashMap();
        this.f68793m = new HashMap();
        this.f68794n = new HashMap();
        this.f68795o = new HashMap();
        this.f68796p = new HashMap();
        this.f68798r = new ThreadLocal();
        try {
            Objects.requireNonNull(str, "baseUrl");
            URI uriCreate = URI.create(str);
            if (!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equalsIgnoreCase(uriCreate.getScheme()) || uriCreate.getHost() == null || uriCreate.getUserInfo() != null || uriCreate.getQuery() != null || uriCreate.getFragment() != null || (!uriCreate.getPath().isEmpty() && !WatchConstant.FAT_FS_ROOT.equals(uriCreate.getPath()))) {
                C16412h0.m82600a("baseUrl must be an HTTPS origin");
                throw null;
            }
            this.f68781a = uriCreate;
            this.f68782b = c12056d;
            this.f68783c = new InterfaceC12136z() { // from class: ak.d
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12136z
                /* JADX INFO: renamed from: a */
                public final JsonObject mo1245a(String str2, JsonObject jsonObject, String str3) {
                    return this.f1016a.m66131b(str2, jsonObject, str3);
                }
            };
            Objects.requireNonNull(interfaceC12133x, "clock");
            final InterfaceC12133x interfaceC12133x2 = interfaceC12133x;
            final C12125t c12125t = new C12125t(new InterfaceC12123s() { // from class: ak.e
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12123s
                /* JADX INFO: renamed from: a */
                public final long mo1247a() {
                    return interfaceC12133x2.mo1248a();
                }
            }, new C0268f());
            this.f68785e = c12125t;
            this.f68784d = new InterfaceC12133x() { // from class: ak.g
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12133x
                /* JADX INFO: renamed from: a */
                public final long mo1248a() {
                    return c12125t.m66564b();
                }
            };
            int i10 = 0;
            if (c12056d != null) {
                synchronized (c12056d) {
                    synchronized (C12056d.class) {
                        arrayListM66342a = c12056d.m66342a();
                    }
                }
                int iM66346b = c12056d.m66346b();
                for (C12058f c12058f : arrayListM66342a) {
                    if (c12058f == null || (accountSlot = c12058f.f68963a) == null || c12058f.f68964b == null || !accountSlot.slotId.matches("wa1_[0-9a-f]{64}") || !(c12058f.f68964b.matches("wc1_d_r_[A-Za-z0-9_-]{40,60}") || (c12058f.f68965c != null && c12058f.f68964b.isEmpty() && c12058f.f68965c.result.serverUnbind == WaExitResult.Phase.COMPLETE))) {
                        iM66346b++;
                    } else {
                        Session session = new Session(c12058f.f68963a, "", c12058f.f68964b, 0L);
                        session.f68803e = c12058f.f68965c;
                        session.f68809k = (m66129a(URI.create(WaEnvironment.TEST.origin())) || m66129a(URI.create(WaEnvironment.PRODUCTION.origin()))) && c12058f.f68968f && c12058f.f68965c == null && !c12058f.f68967e;
                        String str2 = c12058f.f68966d;
                        session.f68804f = (str2 == null || !str2.matches("wc1_d_a_[A-Za-z0-9_-]{40,60}")) ? "" : c12058f.f68966d;
                        session.f68805g = c12058f.f68967e;
                        this.f68793m.put(c12058f.f68963a.slotId, session);
                    }
                }
                i10 = iM66346b;
            }
            this.f68786f = i10;
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("invalid server URL", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Session m66116a(String str, String str2, String str3, String str4) throws Throwable {
        long jLongValue;
        WaExitIntent waExitIntent;
        Session sessionM66350a;
        String str5;
        Session session;
        C12087a c12087aM66496a;
        Session sessionM66113a;
        String str6 = str2;
        C12089b c12089bM66118a = m66118a(str, str2);
        if (c12089bM66118a == null) {
            C12060h c12060hM66136c = m66136c(str, str2);
            if (c12060hM66136c != null && (sessionM66350a = c12060hM66136c.m66350a(this, str3)) != null) {
                return sessionM66350a;
            }
            synchronized (this) {
                try {
                    for (Session session2 : this.f68793m.values()) {
                        if (session2.slot.appId.equals(str.trim()) && session2.slot.deviceMac.equals(str6) && (waExitIntent = session2.f68803e) != null) {
                            WaExitResult waExitResult = waExitIntent.result;
                            WaExitResult.Phase phase = waExitResult.serverUnbind;
                            WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
                            if (phase != phase2 || waExitResult.localCleanup != phase2) {
                                if (c12060hM66136c == null || !c12060hM66136c.m66353a(session2.slot, waExitIntent)) {
                                    throw new WaException(WaErrorCode.CLOSED, "finish pending exit before authorizing this MAC again");
                                }
                            }
                        }
                    }
                    Long l10 = (Long) this.f68796p.get(str + SystemInfoUtil.COLON + str6);
                    jLongValue = l10 == null ? 0L : l10.longValue();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f68788h != null && m66133b().m66283a()) {
                JsonObject jsonObjectM66278a = m66133b().m66278a(str.trim(), str6, str3, str4, m66140d(str.trim(), str6), false);
                Session sessionM66106a = m66106a(jsonObjectM66278a, str.trim(), m66107a(jsonObjectM66278a, "sn"), str2, null, this.f68784d.mo1248a());
                m66122a(sessionM66106a, jLongValue, true);
                return sessionM66106a;
            }
            WaEnvironment waEnvironment = WaEnvironment.PRODUCTION;
            boolean zM66129a = m66129a(URI.create(waEnvironment.origin()));
            String[] strArr = {"appId", str.trim(), "mac", str2, "channel", str3};
            JsonObject jsonObject = new JsonObject();
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= 6) {
                    break;
                }
                jsonObject.addProperty(strArr[i10], strArr[i11]);
                i10 += 2;
            }
            if (zM66129a) {
                if (this.f68788h == null || str4 == null || !str4.matches("wcp1_[A-Za-z0-9_-]{43}")) {
                    C16412h0.m82600a("production requires an operator-issued registration code");
                    return null;
                }
                jsonObject.addProperty("registrationCode", str4);
            }
            JsonObject jsonObjectM66112a = m66112a("/api/v1/whatsapp/direct/enrollment/code", jsonObject, (String) null);
            String strM66107a = m66107a(jsonObjectM66112a, "authorizationCode");
            String strM66107a2 = m66107a(jsonObjectM66112a, "sn");
            if (!strM66107a.matches("wc1_de_[A-Za-z0-9_-]{40,60}") || strM66107a2.isEmpty()) {
                C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "invalid direct enrollment response");
                return null;
            }
            String[] strArr2 = {"appId", str.trim(), "sn", strM66107a2, "authorizationCode", strM66107a};
            JsonObject jsonObject2 = new JsonObject();
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i13 >= 6) {
                    break;
                }
                jsonObject2.addProperty(strArr2[i12], strArr2[i13]);
                i12 += 2;
            }
            if (zM66129a) {
                if (!str.trim().equals(m66107a(jsonObjectM66112a, "appId")) || !str2.equals(m66107a(jsonObjectM66112a, "deviceMac"))) {
                    C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "registration context does not match this device");
                    return null;
                }
                WaTypes.AccountSlot accountSlot = new WaTypes.AccountSlot(m66107a(jsonObjectM66112a, "partnerId"), str.trim(), str2, strM66107a2, m66107a(jsonObjectM66112a, "accountSlot"));
                Context context = this.f68788h;
                HashMap map = NativeDirectEngine.f68978R;
                jsonObject2.addProperty("challenge", new C12090b0(context, waEnvironment, null, accountSlot).challenge());
            }
            Session sessionM66106a2 = m66106a(m66112a("/api/v1/whatsapp/direct/enrollment/token", jsonObject2, (String) null), str.trim(), strM66107a2, str2, null, this.f68784d.mo1248a());
            m66122a(sessionM66106a2, jLongValue, false);
            return sessionM66106a2;
        }
        synchronized (this) {
            try {
                str5 = null;
                for (Session session3 : this.f68793m.values()) {
                    if (session3.slot.appId.equals(str) && session3.slot.deviceMac.equals(str6)) {
                        if (session3.slot.slotId.equals(c12089bM66118a.f69073h == null ? "" : C12089b.m66492b(c12089bM66118a.f69073h, "targetSlot"))) {
                            str5 = session3.slot.slotId;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (str5 != null) {
            c12089bM66118a.f69073h = ((C12101h) c12089bM66118a.f69066a).m66523a();
            if (c12089bM66118a.f69073h != null && "native_applied".equals(C12089b.m66492b(c12089bM66118a.f69073h, "stage"))) {
                if (str5.equals(c12089bM66118a.f69073h == null ? "" : C12089b.m66492b(c12089bM66118a.f69073h, "targetSlot")) && c12089bM66118a.f69073h.has("response") && c12089bM66118a.f69073h.getAsJsonObject("response").has("businessSession") && str5.equals(C12089b.m66492b(c12089bM66118a.f69073h.getAsJsonObject("response").getAsJsonObject("businessSession"), "accountSlot"))) {
                    c12089bM66118a.m66501d("installed");
                }
            }
        }
        synchronized (this) {
            try {
                session = (Session) this.f68793m.get(c12089bM66118a.f69073h == null ? "" : C12089b.m66492b(c12089bM66118a.f69073h, "targetSlot"));
                JsonObject jsonObject3 = c12089bM66118a.f69073h;
                if (jsonObject3 == null || !"installed".equals(C12089b.m66492b(jsonObject3, "stage")) || !jsonObject3.has("request") || !str3.equals(C12089b.m66492b(jsonObject3.getAsJsonObject("request"), "channel")) || session == null || !session.slot.appId.equals(str) || !session.slot.deviceMac.equals(str6) || session.f68803e != null || session.f68805g) {
                    session = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (session != null) {
            try {
                m66120a(session.slot, false, true, true);
                synchronized (this) {
                    sessionM66113a = m66113a(session.slot, false);
                }
                return sessionM66113a;
            } catch (WaException e10) {
                if (e10.code() != WaErrorCode.UNAUTHORIZED && e10.code() != WaErrorCode.ACCOUNT_MISMATCH) {
                    throw e10;
                }
                synchronized (this) {
                    try {
                        Session session4 = (Session) this.f68793m.get(session.slot.slotId);
                        if (session4 == null || !session4.f68805g) {
                            throw e10;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            }
        }
        try {
            c12087aM66496a = c12089bM66118a.m66496a(str3);
        } catch (WaException e11) {
            if (!(e11.getCause() instanceof C12093d)) {
                throw e11;
            }
            C12055c c12055cM66133b = m66133b();
            if (!c12055cM66133b.m66283a() || c12055cM66133b.f68920g != 2) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "Backend upgrade required for signed installation UUID and code-free handover; existing local account data is preserved");
                return null;
            }
            c12055cM66133b.m66278a(str, str6, str3, null, null, true);
            str6 = str6;
            if (c12089bM66118a.f69073h == null || c12089bM66118a.f69073h.has("proof") || c12089bM66118a.f69073h.has("response")) {
                throw C12089b.m66493c("E_ANDROID_ADMISSION_REBIND_STATE");
            }
            JsonObject jsonObjectDeepCopy = c12089bM66118a.f69073h.deepCopy();
            JsonArray asJsonArray = jsonObjectDeepCopy.has(BluetoothConstant.HISTORY_FUNCTION) ? jsonObjectDeepCopy.getAsJsonArray(BluetoothConstant.HISTORY_FUNCTION) : new JsonArray();
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "uncommitted_controlled_rebind_delegation");
            jsonObject4.addProperty("requestId", C12089b.m66492b(jsonObjectDeepCopy.getAsJsonObject("request"), "requestId"));
            if (jsonObjectDeepCopy.has("challenge")) {
                jsonObject4.addProperty("challengeSHA256", C12101h.m66521a(jsonObjectDeepCopy.get("challenge").toString()));
            }
            asJsonArray.add(jsonObject4);
            while (asJsonArray.size() > 16) {
                asJsonArray.remove(0);
            }
            jsonObjectDeepCopy.add(BluetoothConstant.HISTORY_FUNCTION, asJsonArray);
            jsonObjectDeepCopy.getAsJsonObject("request").addProperty("requestId", UUID.randomUUID().toString());
            jsonObjectDeepCopy.addProperty("stage", "challenge_pending");
            jsonObjectDeepCopy.remove("challenge");
            jsonObjectDeepCopy.remove("verifiedChallenge");
            jsonObjectDeepCopy.remove("targetSlot");
            jsonObjectDeepCopy.remove("installationLinkHints");
            c12089bM66118a.m66498a(jsonObjectDeepCopy);
            c12087aM66496a = c12089bM66118a.m66496a(str3);
        }
        this.f68785e.m66563a(m66133b().m66289c());
        Session sessionM66114a = m66114a(c12087aM66496a, str, str6);
        try {
            c12089bM66118a.m66501d("installed");
        } catch (RuntimeException e12) {
            if (this.f68797q != null) {
                this.f68797q.record(WaDiagnostics.Event.AUTHORIZATION, sessionM66114a.slot, e12, 0L, System.nanoTime(), false);
            }
        }
        return sessionM66114a;
    }

    /* JADX INFO: renamed from: b */
    public final JsonObject m66131b(String str, JsonObject jsonObject, String str2) throws Throwable {
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) this.f68781a.resolve(str).toURL().openConnection();
                try {
                    try {
                        httpsURLConnection2.setConnectTimeout(5000);
                        httpsURLConnection2.setReadTimeout(5000);
                        httpsURLConnection2.setInstanceFollowRedirects(false);
                        httpsURLConnection2.setRequestMethod("POST");
                        httpsURLConnection2.setDoOutput(true);
                        httpsURLConnection2.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                        httpsURLConnection2.setRequestProperty("Accept", "application/json");
                        httpsURLConnection2.setRequestProperty("Cache-Control", "no-store");
                        httpsURLConnection2.setRequestProperty("X-SDK-Version", "1.0.5");
                        httpsURLConnection2.setRequestProperty("X-SDK-Platform", HttpConstants.OS_TYPE_VALUE);
                        Long l10 = (Long) this.f68798r.get();
                        if (l10 != null) {
                            httpsURLConnection2.setRequestProperty("X-Request-ID", "wa-" + (l10.longValue() & Long.MAX_VALUE));
                        }
                        if (str2 != null) {
                            httpsURLConnection2.setRequestProperty("Authorization", "Bearer ".concat(str2));
                        }
                        byte[] bytes = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
                        if (bytes.length > 16384) {
                            throw new IllegalArgumentException("request too large");
                        }
                        OutputStream outputStream = httpsURLConnection2.getOutputStream();
                        try {
                            outputStream.write(bytes);
                            outputStream.close();
                            int responseCode = httpsURLConnection2.getResponseCode();
                            if (responseCode == 409) {
                                try {
                                    try {
                                        InputStream errorStream = httpsURLConnection2.getErrorStream();
                                        if (errorStream != null) {
                                            try {
                                                WaException waExceptionM66262a = C12055c.m66262a(responseCode, JsonParser.parseString(m66108a(errorStream)).getAsJsonObject());
                                                if (waExceptionM66262a != null) {
                                                    throw waExceptionM66262a;
                                                }
                                            } catch (Throwable th2) {
                                                try {
                                                    errorStream.close();
                                                } catch (Throwable th3) {
                                                    th2.addSuppressed(th3);
                                                }
                                                throw th2;
                                            }
                                        }
                                        if (errorStream != null) {
                                            errorStream.close();
                                        }
                                    } catch (IOException | RuntimeException unused) {
                                    }
                                } catch (WaException e10) {
                                    throw e10;
                                }
                            }
                            if (responseCode != 200) {
                                throw AbstractC12121r.m66560a(httpsURLConnection2.getHeaderField("Retry-After"), 2, responseCode);
                            }
                            C12125t c12125t = this.f68785e;
                            long headerFieldDate = httpsURLConnection2.getHeaderFieldDate("Date", 0L);
                            synchronized (c12125t) {
                                if (headerFieldDate > 0) {
                                    c12125t.f69136c = headerFieldDate + 1000;
                                    c12125t.f69137d = c12125t.f69135b.mo1247a();
                                }
                            }
                            InputStream inputStream = httpsURLConnection2.getInputStream();
                            try {
                                JsonObject asJsonObject = JsonParser.parseString(m66108a(inputStream)).getAsJsonObject();
                                if (!asJsonObject.has("ok") || !asJsonObject.get("ok").getAsBoolean() || !asJsonObject.has("data") || !asJsonObject.get("data").isJsonObject()) {
                                    throw new WaException(WaErrorCode.UNAUTHORIZED, "invalid direct authorization response");
                                }
                                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("data");
                                inputStream.close();
                                httpsURLConnection2.disconnect();
                                return asJsonObject2;
                            } catch (Throwable th4) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th5) {
                                        th4.addSuppressed(th5);
                                    }
                                }
                                throw th4;
                            }
                        } catch (Throwable th6) {
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (Throwable th7) {
                                    th6.addSuppressed(th7);
                                }
                            }
                            throw th6;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        httpsURLConnection = httpsURLConnection2;
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (WaException e11) {
                    throw e11;
                } catch (IOException e12) {
                    e = e12;
                    throw AbstractC12121r.m66558a(2, e);
                } catch (RuntimeException unused2) {
                    throw AbstractC12121r.m66557a(2);
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (WaException e13) {
            throw e13;
        } catch (IOException e14) {
            e = e14;
        } catch (RuntimeException unused3) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C12060h m66136c(String str, String str2) {
        if (this.f68788h == null) {
            return null;
        }
        String str3 = str + "\n" + str2;
        C12060h c12060h = (C12060h) this.f68790j.get(str3);
        if (c12060h == null) {
            WaEnvironment waEnvironment = WaEnvironment.PRODUCTION;
            if (!m66129a(URI.create(waEnvironment.origin()))) {
                waEnvironment = WaEnvironment.TEST;
            }
            C12060h c12060h2 = new C12060h(this.f68788h, waEnvironment, str, str2, m66133b(), this.f68797q);
            this.f68790j.put(str3, c12060h2);
            c12060h = c12060h2;
        }
        return c12060h;
    }

    @Override // com.watchchat.whatsapp.sdk.DirectAuthorization.AccessTokenProvider
    public String currentAccessToken(WaTypes.AccountSlot accountSlot) {
        return m66120a(accountSlot, false, false, true);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized WaTypes.AccountSlot m66140d(String str, String str2) {
        BigInteger bigInteger = BigInteger.ZERO;
        WaTypes.AccountSlot accountSlot = null;
        for (Session session : this.f68793m.values()) {
            if (session.slot.appId.equals(str) && session.slot.deviceMac.equals(str2)) {
                WaExitIntent waExitIntent = session.f68803e;
                if (waExitIntent == null) {
                    return session.slot;
                }
                if (waExitIntent.mode == WaExitIntent.Mode.LOGOUT) {
                    WaExitResult waExitResult = waExitIntent.result;
                    WaExitResult.Phase phase = waExitResult.localCleanup;
                    WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
                    if (phase == phase2 && waExitResult.serverUnbind == phase2 && (!C12055c.m66266b(waExitIntent.f68860a, "recognizedExternalReset") || !session.f68803e.f68860a.has("receipt") || !"handover".equals(m66107a(session.f68803e.f68860a.getAsJsonObject("receipt"), "mode")))) {
                        BigInteger bigInteger2 = BigInteger.ONE;
                        JsonObject jsonObject = session.f68803e.f68860a;
                        if (jsonObject.has("receipt")) {
                            JsonObject asJsonObject = jsonObject.getAsJsonObject("receipt");
                            if (asJsonObject.has("targets") && asJsonObject.get("targets").isJsonArray() && asJsonObject.getAsJsonArray("targets").size() == 1) {
                                String strM66107a = m66107a(asJsonObject.getAsJsonArray("targets").get(0).getAsJsonObject(), "accountEpoch");
                                if (strM66107a.matches("[1-9][0-9]{0,19}")) {
                                    bigInteger2 = new BigInteger(strM66107a);
                                }
                            }
                        }
                        if (bigInteger2.compareTo(bigInteger) > 0) {
                            accountSlot = session.slot;
                            bigInteger = bigInteger2;
                        }
                    }
                }
            }
        }
        return accountSlot;
    }

    /* JADX INFO: renamed from: e */
    public final WaExitIntent m66143e(WaTypes.AccountSlot accountSlot) {
        WaExitIntent waExitIntentExitIntent;
        WaExitIntent waExitIntentExitIntent2 = exitIntent(accountSlot);
        if (waExitIntentExitIntent2 == null) {
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            return null;
        }
        if (waExitIntentExitIntent2.f68860a.has("reset")) {
            return waExitIntentExitIntent2;
        }
        if (!m66133b().m66283a()) {
            throw C12140m.m66574a();
        }
        String strM66120a = m66120a(accountSlot, true, false, false);
        JsonObject jsonObjectM66273a = m66133b().m66273a(accountSlot, waExitIntentExitIntent2, strM66120a);
        synchronized (this) {
            try {
                WaExitIntent waExitIntentExitIntent3 = exitIntent(accountSlot);
                if (waExitIntentExitIntent3 == null || !waExitIntentExitIntent2.requestId.equals(waExitIntentExitIntent3.requestId)) {
                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
                }
                if (!waExitIntentExitIntent3.f68860a.has("reset")) {
                    JsonObject jsonObjectDeepCopy = waExitIntentExitIntent3.f68860a.deepCopy();
                    jsonObjectDeepCopy.add("reset", jsonObjectM66273a);
                    jsonObjectDeepCopy.addProperty("cleanupToken", strM66120a);
                    m66124a(accountSlot, jsonObjectDeepCopy);
                }
                waExitIntentExitIntent = exitIntent(accountSlot);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return waExitIntentExitIntent;
    }

    public Session enroll(String str, String str2) {
        String str3 = this.f68787g;
        if (str3 != null && !str3.isEmpty()) {
            return m66132b(this.f68787g, str, str2, null);
        }
        C18248r0.m88772a("Android Context is required for automatic App ID");
        return null;
    }

    public synchronized WaExitIntent exitIntent(WaTypes.AccountSlot accountSlot) {
        Session session;
        session = (Session) this.f68793m.get(accountSlot.slotId);
        return (session == null || !accountSlot.equals(session.slot)) ? null : session.f68803e;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m66145f(WaTypes.AccountSlot accountSlot) {
        Session sessionM66113a = m66113a(accountSlot, false);
        sessionM66113a.f68807i = null;
        sessionM66113a.f68811m = 0L;
        sessionM66113a.f68812n = null;
    }

    public WaDirectCapabilities fetchCapabilities() throws Throwable {
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) this.f68781a.resolve("/api/v1/whatsapp/direct/capabilities").toURL().openConnection();
                try {
                    httpsURLConnection2.setConnectTimeout(5000);
                    httpsURLConnection2.setReadTimeout(5000);
                    httpsURLConnection2.setInstanceFollowRedirects(false);
                    httpsURLConnection2.setRequestMethod("GET");
                    httpsURLConnection2.setRequestProperty("Accept", "application/json");
                    httpsURLConnection2.setRequestProperty("Cache-Control", "no-store");
                    httpsURLConnection2.setRequestProperty("X-SDK-Version", "1.0.5");
                    httpsURLConnection2.setRequestProperty("X-SDK-Platform", HttpConstants.OS_TYPE_VALUE);
                    int responseCode = httpsURLConnection2.getResponseCode();
                    if (responseCode != 200) {
                        throw AbstractC12121r.m66560a(httpsURLConnection2.getHeaderField("Retry-After"), 3, responseCode);
                    }
                    InputStream inputStream = httpsURLConnection2.getInputStream();
                    try {
                        JsonObject asJsonObject = JsonParser.parseString(m66108a(inputStream)).getAsJsonObject();
                        if (!asJsonObject.has("ok") || !asJsonObject.get("ok").getAsBoolean() || !asJsonObject.has("data") || !asJsonObject.get("data").isJsonObject()) {
                            throw new WaException(WaErrorCode.NOT_READY, "invalid device-direct capability response");
                        }
                        WaDirectCapabilities waDirectCapabilitiesM66194a = WaDirectCapabilities.m66194a(asJsonObject.getAsJsonObject("data"));
                        inputStream.close();
                        httpsURLConnection2.disconnect();
                        return waDirectCapabilitiesM66194a;
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (WaException e10) {
                    throw e10;
                } catch (IOException e11) {
                    e = e11;
                    throw AbstractC12121r.m66558a(3, e);
                } catch (RuntimeException unused) {
                    throw AbstractC12121r.m66557a(3);
                } catch (Throwable th4) {
                    th = th4;
                    httpsURLConnection = httpsURLConnection2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (WaException e12) {
            throw e12;
        } catch (IOException e13) {
            e = e13;
        } catch (RuntimeException unused2) {
        }
    }

    public synchronized void forgetLocal(WaTypes.AccountSlot accountSlot) {
        try {
            Objects.requireNonNull(accountSlot, "slot");
            Session session = (Session) this.f68793m.get(accountSlot.slotId);
            if (session != null && !session.slot.equals(accountSlot)) {
                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "direct account slot identity mismatch");
            }
            InterfaceC12135y interfaceC12135y = this.f68782b;
            if (interfaceC12135y != null) {
                ((C12056d) interfaceC12135y).m66344a(accountSlot.slotId);
            }
            if (session != null) {
                m66121a(session);
            }
            this.f68793m.remove(accountSlot.slotId);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m66146g(WaTypes.AccountSlot accountSlot) {
        m66113a(accountSlot, false);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m66147h(WaTypes.AccountSlot accountSlot) {
        m66148i(accountSlot);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m66148i(WaTypes.AccountSlot accountSlot) {
        WaExitIntent waExitIntent;
        try {
            for (Session session : new ArrayList(this.f68793m.values())) {
                if (!session.slot.equals(accountSlot) && session.slot.appId.equals(accountSlot.appId) && session.slot.deviceMac.equals(accountSlot.deviceMac) && (waExitIntent = session.f68803e) != null) {
                    WaExitResult waExitResult = waExitIntent.result;
                    WaExitResult.Phase phase = waExitResult.localCleanup;
                    WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
                    if (phase == phase2 && waExitResult.serverUnbind == phase2 && waExitResult.cleanupAcknowledgement == phase2) {
                        try {
                            m66133b().f68916c.m66261a(session.slot, true);
                            Context context = this.f68788h;
                            if (context != null) {
                                WaEnvironment waEnvironment = WaEnvironment.PRODUCTION;
                                if (!m66129a(URI.create(waEnvironment.origin()))) {
                                    waEnvironment = WaEnvironment.TEST;
                                }
                                new C12103i(context, waEnvironment, true).m66536b(AbstractC12092c0.m66508a(session.slot.slotId));
                            }
                            InterfaceC12135y interfaceC12135y = this.f68782b;
                            if (interfaceC12135y != null) {
                                ((C12056d) interfaceC12135y).m66344a(session.slot.slotId);
                            }
                            this.f68793m.remove(session.slot.slotId);
                        } catch (RuntimeException e10) {
                            if (this.f68797q != null) {
                                this.f68797q.record(WaDiagnostics.Event.CLEANUP, session.slot, e10, 0L, System.nanoTime(), false);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized boolean m66149j(WaTypes.AccountSlot accountSlot) {
        Session session;
        session = (Session) this.f68793m.get(accountSlot.slotId);
        return session != null && session.slot.equals(accountSlot) && session.f68803e == null && !session.f68805g && (session.f68808j == 5 || session.f68809k);
    }

    /* JADX INFO: renamed from: k */
    public final synchronized String m66150k(WaTypes.AccountSlot accountSlot) {
        Session session;
        try {
            session = (Session) this.f68793m.get(accountSlot.slotId);
        } catch (Throwable th2) {
            throw th2;
        }
        return (session == null || !session.slot.equals(accountSlot)) ? "" : session.f68804f;
    }

    public synchronized List<WaTypes.AccountSlot> pendingExitSlots() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Session session : this.f68793m.values()) {
                WaExitIntent waExitIntent = session.f68803e;
                if (waExitIntent != null && (!waExitIntent.result.complete() || (!session.f68803e.result.claimCode.isEmpty() && session.f68803e.result.claimExpiresAtMillis > System.currentTimeMillis()))) {
                    arrayList.add(session.slot);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void reportLogin(WaTypes.AccountSlot accountSlot, boolean z10) {
        synchronized (m66141d(accountSlot)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("loggedIn", Boolean.valueOf(z10));
            m66112a("/api/v1/whatsapp/direct/login-observation", jsonObject, currentAccessToken(accountSlot));
        }
    }

    public int restorationWarningCount() {
        return this.f68786f;
    }

    public synchronized List<Session> restoredSessions() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Session session : this.f68793m.values()) {
                if (session.f68803e == null && !session.f68805g && !m66139c(session)) {
                    arrayList.add(session);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void revoke(WaTypes.AccountSlot accountSlot) {
        Session sessionM66113a;
        synchronized (m66141d(accountSlot)) {
            synchronized (this) {
                if (this.f68793m.containsKey(accountSlot.slotId) && ((Session) this.f68793m.get(accountSlot.slotId)).slot.equals(accountSlot)) {
                    String strCurrentAccessToken = currentAccessToken(accountSlot);
                    synchronized (this) {
                        sessionM66113a = m66113a(accountSlot, false);
                    }
                    m66112a("/api/v1/whatsapp/direct/token/revoke", new JsonObject(), strCurrentAccessToken);
                    synchronized (this) {
                        try {
                            m66125a(accountSlot, sessionM66113a, (WaExitIntent) null, false);
                            m66121a(sessionM66113a);
                            this.f68793m.remove(accountSlot.slotId);
                            InterfaceC12135y interfaceC12135y = this.f68782b;
                            if (interfaceC12135y != null) {
                                ((C12056d) interfaceC12135y).m66344a(accountSlot.slotId);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[Catch: all -> 0x0028, LOOP:1: B:18:0x004b->B:20:0x0051, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x0011, B:8:0x0017, B:9:0x001e, B:16:0x002f, B:17:0x0040, B:18:0x004b, B:20:0x0051), top: B:26:0x0001, inners: #1 }] */
    public synchronized void setDiagnostics(WaDiagnostics waDiagnostics) {
        WaDiagnostics waDiagnostics2;
        Iterator it;
        this.f68797q = waDiagnostics;
        if (this.f68788h != null) {
            for (Session session : this.f68793m.values()) {
                try {
                    WaTypes.AccountSlot accountSlot = session.slot;
                    m66136c(accountSlot.appId, accountSlot.deviceMac);
                } catch (RuntimeException e10) {
                    if (waDiagnostics != null) {
                        WaDiagnostics waDiagnostics3 = waDiagnostics;
                        waDiagnostics3.record(WaDiagnostics.Event.AUTHORIZATION, session.slot, e10, 0L, System.nanoTime(), false);
                        waDiagnostics = waDiagnostics3;
                    }
                }
            }
            waDiagnostics2 = waDiagnostics;
            it = this.f68790j.values().iterator();
            while (it.hasNext()) {
                C12141n c12141n = ((C12060h) it.next()).f68975g;
                c12141n.f69178f = waDiagnostics2;
                c12141n.m66589c();
            }
        } else {
            waDiagnostics2 = waDiagnostics;
            it = this.f68790j.values().iterator();
            while (it.hasNext()) {
                C12141n c12141n2 = ((C12060h) it.next()).f68975g;
                c12141n2.f69178f = waDiagnostics2;
                c12141n2.m66589c();
            }
        }
        throw th;
    }

    @Deprecated
    public Session enroll(String str, String str2, String str3) {
        String str4 = this.f68787g;
        if (str4 != null && this.f68788h != null) {
            return m66132b(str4, str, str2, str3);
        }
        C18248r0.m88772a("Android Context is required for automatic App ID");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m66138c(WaTypes.AccountSlot accountSlot) {
        m66113a(accountSlot, false).f68812n = null;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m66137c() {
        Iterator it = this.f68790j.values().iterator();
        while (it.hasNext()) {
            ((C12060h) it.next()).f68975g.m66589c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m66139c(Session session) {
        boolean zHas;
        WaTypes.AccountSlot accountSlot = session.slot;
        C12089b c12089bM66118a = m66118a(accountSlot.appId, accountSlot.deviceMac);
        if (c12089bM66118a != null) {
            String str = session.slot.slotId;
            JsonObject jsonObject = c12089bM66118a.f69073h;
            if (jsonObject == null) {
                zHas = false;
            } else {
                String strM66492b = C12089b.m66492b(jsonObject, "stage");
                zHas = ("installed".equals(strM66492b) || "native_applied".equals(strM66492b)) ? !str.equals(C12089b.m66492b(jsonObject, "targetSlot")) : jsonObject.has("proof");
            }
            if (zHas) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized ArrayList m66144e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (Session session : this.f68793m.values()) {
            if (session.f68803e == null && !session.f68804f.isEmpty() && !m66139c(session)) {
                arrayList.add(session.slot);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Object m66141d(WaTypes.AccountSlot accountSlot) {
        Object obj;
        Objects.requireNonNull(accountSlot, "slot");
        obj = this.f68794n.get(accountSlot);
        if (obj == null) {
            obj = new Object();
            this.f68794n.put(accountSlot, obj);
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m66142d() {
        this.f68792l = null;
    }

    public DirectSessionClient(String str) {
        this(str, (C12056d) null);
    }

    public DirectSessionClient(String str, Context context) {
        this(str, new C12056d(str, context));
        if ((!m66129a(URI.create(WaEnvironment.TEST.origin())) && !m66129a(URI.create(WaEnvironment.PRODUCTION.origin()))) || this.f68781a.getPort() != -1) {
            C16412h0.m82600a("Android direct sessions require a fixed WatchChat environment");
            throw null;
        }
        this.f68787g = context.getPackageName();
        this.f68788h = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    public DirectSessionClient(String str, C12056d c12056d) {
        this(str, c12056d, new InterfaceC12133x() { // from class: ak.h
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12133x
            /* JADX INFO: renamed from: a */
            public final long mo1248a() {
                return System.currentTimeMillis();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DirectSessionClient(WaEnvironment waEnvironment, Context context) {
        this(waEnvironment.origin(), context);
        Objects.requireNonNull(waEnvironment, "environment");
    }

    /* JADX INFO: renamed from: b */
    public final Session m66132b(String str, String str2, String str3, String str4) {
        String str5;
        Session sessionM66116a;
        if (str == null || str.trim().isEmpty() || str.length() > 200) {
            str5 = "registered AppID is required";
        } else {
            if (str3 != null && str3.matches("[a-f0-9]{32}")) {
                String strM66567a = AbstractC12131w.m66567a(str2);
                synchronized (m66134b(str.trim(), strM66567a)) {
                    sessionM66116a = m66116a(str.trim(), strM66567a, str3, str4);
                }
                return sessionM66116a;
            }
            str5 = "32-character application channel is required";
        }
        C16412h0.m82600a(str5);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Object m66134b(String str, String str2) {
        Object obj;
        String str3 = str + SystemInfoUtil.COLON + str2;
        obj = this.f68795o.get(str3);
        if (obj == null) {
            obj = new Object();
            this.f68795o.put(str3, obj);
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C12055c m66133b() {
        try {
            C12055c c12055c = this.f68791k;
            if (c12055c != null) {
                return c12055c;
            }
            Context context = this.f68788h;
            if (context == null) {
                throw new WaException(WaErrorCode.NOT_READY, "Android lifecycle requires installed application context");
            }
            if (c12055c == null) {
                WaEnvironment waEnvironment = WaEnvironment.PRODUCTION;
                if (!m66129a(URI.create(waEnvironment.origin()))) {
                    waEnvironment = WaEnvironment.TEST;
                }
                this.f68791k = new C12055c(context, waEnvironment, this.f68797q);
            }
            return this.f68791k;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized JsonObject m66130b(WaTypes.AccountSlot accountSlot) {
        Session sessionM66113a = m66113a(accountSlot, false);
        long jM66562a = C12125t.m66562a() - sessionM66113a.f68813o;
        JsonObject jsonObject = sessionM66113a.f68812n;
        if (jsonObject != null && jM66562a >= 0 && jM66562a < 120000) {
            JsonObject jsonObjectDeepCopy = jsonObject.deepCopy();
            if ("business_only".equals(m66107a(jsonObjectDeepCopy, "authorizationMode"))) {
                jsonObjectDeepCopy.addProperty("remainingMs", Long.valueOf(Math.max(0L, jsonObjectDeepCopy.get("remainingMs").getAsLong() - jM66562a)));
            }
            return jsonObjectDeepCopy;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m66135b(WaTypes.AccountSlot accountSlot, String str) {
        boolean z10;
        String strM66120a;
        synchronized (m66141d(accountSlot)) {
            synchronized (this) {
                try {
                    Session sessionM66113a = m66113a(accountSlot, false);
                    z10 = sessionM66113a.f68799a.isEmpty() || sessionM66113a.f68799a.equals(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            strM66120a = m66120a(accountSlot, false, z10, false);
        }
        return strM66120a;
    }

    /* JADX INFO: renamed from: b */
    public static C12058f m66109b(Session session) {
        return new C12058f(session.slot, session.f68800b, session.f68803e, session.f68804f, session.f68805g, session.f68809k);
    }

    /* JADX INFO: renamed from: a */
    public final String m66119a(WaTypes.AccountSlot accountSlot) {
        return m66120a(accountSlot, true, false, false);
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    /* JADX INFO: renamed from: a */
    public final synchronized com.watchchat.whatsapp.sdk.internal.obfuscated.C12089b m66118a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    /* JADX INFO: renamed from: a */
    public final synchronized void m66127a(String str, String str2, String str3) {
        for (Session session : this.f68793m.values()) {
            if (session.slot.appId.equals(str) && session.slot.deviceMac.equals(str2) && session.f68803e == null && !session.slot.slotId.equals(str3)) {
                throw new WaException(WaErrorCode.CLOSED, "E_INDEPENDENT_AUTHORIZATION_CHANGED");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66128a(WaTypes.AccountSlot accountSlot, String str) throws Throwable {
        synchronized (this) {
            try {
                Session session = (Session) this.f68793m.get(accountSlot.slotId);
                if (session != null && session.slot.equals(accountSlot) && session.f68803e == null && (str == null || str.equals(session.f68804f))) {
                    if (!session.f68805g && (this.f68788h != null || this.f68791k != null)) {
                        session.f68805g = true;
                        m66121a(session);
                        InterfaceC12059g interfaceC12059g = this.f68792l;
                        InterfaceC12135y interfaceC12135y = this.f68782b;
                        if (interfaceC12135y != null) {
                            try {
                                ((C12056d) interfaceC12135y).m66343a(m66109b(session));
                            } catch (RuntimeException e10) {
                                e = e10;
                            }
                        }
                        e = null;
                        if (interfaceC12059g != null) {
                            try {
                                interfaceC12059g.mo1249a(accountSlot);
                            } catch (RuntimeException e11) {
                                if (e != null && e != e11) {
                                    e11.addSuppressed(e);
                                }
                                throw e11;
                            }
                        }
                        if (e == null) {
                            return true;
                        }
                        throw e;
                    }
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m66110a() {
        return this.f68784d.mo1248a();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized WaExitIntent m66117a(WaTypes.AccountSlot accountSlot, WaExitIntent.Mode mode) {
        try {
            HashMap map = this.f68793m;
            Objects.requireNonNull(accountSlot);
            Session session = (Session) map.get(accountSlot.slotId);
            if (session == null || !accountSlot.equals(session.slot)) {
                throw new WaException(WaErrorCode.UNAUTHORIZED, "missing exit identity");
            }
            WaExitIntent waExitIntent = session.f68803e;
            if (waExitIntent != null) {
                if (waExitIntent.mode == mode) {
                    return waExitIntent;
                }
                throw new WaException(WaErrorCode.INVALID_ARGUMENT, "retry the existing exit mode");
            }
            String string = UUID.randomUUID().toString();
            WaExitResult.Phase phase = WaExitResult.Phase.PENDING;
            WaExitIntent waExitIntent2 = new WaExitIntent(mode, string, new WaExitResult(phase, phase, WaExitResult.Phase.UNCONFIRMED, null, null, false));
            InterfaceC12135y interfaceC12135y = this.f68782b;
            if (interfaceC12135y != null) {
                ((C12056d) interfaceC12135y).m66343a(new C12058f(accountSlot, session.f68800b, waExitIntent2, session.f68804f, session.f68805g, false));
            }
            session.f68803e = waExitIntent2;
            m66121a(session);
            return waExitIntent2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66121a(Session session) {
        session.f68807i = null;
        session.f68808j = 0;
        session.f68810l = 0L;
        session.f68811m = 0L;
        WaTypes.AccountSlot accountSlot = session.slot;
        String str = accountSlot.appId + SystemInfoUtil.COLON + accountSlot.deviceMac;
        HashMap map = this.f68796p;
        WaTypes.AccountSlot accountSlot2 = session.slot;
        Long l10 = (Long) map.get(accountSlot2.appId + SystemInfoUtil.COLON + accountSlot2.deviceMac);
        map.put(str, Long.valueOf((l10 != null ? l10.longValue() : 0L) + 1));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Session m66114a(C12087a c12087a, String str, String str2) {
        Session sessionM66106a;
        try {
            String str3 = m66129a(URI.create(WaEnvironment.PRODUCTION.origin())) ? "production" : "test";
            String str4 = m66133b().f68921h;
            long jMo1248a = this.f68784d.mo1248a();
            JsonObject jsonObject = c12087a.f69064a;
            JsonObject asJsonObject = c12087a.f69065b.getAsJsonObject("targetScope");
            String[] strArr = {"environment", "platform", "sdkPlatform", "appId", "deviceMac", "sn", "accountSlot", "bindingId", "accountEpoch", "installationGeneration", "client_device_id"};
            for (int i10 = 0; i10 < 11; i10++) {
                String str5 = strArr[i10];
                if (m66107a(asJsonObject, str5).isEmpty() || !m66107a(asJsonObject, str5).equals(m66107a(jsonObject, str5))) {
                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "E_ANDROID_ADMISSION_IDENTITY");
                }
            }
            if (str3.equals(m66107a(asJsonObject, "environment")) && str4.equals(m66107a(asJsonObject, "client_device_id")) && str.equals(m66107a(asJsonObject, "appId")) && str2.equals(m66107a(asJsonObject, "deviceMac")) && "whatsapp".equals(m66107a(asJsonObject, "platform")) && HttpConstants.OS_TYPE_VALUE.equals(m66107a(asJsonObject, "sdkPlatform")) && m66107a(asJsonObject, "customerId").matches("[1-9][0-9]{0,19}") && (!jsonObject.has("customerId") || m66107a(asJsonObject, "customerId").equals(m66107a(jsonObject, "customerId")))) {
                sessionM66106a = m66106a(jsonObject, str, m66107a(asJsonObject, "sn"), str2, null, jMo1248a);
                JsonObject asJsonObject2 = c12087a.f69065b.getAsJsonObject("targetScope");
                InterfaceC12135y interfaceC12135y = this.f68782b;
                if (interfaceC12135y != null) {
                    ((C12056d) interfaceC12135y).m66343a(m66109b(sessionM66106a));
                }
                this.f68793m.put(sessionM66106a.slot.slotId, sessionM66106a);
                m66121a(sessionM66106a);
                JsonObject jsonObjectDeepCopy = asJsonObject2.deepCopy();
                JsonObject asJsonObject3 = c12087a.f69065b.getAsJsonObject(C11807bt.f67094by);
                JsonObject jsonObject2 = new JsonObject();
                JsonObject jsonObject3 = new JsonObject();
                String strM66107a = m66107a(asJsonObject3, "nativeLeasePolicyId");
                jsonObject2.addProperty("policyId", strM66107a);
                jsonObject3.addProperty("revision", m66107a(asJsonObject3, "renewalRevision"));
                jsonObject3.addProperty("policyId", strM66107a);
                jsonObject3.addProperty("mode", strM66107a.contains("no-renewal") ? asJsonObject2.get("environment").getAsString().equals("production") ? "production-no-renewal" : "test-no-renewal" : "renewal");
                jsonObjectDeepCopy.add("nativeAuthorizationPolicy", jsonObject3);
                jsonObjectDeepCopy.add("whatsappNativeLease", jsonObject2);
                jsonObjectDeepCopy.add("whatsappAuthorizationMode", new JsonObject());
                jsonObjectDeepCopy.addProperty("admissionVerified", Boolean.TRUE);
                sessionM66106a.f68807i = jsonObjectDeepCopy;
                sessionM66106a.f68811m = this.f68784d.mo1248a();
                sessionM66106a.f68812n = c12087a.f69065b.deepCopy();
                sessionM66106a.f68813o = C12125t.m66562a();
            } else {
                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "E_ANDROID_ADMISSION_IDENTITY");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sessionM66106a;
    }

    /* JADX INFO: renamed from: a */
    public final void m66122a(Session session, long j10, boolean z10) throws Throwable {
        try {
            synchronized (this) {
                try {
                    WaTypes.AccountSlot accountSlot = session.slot;
                    String str = accountSlot.appId;
                    String str2 = accountSlot.deviceMac;
                    Long l10 = (Long) this.f68796p.get(str + SystemInfoUtil.COLON + str2);
                    if ((l10 == null ? 0L : l10.longValue()) != j10) {
                        throw new WaException(WaErrorCode.CLOSED, "device changed during enrollment");
                    }
                    InterfaceC12135y interfaceC12135y = this.f68782b;
                    if (interfaceC12135y != null) {
                        ((C12056d) interfaceC12135y).m66343a(m66109b(session));
                    }
                    this.f68793m.put(session.slot.slotId, session);
                    m66121a(session);
                    if (z10) {
                        m66148i(session.slot);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (RuntimeException e10) {
            try {
                m66112a("/api/v1/whatsapp/direct/token/revoke", new JsonObject(), session.f68799a);
            } catch (RuntimeException unused) {
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Session m66115a(C12139l c12139l, C12060h c12060h) {
        Session sessionM66106a;
        try {
            WaExitIntent waExitIntentExitIntent = exitIntent(c12139l.f69154b);
            if (waExitIntentExitIntent != null && c12139l.f69155c.equals(waExitIntentExitIntent.requestId) && c12139l.f69156d.equals(c12060h.m66354b(c12139l.f69154b, waExitIntentExitIntent))) {
                JsonObject jsonObject = c12139l.f69153a;
                WaTypes.AccountSlot accountSlot = c12139l.f69154b;
                sessionM66106a = m66106a(jsonObject, accountSlot.appId, accountSlot.serverSn, accountSlot.deviceMac, null, this.f68784d.mo1248a());
                for (Session session : this.f68793m.values()) {
                    if (session.slot.appId.equals(sessionM66106a.slot.appId) && session.slot.deviceMac.equals(sessionM66106a.slot.deviceMac) && session.f68803e == null && !session.slot.equals(sessionM66106a.slot)) {
                        throw new WaException(WaErrorCode.CLOSED, "E_INDEPENDENT_AUTHORIZATION_CHANGED");
                    }
                }
                Session session2 = (Session) this.f68793m.get(sessionM66106a.slot.slotId);
                if (session2 != null && session2.f68803e != null) {
                    throw new WaException(WaErrorCode.CLOSED, "E_INDEPENDENT_AUTHORIZATION_OBSOLETE");
                }
                InterfaceC12135y interfaceC12135y = this.f68782b;
                if (interfaceC12135y != null) {
                    ((C12056d) interfaceC12135y).m66343a(m66109b(sessionM66106a));
                }
                this.f68793m.put(sessionM66106a.slot.slotId, sessionM66106a);
                m66121a(sessionM66106a);
            } else {
                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "E_INDEPENDENT_AUTHORIZATION_IDENTITY");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sessionM66106a;
    }

    /* JADX INFO: renamed from: a */
    public final Session m66113a(WaTypes.AccountSlot accountSlot, boolean z10) {
        WaErrorCode waErrorCode;
        String str;
        WaErrorCode waErrorCode2;
        String str2;
        Session session = (Session) this.f68793m.get(accountSlot.slotId);
        if (session != null && session.slot.equals(accountSlot)) {
            if (session.f68803e != null && !z10) {
                C0315s1.m1252a(WaErrorCode.CLOSED, "account exit must finish before use");
                return null;
            }
            if (session.f68805g && !z10) {
                waErrorCode2 = WaErrorCode.UNAUTHORIZED;
                str2 = "account recovery was stopped";
            } else if (z10 || !m66139c(session)) {
                WaExitIntent waExitIntent = session.f68803e;
                if (waExitIntent == null || waExitIntent.result.serverUnbind != WaExitResult.Phase.COMPLETE) {
                    return session;
                }
                waErrorCode = WaErrorCode.UNAUTHORIZED;
                str = "account exit already completed";
            } else {
                waErrorCode2 = WaErrorCode.CLOSED;
                str2 = "E_ANDROID_ADMISSION_SUPERSEDED";
            }
            C0315s1.m1252a(waErrorCode2, str2);
            return null;
        }
        waErrorCode = WaErrorCode.UNAUTHORIZED;
        str = "direct account slot has no session";
        C0315s1.m1252a(waErrorCode, str);
        return null;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0181 */
    /* JADX WARN: Code duplicated, block: B:166:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x011f A[EDGE_INSN: B:187:0x011f->B:86:0x011f BREAK  A[LOOP:0: B:83:0x0110->B:85:0x0115], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0115 A[Catch: all -> 0x0089, RuntimeException -> 0x0184, LOOP:0: B:83:0x0110->B:85:0x0115, LOOP_END, TryCatch #1 {RuntimeException -> 0x0184, blocks: (B:82:0x0100, B:83:0x0110, B:85:0x0115, B:86:0x011f, B:87:0x0133, B:110:0x0183), top: B:168:0x0100, outer: #5 }] */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0182, code lost:
    
        r0 = th;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m66120a(WaTypes.AccountSlot accountSlot, boolean z10, boolean z11, boolean z12) {
        Session sessionM66113a;
        WaExitIntent waExitIntent;
        boolean z13;
        String str;
        boolean z14;
        String[] strArr;
        JsonObject jsonObject;
        int i10;
        int i11;
        Session sessionM66106a;
        InterfaceC12135y interfaceC12135y;
        String str2;
        InterfaceC12135y interfaceC12135y2;
        synchronized (m66141d(accountSlot)) {
            synchronized (this) {
                try {
                    sessionM66113a = m66113a(accountSlot, z10);
                    waExitIntent = sessionM66113a.f68803e;
                    z13 = false;
                    if (sessionM66113a.f68802d && (interfaceC12135y2 = this.f68782b) != null) {
                        ((C12056d) interfaceC12135y2).m66343a(m66109b(sessionM66113a));
                        sessionM66113a.f68802d = false;
                    }
                    str = sessionM66113a.f68804f;
                    z14 = z12 && !z10 && !(this.f68788h == null && this.f68791k == null) && !str.isEmpty() && m66133b().f68923j && this.f68784d.mo1248a() - sessionM66113a.f68806h >= 5000;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z14) {
                try {
                    JsonObject jsonObjectM66274a = m66133b().m66274a(accountSlot, str);
                    synchronized (this) {
                        m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                        sessionM66113a.f68806h = this.f68784d.mo1248a();
                    }
                    if (C12055c.m66266b(jsonObjectM66274a, "cleanupRequired")) {
                        m66128a(accountSlot, (String) null);
                        throw new WaException(WaErrorCode.UNAUTHORIZED, "account_reset_required");
                    }
                    synchronized (this) {
                        m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                    }
                    if (!z11 || sessionM66113a.f68801c <= this.f68784d.mo1248a() + 60000) {
                        try {
                            strArr = new String[]{"refreshToken", sessionM66113a.f68800b};
                            jsonObject = new JsonObject();
                            i10 = 0;
                            while (true) {
                                i11 = i10 + 1;
                                if (i11 >= 2) {
                                    break;
                                }
                                jsonObject.addProperty(strArr[i10], strArr[i11]);
                                i10 += 2;
                            }
                            sessionM66106a = m66106a(m66112a("/api/v1/whatsapp/direct/token/refresh", jsonObject, (String) null), accountSlot.appId, accountSlot.serverSn, accountSlot.deviceMac, accountSlot, this.f68784d.mo1248a());
                            synchronized (this) {
                                m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                                sessionM66106a.f68803e = sessionM66113a.f68803e;
                                sessionM66106a.f68805g = sessionM66113a.f68805g;
                                sessionM66106a.f68807i = sessionM66113a.f68807i;
                                sessionM66106a.f68806h = sessionM66113a.f68806h;
                                sessionM66106a.f68808j = sessionM66113a.f68808j;
                                sessionM66106a.f68809k = sessionM66113a.f68809k;
                                sessionM66106a.f68810l = sessionM66113a.f68810l;
                                sessionM66106a.f68811m = sessionM66113a.f68811m;
                                this.f68793m.put(accountSlot.slotId, sessionM66106a);
                                try {
                                    interfaceC12135y = this.f68782b;
                                    if (interfaceC12135y != null) {
                                        try {
                                            ((C12056d) interfaceC12135y).m66343a(m66109b(sessionM66106a));
                                        } catch (RuntimeException e10) {
                                            sessionM66106a.f68802d = true;
                                            throw e10;
                                        }
                                    }
                                    sessionM66113a = sessionM66106a;
                                    synchronized (this) {
                                        m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                                        str2 = sessionM66113a.f68799a;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sessionM66113a = sessionM66106a;
                                    while (true) {
                                        throw th;
                                    }
                                }
                            }
                        } catch (RuntimeException e11) {
                            synchronized (this) {
                                m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                                if (!z11 && !sessionM66113a.f68802d && (e11 instanceof WaException) && ((WaException) e11).retryable() && !sessionM66113a.f68799a.isEmpty() && sessionM66113a.f68801c > this.f68784d.mo1248a() + 20000) {
                                    return sessionM66113a.f68799a;
                                }
                                if (!z10 && !sessionM66113a.f68802d && (e11 instanceof WaException) && (((WaException) e11).code() == WaErrorCode.UNAUTHORIZED || ((WaException) e11).code() == WaErrorCode.ACCOUNT_MISMATCH)) {
                                    z13 = true;
                                }
                                if (z13 && this.f68788h == null && this.f68791k == null) {
                                    m66121a(sessionM66113a);
                                    this.f68793m.remove(accountSlot.slotId);
                                    InterfaceC12135y interfaceC12135y3 = this.f68782b;
                                    if (interfaceC12135y3 != null) {
                                        ((C12056d) interfaceC12135y3).m66344a(accountSlot.slotId);
                                    }
                                }
                                if (z13 && (this.f68788h != null || this.f68791k != null)) {
                                    m66128a(accountSlot, (String) null);
                                }
                                throw e11;
                            }
                        }
                    } else {
                        synchronized (this) {
                            m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                            str2 = sessionM66113a.f68799a;
                        }
                    }
                } catch (WaException e12) {
                    boolean z15 = e12.retryable() && (e12.code() == WaErrorCode.NETWORK || e12.code() == WaErrorCode.RATE_LIMITED);
                    synchronized (this) {
                        try {
                            m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                            if (!z15 || sessionM66113a.f68799a.isEmpty() || sessionM66113a.f68801c <= this.f68784d.mo1248a()) {
                                z15 = false;
                            } else {
                                sessionM66113a.f68806h = this.f68784d.mo1248a();
                            }
                            if (!z15) {
                                if (e12.code() == WaErrorCode.UNAUTHORIZED || e12.code() == WaErrorCode.ACCOUNT_MISMATCH) {
                                    m66128a(accountSlot, (String) null);
                                }
                                throw e12;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } else {
                synchronized (this) {
                    m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                    if (!z11) {
                        strArr = new String[]{"refreshToken", sessionM66113a.f68800b};
                        jsonObject = new JsonObject();
                        i10 = 0;
                        while (true) {
                            i11 = i10 + 1;
                            if (i11 >= 2) {
                                break;
                                break;
                            }
                            jsonObject.addProperty(strArr[i10], strArr[i11]);
                            i10 += 2;
                        }
                        sessionM66106a = m66106a(m66112a("/api/v1/whatsapp/direct/token/refresh", jsonObject, (String) null), accountSlot.appId, accountSlot.serverSn, accountSlot.deviceMac, accountSlot, this.f68784d.mo1248a());
                        synchronized (this) {
                            m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                            sessionM66106a.f68803e = sessionM66113a.f68803e;
                            sessionM66106a.f68805g = sessionM66113a.f68805g;
                            sessionM66106a.f68807i = sessionM66113a.f68807i;
                            sessionM66106a.f68806h = sessionM66113a.f68806h;
                            sessionM66106a.f68808j = sessionM66113a.f68808j;
                            sessionM66106a.f68809k = sessionM66113a.f68809k;
                            sessionM66106a.f68810l = sessionM66113a.f68810l;
                            sessionM66106a.f68811m = sessionM66113a.f68811m;
                            this.f68793m.put(accountSlot.slotId, sessionM66106a);
                            interfaceC12135y = this.f68782b;
                            if (interfaceC12135y != null) {
                                ((C12056d) interfaceC12135y).m66343a(m66109b(sessionM66106a));
                            }
                            sessionM66113a = sessionM66106a;
                            synchronized (this) {
                                m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                                str2 = sessionM66113a.f68799a;
                            }
                        }
                    } else {
                        strArr = new String[]{"refreshToken", sessionM66113a.f68800b};
                        jsonObject = new JsonObject();
                        i10 = 0;
                        while (true) {
                            i11 = i10 + 1;
                            if (i11 >= 2) {
                                break;
                                break;
                            }
                            jsonObject.addProperty(strArr[i10], strArr[i11]);
                            i10 += 2;
                        }
                        sessionM66106a = m66106a(m66112a("/api/v1/whatsapp/direct/token/refresh", jsonObject, (String) null), accountSlot.appId, accountSlot.serverSn, accountSlot.deviceMac, accountSlot, this.f68784d.mo1248a());
                        synchronized (this) {
                            m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                            sessionM66106a.f68803e = sessionM66113a.f68803e;
                            sessionM66106a.f68805g = sessionM66113a.f68805g;
                            sessionM66106a.f68807i = sessionM66113a.f68807i;
                            sessionM66106a.f68806h = sessionM66113a.f68806h;
                            sessionM66106a.f68808j = sessionM66113a.f68808j;
                            sessionM66106a.f68809k = sessionM66113a.f68809k;
                            sessionM66106a.f68810l = sessionM66113a.f68810l;
                            sessionM66106a.f68811m = sessionM66113a.f68811m;
                            this.f68793m.put(accountSlot.slotId, sessionM66106a);
                            interfaceC12135y = this.f68782b;
                            if (interfaceC12135y != null) {
                                ((C12056d) interfaceC12135y).m66343a(m66109b(sessionM66106a));
                            }
                            sessionM66113a = sessionM66106a;
                            synchronized (this) {
                                m66125a(accountSlot, sessionM66113a, waExitIntent, z10);
                                str2 = sessionM66113a.f68799a;
                            }
                        }
                    }
                }
            }
            throw th;
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static Session m66106a(JsonObject jsonObject, String str, String str2, String str3, WaTypes.AccountSlot accountSlot, long j10) {
        long asLong;
        String strM66567a = AbstractC12131w.m66567a(str3);
        String strM66107a = m66107a(jsonObject, "partnerId");
        String strM66107a2 = m66107a(jsonObject, "appId");
        String strM66107a3 = m66107a(jsonObject, "sn");
        String strM66107a4 = m66107a(jsonObject, "deviceMac");
        String strM66107a5 = m66107a(jsonObject, "accountSlot");
        String strM66107a6 = m66107a(jsonObject, "accessToken");
        String strM66107a7 = m66107a(jsonObject, "refreshToken");
        try {
            asLong = jsonObject.get("accessExpiresAt").getAsLong();
        } catch (RuntimeException unused) {
            asLong = 0;
        }
        if (!str.equals(strM66107a2) || !str2.equals(strM66107a3) || !strM66567a.equals(strM66107a4) || !strM66107a5.matches("wa1_[0-9a-f]{64}") || !strM66107a6.matches("wc1_d_a_[A-Za-z0-9_-]{40,60}") || !strM66107a7.matches("wc1_d_r_[A-Za-z0-9_-]{40,60}") || asLong <= 5000 + j10) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "direct session identity mismatch");
            return null;
        }
        try {
            WaTypes.AccountSlot accountSlot2 = new WaTypes.AccountSlot(strM66107a, strM66107a2, strM66567a, strM66107a3, strM66107a5);
            if (accountSlot == null || accountSlot.equals(accountSlot2)) {
                return new Session(accountSlot2, strM66107a6, strM66107a7, asLong);
            }
            C0315s1.m1252a(WaErrorCode.ACCOUNT_MISMATCH, "direct refresh changed account slot");
            return null;
        } catch (RuntimeException unused2) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "invalid direct account identity");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final JsonObject m66112a(String str, JsonObject jsonObject, String str2) throws Throwable {
        Throwable th2;
        WaDiagnostics waDiagnostics;
        long jNanoTime = System.nanoTime();
        this.f68798r.set(Long.valueOf(jNanoTime));
        RuntimeException runtimeException = null;
        try {
            JsonObject jsonObjectMo1245a = this.f68783c.mo1245a(str, jsonObject, str2);
            this.f68798r.remove();
            WaDiagnostics waDiagnostics2 = this.f68797q;
            if (waDiagnostics2 != null) {
                waDiagnostics2.record(WaDiagnostics.Event.AUTHORIZATION, null, null, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, false);
            }
            return jsonObjectMo1245a;
        } catch (RuntimeException e10) {
            runtimeException = e10;
            try {
                throw runtimeException;
            } catch (Throwable th3) {
                th = th3;
                th2 = th;
                this.f68798r.remove();
                waDiagnostics = this.f68797q;
                if (waDiagnostics != null) {
                    throw th2;
                }
                waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, null, runtimeException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, false);
                throw th2;
            }
        } catch (Throwable th4) {
            th = th4;
            th2 = th;
            this.f68798r.remove();
            waDiagnostics = this.f68797q;
            if (waDiagnostics != null) {
                throw th2;
            }
            waDiagnostics.record(WaDiagnostics.Event.AUTHORIZATION, null, runtimeException, (System.nanoTime() - jNanoTime) / 1000000, jNanoTime, false);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66108a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            if (byteArrayOutputStream.size() > 16384 - i10) {
                C2923a0.m12816a("response too large");
                return null;
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66123a(WaTypes.AccountSlot accountSlot, int i10, long j10) {
        try {
            Session sessionM66113a = m66113a(accountSlot, false);
            if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6) {
                throw new IllegalArgumentException("unsupported native lease version");
            }
            if (i10 == 6 && j10 != 900000) {
                throw new WaException(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
            }
            if (i10 == 5 && ((!m66129a(URI.create(WaEnvironment.TEST.origin())) && !m66129a(URI.create(WaEnvironment.PRODUCTION.origin()))) || j10 != 0)) {
                throw new WaException(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
            }
            sessionM66113a.f68808j = i10;
            sessionM66113a.f68810l = j10;
            boolean z10 = i10 == 5;
            if (sessionM66113a.f68809k != z10) {
                sessionM66113a.f68809k = z10;
                InterfaceC12135y interfaceC12135y = this.f68782b;
                if (interfaceC12135y != null) {
                    ((C12056d) interfaceC12135y).m66343a(m66109b(sessionM66113a));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66126a(WaTypes.AccountSlot accountSlot, WaExitResult waExitResult) {
        WaExitIntent waExitIntent;
        String str;
        WaTypes.AccountSlot accountSlot2;
        try {
            Session session = (Session) this.f68793m.get(accountSlot.slotId);
            if (session != null && accountSlot.equals(session.slot) && (waExitIntent = session.f68803e) != null) {
                WaExitIntent waExitIntentM66199a = waExitIntent.m66199a(waExitResult);
                WaExitResult.Phase phase = waExitResult.serverUnbind;
                WaExitResult.Phase phase2 = WaExitResult.Phase.COMPLETE;
                String str2 = phase == phase2 ? "" : session.f68800b;
                if (phase == phase2) {
                    str = "";
                } else {
                    str = session.f68804f;
                }
                String str3 = str;
                InterfaceC12135y interfaceC12135y = this.f68782b;
                if (interfaceC12135y != null) {
                    accountSlot2 = accountSlot;
                    ((C12056d) interfaceC12135y).m66343a(new C12058f(accountSlot2, str2, waExitIntentM66199a, str3, session.f68805g, false));
                } else {
                    accountSlot2 = accountSlot;
                }
                session.f68803e = waExitIntentM66199a;
                session.f68804f = str3;
                m66121a(session);
                AbstractC12068G.m66439a(accountSlot2, "local_cleanup", waExitResult.localCleanup == phase2 ? "succeeded" : "pending");
                AbstractC12068G.m66439a(accountSlot2, "platform_logout", waExitResult.thirdPartyLogout == phase2 ? "succeeded" : "not_confirmed");
                AbstractC12068G.m66439a(accountSlot2, "cleanup_ack", waExitResult.cleanupAcknowledgement == phase2 ? "succeeded" : "pending");
                if (str2.isEmpty()) {
                    session.f68799a = "";
                    session.f68800b = "";
                    session.f68801c = 0L;
                }
            } else {
                throw new WaException(WaErrorCode.UNAUTHORIZED, "missing exit intent");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66124a(WaTypes.AccountSlot accountSlot, JsonObject jsonObject) {
        WaExitIntent waExitIntent;
        try {
            Session session = (Session) this.f68793m.get(accountSlot.slotId);
            if (session == null || !session.slot.equals(accountSlot) || (waExitIntent = session.f68803e) == null) {
                throw new WaException(WaErrorCode.UNAUTHORIZED, "missing exit intent");
            }
            WaExitIntent waExitIntent2 = new WaExitIntent(waExitIntent.mode, waExitIntent.requestId, waExitIntent.result, jsonObject);
            InterfaceC12135y interfaceC12135y = this.f68782b;
            if (interfaceC12135y != null) {
                ((C12056d) interfaceC12135y).m66343a(new C12058f(accountSlot, session.f68800b, waExitIntent2, session.f68804f, session.f68805g, false));
            }
            session.f68803e = waExitIntent2;
            m66121a(session);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66125a(WaTypes.AccountSlot accountSlot, Session session, WaExitIntent waExitIntent, boolean z10) {
        Session sessionM66113a = m66113a(accountSlot, z10);
        if (sessionM66113a == session && sessionM66113a.f68803e == waExitIntent) {
            return;
        }
        C0315s1.m1252a(WaErrorCode.CLOSED, "direct account changed during request");
    }

    /* JADX INFO: renamed from: a */
    public static String m66107a(JsonObject jsonObject, String str) {
        try {
            return jsonObject.get(str).getAsString();
        } catch (RuntimeException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66129a(URI uri) {
        return this.f68781a.getScheme().equalsIgnoreCase(uri.getScheme()) && this.f68781a.getHost().equalsIgnoreCase(uri.getHost()) && this.f68781a.getPort() == uri.getPort();
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66111a(JsonObject jsonObject) {
        JsonObject asJsonObject;
        JsonObject jsonObjectDeepCopy;
        String strM66489a;
        JsonObject jsonObjectM66291d = m66133b().m66291d();
        jsonObject.remove("whatsappAuthorizationMode");
        C12055c c12055cM66133b = m66133b();
        synchronized (c12055cM66133b.f68924k) {
            JsonObject jsonObject2 = c12055cM66133b.f68933t;
            asJsonObject = null;
            jsonObjectDeepCopy = jsonObject2 == null ? null : jsonObject2.deepCopy();
        }
        if (jsonObjectDeepCopy != null) {
            jsonObject.add("whatsappAuthorizationMode", jsonObjectDeepCopy);
        }
        jsonObject.remove("whatsappNativeLease");
        if (jsonObjectM66291d != null) {
            if (jsonObject.has("nativeAuthorizationPolicy") && jsonObject.get("nativeAuthorizationPolicy").isJsonObject()) {
                asJsonObject = jsonObject.getAsJsonObject("nativeAuthorizationPolicy");
            }
            if ("wa-lease-3600000-900000-v1".equals(C12055c.m66269f(jsonObjectM66291d, "policyId"))) {
                if (asJsonObject != null && asJsonObject.entrySet().size() == 3 && (strM66489a = AbstractC12088a0.m66489a(asJsonObject, "revision")) != null && strM66489a.matches("[1-9][0-9]{0,19}")) {
                    String strM66489a2 = AbstractC12088a0.m66489a(asJsonObject, "mode");
                    String strM66489a3 = AbstractC12088a0.m66489a(asJsonObject, "policyId");
                    WaEnvironment waEnvironment = WaEnvironment.PRODUCTION;
                    boolean zM66129a = m66129a(URI.create(waEnvironment.origin()));
                    String str = zM66129a ? "production-no-renewal" : "test-no-renewal";
                    String str2 = (zM66129a ? waEnvironment : WaEnvironment.TEST) == waEnvironment ? "wa-production-no-renewal-v1" : "wa-test-no-renewal-v1";
                    if (str.equals(strM66489a2) && str2.equals(strM66489a3)) {
                        jsonObjectM66291d = m66133b().m66292e();
                        if (jsonObjectM66291d == null) {
                            C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                            return null;
                        }
                    } else if (!"renewal".equals(strM66489a2) || !"wa-lease-3600000-900000-v1".equals(strM66489a3)) {
                        C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                        return null;
                    }
                } else {
                    C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                    return null;
                }
            } else if (asJsonObject != null && !"renewal".equals(AbstractC12088a0.m66489a(asJsonObject, "mode"))) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                return null;
            }
            jsonObject.add("whatsappNativeLease", jsonObjectM66291d);
        }
        return jsonObject;
    }
}
