package com.watchchat.whatsapp.sdk;

import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.watchchat.whatsapp.sdk.DirectAuthorization;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12121r;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12090b0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12107k;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12109l;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12113n;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12091c;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12111m;
import com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12115o;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HttpsURLConnection;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class DirectAuthorization {

    /* JADX INFO: renamed from: h */
    public static final ThreadLocal f68772h = new ThreadLocal();

    /* JADX INFO: renamed from: i */
    public static final C12107k f68773i = new C12107k();

    /* JADX INFO: renamed from: a */
    public final URI f68774a;

    /* JADX INFO: renamed from: b */
    public final AccessTokenProvider f68775b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12111m f68776c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12115o f68777d;

    /* JADX INFO: renamed from: e */
    public final C12107k f68778e;

    /* JADX INFO: renamed from: f */
    public final ConcurrentHashMap f68779f;

    /* JADX INFO: renamed from: g */
    public volatile WaDiagnostics f68780g;

    public interface AccessTokenProvider {
        String currentAccessToken(WaTypes.AccountSlot accountSlot);
    }

    public interface NativeLeaseBinding {
        default String authorizationModeChallenge(String str) {
            return null;
        }

        default boolean authorizationModePolling() {
            return false;
        }

        String challenge();

        void install(String str);

        default WaAuthorizationStatus installAuthorizationMode(String str) {
            throw new WaException(WaErrorCode.NOT_READY, "authorization mode is not supported");
        }

        void invalidate();

        default String nativeLeasePolicyId() {
            return "wa-lease-600000-120000-v1";
        }

        default String nativeLeasePolicyRevision() {
            return "";
        }

        default int nativeProtocolVersion() {
            return 2;
        }

        default void reject() {
            invalidate();
        }

        default String requirementPolicyRevision() {
            return "";
        }

        default WaAuthorizationStatus restoreTestPermit() {
            return null;
        }

        void verify();
    }

    public DirectAuthorization(String str, AccessTokenProvider accessTokenProvider) {
        InterfaceC12111m interfaceC12111m;
        if (accessTokenProvider instanceof DirectSessionClient) {
            final DirectSessionClient directSessionClient = (DirectSessionClient) accessTokenProvider;
            interfaceC12111m = new InterfaceC12111m() { // from class: ak.a
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12111m
                /* JADX INFO: renamed from: a */
                public final long mo1242a() {
                    return directSessionClient.m66110a();
                }
            };
        } else {
            interfaceC12111m = new InterfaceC12111m() { // from class: ak.b
                @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12111m
                /* JADX INFO: renamed from: a */
                public final long mo1242a() {
                    return System.currentTimeMillis();
                }
            };
        }
        InterfaceC12115o interfaceC12115o = new InterfaceC12115o() { // from class: ak.c
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12115o
            /* JADX INFO: renamed from: a */
            public final JsonObject mo1244a(URI uri, String str2) {
                return DirectAuthorization.m66095a(uri, str2);
            }
        };
        C12107k c12107k = f68773i;
        this.f68779f = new ConcurrentHashMap();
        Objects.requireNonNull(accessTokenProvider, "tokens");
        this.f68775b = accessTokenProvider;
        this.f68776c = interfaceC12111m;
        this.f68777d = interfaceC12115o;
        Objects.requireNonNull(c12107k, "nativeTransport");
        this.f68778e = c12107k;
        try {
            Objects.requireNonNull(str, "baseUrl");
            URI uriCreate = URI.create(str);
            if (!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equalsIgnoreCase(uriCreate.getScheme()) || uriCreate.getHost() == null || uriCreate.getUserInfo() != null || uriCreate.getQuery() != null || uriCreate.getFragment() != null || (!uriCreate.getPath().isEmpty() && !WatchConstant.FAT_FS_ROOT.equals(uriCreate.getPath()))) {
                C16412h0.m82600a("baseUrl must be an HTTPS origin");
                throw null;
            }
            if (!(accessTokenProvider instanceof DirectSessionClient) || ((DirectSessionClient) accessTokenProvider).m66129a(uriCreate)) {
                this.f68774a = uriCreate.resolve("/api/v1/whatsapp/direct/context");
            } else {
                C16412h0.m82600a("session and authorization environments must match");
                throw null;
            }
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("invalid server URL", e10);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18671. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    /* JADX INFO: renamed from: a */
    public final boolean m66105a(com.watchchat.whatsapp.sdk.WaTypes.AccountSlot r43, boolean r44, boolean r45) {
        /*
            Method dump skipped, instruction units count: 1867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.watchchat.whatsapp.sdk.DirectAuthorization.m66105a(com.watchchat.whatsapp.sdk.WaTypes$AccountSlot, boolean, boolean):boolean");
    }

    public void bindNative(WaTypes.AccountSlot accountSlot, NativeLeaseBinding nativeLeaseBinding) {
        C12057e c12057eM66103a = m66103a(accountSlot);
        synchronized (c12057eM66103a) {
            try {
                if (c12057eM66103a.f68957d != null && c12057eM66103a.f68957d != nativeLeaseBinding) {
                    throw new IllegalStateException("native authorization slot is already bound");
                }
                c12057eM66103a.f68956c++;
                c12057eM66103a.f68955b = null;
                Objects.requireNonNull(nativeLeaseBinding);
                c12057eM66103a.f68957d = nativeLeaseBinding;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9 A[LOOP:0: B:56:0x00a0->B:74:0x00e9, LOOP_END] */
    public JsonObject installationState(WaTypes.AccountSlot accountSlot) {
        DirectSessionClient.Session sessionM66113a;
        JsonObject jsonObjectDeepCopy;
        String strM66120a;
        DirectSessionClient.Session sessionM66113a2;
        int i10;
        JsonObject jsonObjectM66284b;
        JsonObject jsonObjectM66111a;
        AccessTokenProvider accessTokenProvider = this.f68775b;
        if (!(accessTokenProvider instanceof DirectSessionClient)) {
            C0315s1.m1252a(WaErrorCode.NOT_READY, "managed installation metadata requires Android direct sessions");
            return null;
        }
        DirectSessionClient directSessionClient = (DirectSessionClient) accessTokenProvider;
        Objects.requireNonNull(accountSlot, "slot");
        synchronized (directSessionClient.m66141d(accountSlot)) {
            synchronized (directSessionClient) {
                try {
                    sessionM66113a = directSessionClient.m66113a(accountSlot, false);
                    JsonObject jsonObject = sessionM66113a.f68807i;
                    jsonObjectDeepCopy = jsonObject == null ? null : jsonObject.deepCopy();
                    if (jsonObjectDeepCopy != null && jsonObjectDeepCopy.has("nativeAuthorizationPolicy")) {
                        long jMo1248a = directSessionClient.f68784d.mo1248a();
                        long j10 = sessionM66113a.f68811m;
                        if (jMo1248a < j10 || jMo1248a - j10 >= 900000) {
                            jsonObjectDeepCopy = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (jsonObjectDeepCopy == null) {
                strM66120a = directSessionClient.m66120a(accountSlot, false, false, false);
                synchronized (directSessionClient) {
                    sessionM66113a2 = directSessionClient.m66113a(accountSlot, false);
                }
                for (i10 = 0; i10 < 2; i10++) {
                    try {
                        jsonObjectM66284b = directSessionClient.m66133b().m66284b(accountSlot, strM66120a);
                        jsonObjectM66111a = directSessionClient.m66111a(jsonObjectM66284b.deepCopy());
                        synchronized (directSessionClient) {
                            try {
                                directSessionClient.m66125a(accountSlot, sessionM66113a2, (WaExitIntent) null, false);
                                JsonElement jsonElement = jsonObjectM66111a.get("accountSlot");
                                if (!jsonObjectM66111a.has("whatsappNativeLease") && (jsonElement == null || !jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString() || !accountSlot.slotId.equals(jsonElement.getAsString()))) {
                                    if (i10 == 0) {
                                        throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "native metadata account slot mismatch");
                                    }
                                }
                                sessionM66113a2.f68807i = jsonObjectM66284b.deepCopy();
                                sessionM66113a2.f68811m = directSessionClient.f68784d.mo1248a();
                                return jsonObjectM66111a;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (WaException e10) {
                        if (e10.code() == WaErrorCode.UNAUTHORIZED || e10.code() == WaErrorCode.ACCOUNT_MISMATCH) {
                            directSessionClient.m66128a(accountSlot, (String) null);
                        }
                        throw e10;
                    }
                }
                throw new AssertionError("native metadata read did not complete");
            }
            if (!jsonObjectDeepCopy.has("admissionVerified")) {
                jsonObjectDeepCopy = directSessionClient.m66111a(jsonObjectDeepCopy);
            }
            synchronized (directSessionClient) {
                try {
                    directSessionClient.m66125a(accountSlot, sessionM66113a, (WaExitIntent) null, false);
                    JsonElement jsonElement2 = jsonObjectDeepCopy.get("accountSlot");
                    if (jsonObjectDeepCopy.has("whatsappNativeLease") && (jsonElement2 == null || !jsonElement2.isJsonPrimitive() || !jsonElement2.getAsJsonPrimitive().isString() || !accountSlot.slotId.equals(jsonElement2.getAsString()))) {
                        sessionM66113a.f68807i = null;
                        strM66120a = directSessionClient.m66120a(accountSlot, false, false, false);
                        synchronized (directSessionClient) {
                            sessionM66113a2 = directSessionClient.m66113a(accountSlot, false);
                            while (true) {
                                jsonObjectM66284b = directSessionClient.m66133b().m66284b(accountSlot, strM66120a);
                                jsonObjectM66111a = directSessionClient.m66111a(jsonObjectM66284b.deepCopy());
                                synchronized (directSessionClient) {
                                    directSessionClient.m66125a(accountSlot, sessionM66113a2, (WaExitIntent) null, false);
                                    JsonElement jsonElement3 = jsonObjectM66111a.get("accountSlot");
                                    if (!jsonObjectM66111a.has("whatsappNativeLease")) {
                                        break;
                                    }
                                    if (i10 == 0) {
                                        throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "native metadata account slot mismatch");
                                    }
                                }
                            }
                            sessionM66113a2.f68807i = jsonObjectM66284b.deepCopy();
                            sessionM66113a2.f68811m = directSessionClient.f68784d.mo1248a();
                            return jsonObjectM66111a;
                        }
                    }
                    return jsonObjectDeepCopy;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            throw th;
        }
    }

    public void invalidate(WaTypes.AccountSlot accountSlot) {
        Objects.requireNonNull(accountSlot, "slot");
        C12057e c12057eM66103a = m66103a(accountSlot);
        synchronized (c12057eM66103a) {
            try {
                c12057eM66103a.f68956c++;
                c12057eM66103a.f68955b = null;
                if (c12057eM66103a.f68957d != null) {
                    c12057eM66103a.f68957d.invalidate();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public WaAuthorizationStatus leaseStatus(WaTypes.AccountSlot accountSlot) {
        C12113n c12113n;
        NativeLeaseBinding nativeLeaseBinding;
        int i10;
        String str;
        boolean z10;
        ConcurrentHashMap concurrentHashMap = this.f68779f;
        Objects.requireNonNull(accountSlot, "slot");
        C12057e c12057e = (C12057e) concurrentHashMap.get(accountSlot);
        if (c12057e == null) {
            return new WaAuthorizationStatus(false, 0, "", true, 0L, 0L);
        }
        synchronized (c12057e) {
            c12113n = c12057e.f68955b;
            nativeLeaseBinding = c12057e.f68957d;
            i10 = c12057e.f68958e;
            str = c12057e.f68959f;
        }
        if (c12113n == null || nativeLeaseBinding == null) {
            return new WaAuthorizationStatus(false, 0, "", true, 0L, 0L);
        }
        long jMo1242a = this.f68776c.mo1242a();
        boolean z11 = c12113n.f69125b > jMo1242a;
        if (z11) {
            try {
                nativeLeaseBinding.verify();
            } catch (WaException unused) {
                z10 = false;
            }
        }
        z10 = z11;
        boolean z12 = i10 != 5;
        long j10 = c12113n.f69125b;
        return new WaAuthorizationStatus(z10, i10, str, z12, j10 == Long.MAX_VALUE ? null : Long.valueOf(Math.max(0L, j10 - jMo1242a)), i10 != 5 ? Long.valueOf(Math.max(0L, c12113n.f69124a - jMo1242a)) : null, i10 != 6, nativeLeaseBinding.requirementPolicyRevision());
    }

    public boolean renewIfDue(WaTypes.AccountSlot accountSlot) {
        return m66105a(accountSlot, true, false);
    }

    public void requireEnvironment(WaEnvironment waEnvironment) {
        Objects.requireNonNull(waEnvironment, "environment");
        if (this.f68774a.equals(URI.create(waEnvironment.origin()).resolve("/api/v1/whatsapp/direct/context"))) {
            return;
        }
        C16412h0.m82600a("native store and authorization environments must match");
    }

    public void revalidate(WaTypes.AccountSlot accountSlot) {
        AccessTokenProvider accessTokenProvider = this.f68775b;
        if (accessTokenProvider instanceof DirectSessionClient) {
            ((DirectSessionClient) accessTokenProvider).m66145f(accountSlot);
        }
        m66105a(accountSlot, true, true);
    }

    public void setDiagnostics(WaDiagnostics waDiagnostics) {
        this.f68780g = waDiagnostics;
    }

    public void unbindNative(WaTypes.AccountSlot accountSlot, NativeLeaseBinding nativeLeaseBinding) {
        C12057e c12057e = (C12057e) this.f68779f.get(accountSlot);
        if (c12057e == null) {
            return;
        }
        synchronized (c12057e) {
            try {
                if (c12057e.f68957d == nativeLeaseBinding) {
                    c12057e.f68956c++;
                    c12057e.f68955b = null;
                    nativeLeaseBinding.invalidate();
                    c12057e.f68957d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void verify(WaTypes.AccountSlot accountSlot) {
        m66105a(accountSlot, false, false);
    }

    public void verifyCachedLease(WaTypes.AccountSlot accountSlot) {
        Objects.requireNonNull(accountSlot, "slot");
        C12057e c12057e = (C12057e) this.f68779f.get(accountSlot);
        C12113n c12113n = c12057e == null ? null : c12057e.f68955b;
        if (c12113n == null) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "device authorization is not verified");
        } else {
            if (c12113n.f69125b <= this.f68776c.mo1242a()) {
                throw new WaException(WaErrorCode.NETWORK, "E_DIRECT_AUTH_LEASE_REVALIDATION", true, 1000L, null);
            }
            NativeLeaseBinding nativeLeaseBinding = c12057e.f68957d;
            if (nativeLeaseBinding != null) {
                nativeLeaseBinding.verify();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DirectAuthorization(WaEnvironment waEnvironment, AccessTokenProvider accessTokenProvider) {
        this(waEnvironment.origin(), accessTokenProvider);
        Objects.requireNonNull(waEnvironment, "environment");
    }

    /* JADX INFO: renamed from: a */
    public static C12113n m66097a(WaAuthorizationStatus waAuthorizationStatus, long j10, long j11) {
        Long l10;
        Long l11;
        if (waAuthorizationStatus.verified && waAuthorizationStatus.nativeLicenseVersion == 6 && "wa-android-native-requirement-v1".equals(waAuthorizationStatus.policyId) && waAuthorizationStatus.renewalRequired && (l10 = waAuthorizationStatus.remainingMillis) != null && l10.longValue() > 0 && waAuthorizationStatus.remainingMillis.longValue() <= 3600000 && (l11 = waAuthorizationStatus.nextRenewalMillis) != null && l11.longValue() == 900000) {
            long jMin = Math.min(3600000 + j10, waAuthorizationStatus.remainingMillis.longValue() + j11);
            return new C12113n(Math.max(j11, Math.min(j10 + 900000, jMin - 10000)), jMin, 0);
        }
        C0315s1.m1252a(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_MODE_INVALID");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static JsonObject m66095a(URI uri, String str) throws Throwable {
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) uri.toURL().openConnection();
                try {
                    httpsURLConnection2.setConnectTimeout(5000);
                    httpsURLConnection2.setReadTimeout(5000);
                    httpsURLConnection2.setInstanceFollowRedirects(false);
                    httpsURLConnection2.setRequestMethod("GET");
                    httpsURLConnection2.setRequestProperty("Authorization", "Bearer " + str);
                    httpsURLConnection2.setRequestProperty("Accept", "application/json");
                    httpsURLConnection2.setRequestProperty("Cache-Control", "no-store");
                    httpsURLConnection2.setRequestProperty("X-SDK-Version", "1.0.5");
                    httpsURLConnection2.setRequestProperty("X-SDK-Platform", HttpConstants.OS_TYPE_VALUE);
                    Long l10 = (Long) f68772h.get();
                    if (l10 != null) {
                        httpsURLConnection2.setRequestProperty("X-Request-ID", "wa-" + (l10.longValue() & Long.MAX_VALUE));
                    }
                    int responseCode = httpsURLConnection2.getResponseCode();
                    if (responseCode != 200) {
                        throw AbstractC12121r.m66559a(responseCode, httpsURLConnection2);
                    }
                    InputStream inputStream = httpsURLConnection2.getInputStream();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i10 = inputStream.read(bArr);
                            if (i10 == -1) {
                                JsonObject asJsonObject = JsonParser.parseString(byteArrayOutputStream.toString(StandardCharsets.UTF_8.name())).getAsJsonObject();
                                inputStream.close();
                                httpsURLConnection2.disconnect();
                                return asJsonObject;
                            }
                            if (byteArrayOutputStream.size() > 16384 - i10) {
                                throw new IOException("response too large");
                            }
                            byteArrayOutputStream.write(bArr, 0, i10);
                        }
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
                    throw AbstractC12121r.m66558a(1, e);
                } catch (RuntimeException unused) {
                    throw AbstractC12121r.m66557a(1);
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

    /* JADX INFO: renamed from: a */
    public final C12057e m66103a(WaTypes.AccountSlot accountSlot) {
        C12057e c12057e = (C12057e) this.f68779f.get(accountSlot);
        if (c12057e != null) {
            return c12057e;
        }
        C12057e c12057e2 = new C12057e();
        C12057e c12057e3 = (C12057e) this.f68779f.putIfAbsent(accountSlot, c12057e2);
        return c12057e3 == null ? c12057e2 : c12057e3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66101a(C12057e c12057e, long j10, boolean z10) {
        NativeLeaseBinding nativeLeaseBinding = c12057e.f68957d;
        return z10 && nativeLeaseBinding != null && nativeLeaseBinding.authorizationModePolling() && j10 >= c12057e.f68961h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: a */
    public static JsonObject m66096a(URI uri, String str, String str2, boolean z10, String str3) throws Throwable {
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
                if (bytes.length > 16384) {
                    throw new WaException(WaErrorCode.INVALID_ARGUMENT, "authorization request too large");
                }
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) uri.toURL().openConnection();
                try {
                    httpsURLConnection2.setConnectTimeout(5000);
                    httpsURLConnection2.setReadTimeout(5000);
                    httpsURLConnection2.setInstanceFollowRedirects(false);
                    httpsURLConnection2.setRequestMethod("POST");
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setFixedLengthStreamingMode(bytes.length);
                    httpsURLConnection2.setRequestProperty("Authorization", "Bearer " + str);
                    httpsURLConnection2.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                    httpsURLConnection2.setRequestProperty("Accept", "application/json");
                    httpsURLConnection2.setRequestProperty("Cache-Control", "no-store");
                    httpsURLConnection2.setRequestProperty("X-SDK-Version", "1.0.5");
                    httpsURLConnection2.setRequestProperty("X-SDK-Platform", HttpConstants.OS_TYPE_VALUE);
                    String asString = z10 ? "" : JsonParser.parseString(str2).getAsJsonObject().get("challenge").getAsString();
                    String str4 = "X-Account-Lifecycle-Version";
                    httpsURLConnection2.setRequestProperty("X-Account-Lifecycle-Version", (z10 || asString.startsWith("wc_wa_ch3.") || asString.startsWith("wc_wa_ch4.") || asString.startsWith("wc_wa_ch5.")) ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1");
                    String str5 = str4;
                    if (z10) {
                        httpsURLConnection2.setRequestProperty("X-WatchChat-Android-Authorization-Version", "6");
                        str5 = "6";
                    }
                    if (!str3.isEmpty()) {
                        httpsURLConnection2.setRequestProperty("X-WatchChat-Android-Requirement-Revision", str3);
                    }
                    Long l10 = (Long) f68772h.get();
                    ?? r10 = str5;
                    if (l10 != null) {
                        httpsURLConnection2.setRequestProperty("X-Request-ID", "wa-" + (l10.longValue() & Long.MAX_VALUE));
                        r10 = "X-Request-ID";
                    }
                    OutputStream outputStream = httpsURLConnection2.getOutputStream();
                    try {
                        try {
                            outputStream.write(bytes);
                            outputStream.close();
                            int responseCode = httpsURLConnection2.getResponseCode();
                            r10 = 200;
                            if (responseCode != 200) {
                                throw AbstractC12121r.m66559a(responseCode, httpsURLConnection2);
                            }
                            InputStream inputStream = httpsURLConnection2.getInputStream();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i10 = inputStream.read(bArr);
                                    if (i10 == -1) {
                                        JsonObject asJsonObject = JsonParser.parseString(byteArrayOutputStream.toString(StandardCharsets.UTF_8.name())).getAsJsonObject();
                                        inputStream.close();
                                        httpsURLConnection2.disconnect();
                                        return asJsonObject;
                                    }
                                    if (byteArrayOutputStream.size() > 16384 - i10) {
                                        throw new IOException("response too large");
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i10);
                                }
                            } catch (Throwable th2) {
                                if (inputStream == null) {
                                    throw th2;
                                }
                                inputStream.close();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            r10.addSuppressed(th3);
                            throw r10;
                        }
                    } catch (Throwable th4) {
                        if (outputStream == null) {
                            throw th4;
                        }
                        outputStream.close();
                        throw th4;
                    }
                } catch (WaException e10) {
                    throw e10;
                } catch (IOException e11) {
                    e = e11;
                    throw AbstractC12121r.m66558a(1, e);
                } catch (RuntimeException unused) {
                    throw AbstractC12121r.m66557a(1);
                } catch (Throwable th5) {
                    th = th5;
                    httpsURLConnection = httpsURLConnection2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (WaException e12) {
            throw e12;
        } catch (IOException e13) {
            e = e13;
        } catch (RuntimeException unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final C12109l m66104a(WaTypes.AccountSlot accountSlot, C12057e c12057e, long j10, NativeLeaseBinding nativeLeaseBinding, String str, boolean z10) throws Throwable {
        JsonObject jsonObjectM66096a;
        JsonElement jsonElement;
        if (nativeLeaseBinding == null) {
            return new C12109l(this.f68777d.mo1244a(this.f68774a, str), null, false);
        }
        AccessTokenProvider accessTokenProvider = this.f68775b;
        JsonObject jsonObjectM66130b = accessTokenProvider instanceof DirectSessionClient ? ((DirectSessionClient) accessTokenProvider).m66130b(accountSlot) : null;
        if (jsonObjectM66130b != null && (nativeLeaseBinding instanceof InterfaceC12091c)) {
            synchronized (c12057e) {
                try {
                    if (c12057e.f68956c != j10) {
                        throw new WaException(WaErrorCode.CLOSED, "admission belongs to a closed generation");
                    }
                    WaAuthorizationStatus waAuthorizationStatusM66504a = ((C12090b0) ((InterfaceC12091c) nativeLeaseBinding)).m66504a(jsonObjectM66130b);
                    if (waAuthorizationStatusM66504a != null) {
                        return new C12109l(null, waAuthorizationStatusM66504a, false);
                    }
                    String strChallenge = nativeLeaseBinding.challenge();
                    C12107k c12107k = this.f68778e;
                    URI uriResolve = this.f68774a.resolve("native-license");
                    String strRequirementPolicyRevision = nativeLeaseBinding.requirementPolicyRevision();
                    c12107k.getClass();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("challenge", strChallenge);
                    return new C12109l(m66096a(uriResolve, str, jsonObject.toString(), true, strRequirementPolicyRevision), null, false);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder(64);
            for (byte b10 : bArrDigest) {
                sb2.append(Character.forDigit((b10 & 255) >>> 4, 16));
                sb2.append(Character.forDigit(b10 & 15, 16));
            }
            String strAuthorizationModeChallenge = nativeLeaseBinding.authorizationModeChallenge(sb2.toString());
            if (strAuthorizationModeChallenge != null) {
                C12107k c12107k2 = this.f68778e;
                URI uriResolve2 = this.f68774a.resolve("authorization-mode");
                c12107k2.getClass();
                JsonObject jsonObjectM66096a2 = m66096a(uriResolve2, str, strAuthorizationModeChallenge, true, "");
                if (jsonObjectM66096a2 == null || jsonObjectM66096a2.entrySet().size() != 2 || !jsonObjectM66096a2.has("ok") || !jsonObjectM66096a2.get("ok").isJsonPrimitive() || !jsonObjectM66096a2.getAsJsonPrimitive("ok").isBoolean() || (jsonElement = jsonObjectM66096a2.get("ok")) == null || jsonElement.isJsonNull() || !jsonElement.getAsBoolean() || !jsonObjectM66096a2.has("data") || !jsonObjectM66096a2.get("data").isJsonObject()) {
                    C0315s1.m1252a(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_MODE_INVALID");
                    return null;
                }
                JsonObject asJsonObject = jsonObjectM66096a2.getAsJsonObject("data");
                if (asJsonObject.entrySet().size() != 1 || !asJsonObject.has("envelope") || !asJsonObject.get("envelope").isJsonObject()) {
                    C0315s1.m1252a(WaErrorCode.NOT_READY, "E_NATIVE_AUTH_MODE_INVALID");
                    return null;
                }
                synchronized (c12057e) {
                    try {
                        if (j10 != c12057e.f68956c) {
                            throw new WaException(WaErrorCode.CLOSED, "mode response belongs to a closed generation");
                        }
                        WaAuthorizationStatus waAuthorizationStatusInstallAuthorizationMode = nativeLeaseBinding.installAuthorizationMode(asJsonObject.getAsJsonObject("envelope").toString());
                        if (waAuthorizationStatusInstallAuthorizationMode != null) {
                            nativeLeaseBinding.verify();
                            return new C12109l(null, waAuthorizationStatusInstallAuthorizationMode, false);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            if (z10) {
                synchronized (c12057e) {
                    try {
                        if (j10 != c12057e.f68956c) {
                            throw new WaException(WaErrorCode.CLOSED, "mode observation belongs to a closed generation");
                        }
                        if (m66102a(c12057e.f68955b, this.f68776c.mo1242a(), true) && c12057e.f68958e == nativeLeaseBinding.nativeProtocolVersion() && c12057e.f68959f.equals(nativeLeaseBinding.nativeLeasePolicyId()) && c12057e.f68960g.equals(nativeLeaseBinding.nativeLeasePolicyRevision())) {
                            NativeLeaseBinding nativeLeaseBinding2 = c12057e.f68957d;
                            if (nativeLeaseBinding2 != null) {
                                try {
                                    nativeLeaseBinding2.verify();
                                } catch (WaException unused) {
                                }
                            }
                            return new C12109l(null, null, true);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
            String strChallenge2 = nativeLeaseBinding.challenge();
            String strRequirementPolicyRevision2 = strAuthorizationModeChallenge == null ? "" : nativeLeaseBinding.requirementPolicyRevision();
            boolean zIsEmpty = strRequirementPolicyRevision2.isEmpty();
            C12107k c12107k3 = this.f68778e;
            if (zIsEmpty) {
                URI uriResolve3 = this.f68774a.resolve("native-license");
                c12107k3.getClass();
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("challenge", strChallenge2);
                jsonObjectM66096a = m66096a(uriResolve3, str, jsonObject2.toString(), false, "");
            } else {
                URI uriResolve4 = this.f68774a.resolve("native-license");
                c12107k3.getClass();
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("challenge", strChallenge2);
                jsonObjectM66096a = m66096a(uriResolve4, str, jsonObject3.toString(), true, strRequirementPolicyRevision2);
            }
            return new C12109l(jsonObjectM66096a, null, false);
        } catch (NoSuchAlgorithmException unused2) {
            C0315s1.m1252a(WaErrorCode.INTERNAL, "SHA-256 unavailable");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66099a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        return (jsonElement == null || jsonElement.isJsonNull()) ? "" : jsonElement.getAsString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66100a(WaException waException) {
        return waException.code() == WaErrorCode.UNAUTHORIZED || waException.code() == WaErrorCode.ACCOUNT_MISMATCH;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66102a(C12113n c12113n, long j10, boolean z10) {
        if (c12113n == null || c12113n.f69125b <= j10) {
            return false;
        }
        return (!z10 && c12113n.f69126c) || c12113n.f69124a > j10;
    }

    /* JADX INFO: renamed from: a */
    public static C12113n m66098a(WaTypes.AccountSlot accountSlot, JsonObject jsonObject, long j10, int i10, String str) {
        JsonElement jsonElement;
        long asLong;
        long asLong2;
        long j11;
        long j12;
        JsonElement jsonElement2;
        JsonObject asJsonObject = (jsonObject == null || (jsonElement2 = jsonObject.get("ok")) == null || jsonElement2.isJsonNull() || !jsonElement2.getAsBoolean() || !jsonObject.has("data") || !jsonObject.get("data").isJsonObject()) ? null : jsonObject.getAsJsonObject("data");
        if (asJsonObject == null || (jsonElement = asJsonObject.get("available")) == null || jsonElement.isJsonNull() || !jsonElement.getAsBoolean() || !"device-direct".equals(m66099a(asJsonObject, "executionMode")) || !"whatsapp".equals(m66099a(asJsonObject, "platform")) || !"independent-direct-session-v1".equals(m66099a(asJsonObject, "authorizationModel")) || !accountSlot.partnerId.equals(m66099a(asJsonObject, "partnerId")) || !accountSlot.appId.equals(m66099a(asJsonObject, "appId")) || !accountSlot.deviceMac.equals(m66099a(asJsonObject, "deviceMac")) || !accountSlot.serverSn.equals(m66099a(asJsonObject, "sn")) || !accountSlot.slotId.equals(m66099a(asJsonObject, "accountSlot"))) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "device authorization does not match this account slot");
            return null;
        }
        long asLong3 = 0;
        try {
            asLong = asJsonObject.get("accessExpiresAt").getAsLong();
        } catch (RuntimeException unused) {
            asLong = 0;
        }
        if (i10 != 5 && asLong <= j10 + 5000) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "device access token is expiring");
            return null;
        }
        if (i10 == 5) {
            if ((!"wa-test-no-renewal-v1".equals(str) && !"wa-production-no-renewal-v1".equals(str)) || !asJsonObject.has("renewalRequired") || !asJsonObject.get("renewalRequired").isJsonPrimitive() || !asJsonObject.get("renewalRequired").getAsJsonPrimitive().isBoolean() || asJsonObject.get("renewalRequired").getAsBoolean() || !asJsonObject.has("refreshIntervalMs") || !asJsonObject.get("refreshIntervalMs").isJsonPrimitive() || !asJsonObject.get("refreshIntervalMs").getAsJsonPrimitive().isNumber() || !"0".equals(asJsonObject.get("refreshIntervalMs").getAsString()) || !asJsonObject.has("expiresAt")) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                return null;
            }
            long asLong4 = asJsonObject.get("expiresAt").isJsonNull() ? Long.MAX_VALUE : asJsonObject.get("expiresAt").getAsLong();
            if (asLong4 > j10) {
                return new C12113n(Long.MAX_VALUE, asLong4, 0);
            }
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "native authorization expired");
            return null;
        }
        if (i10 != 4) {
            long jMin = Math.min(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS + j10, asLong - 5000);
            return new C12113n(Math.max(j10, jMin - 5000), jMin);
        }
        try {
            asLong2 = asJsonObject.get("expiresAt").getAsLong();
            try {
                asLong3 = asJsonObject.get("refreshIntervalMs").getAsLong();
            } catch (RuntimeException unused2) {
            }
        } catch (RuntimeException unused3) {
            asLong2 = 0;
        }
        long j13 = asLong2;
        if ("wa-lease-600000-120000-v1".equals(str)) {
            j11 = 600000;
            j12 = 120000;
        } else {
            if (!"wa-lease-3600000-900000-v1".equals(str)) {
                C0315s1.m1252a(WaErrorCode.NOT_READY, "Android native authorization policy upgrade required");
                return null;
            }
            j11 = 3600000;
            j12 = 900000;
        }
        if (asLong3 != j12 || j13 <= j10) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "v4 native lease policy is invalid");
            return null;
        }
        long jMin2 = Math.min(Math.min(j11 + j10, j13), asLong - 5000);
        return new C12113n(Math.max(j10, Math.min(j10 + j12, jMin2 - 10000)), jMin2, 0);
    }
}
