package com.watchchat.whatsapp.sdk;

import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12062A;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import javax.net.ssl.SSLException;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class DirectShortLinks {

    /* JADX INFO: renamed from: a */
    public final URI f68814a;

    /* JADX INFO: renamed from: b */
    public final URI f68815b;

    /* JADX INFO: renamed from: c */
    public final DirectAuthorization.AccessTokenProvider f68816c;

    /* JADX INFO: renamed from: d */
    public final HashMap f68817d;

    /* JADX INFO: renamed from: e */
    public final HashMap f68818e;

    public DirectShortLinks(WaEnvironment waEnvironment, DirectAuthorization.AccessTokenProvider accessTokenProvider) {
        Objects.requireNonNull(waEnvironment, "environment");
        String strOrigin = waEnvironment.origin();
        this.f68817d = new HashMap();
        this.f68818e = new HashMap();
        Objects.requireNonNull(accessTokenProvider, "tokens");
        this.f68816c = accessTokenProvider;
        Objects.requireNonNull(strOrigin, "baseUrl");
        URI uriCreate = URI.create(strOrigin);
        boolean z10 = SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equalsIgnoreCase(uriCreate.getScheme()) && ("localhost".equalsIgnoreCase(uriCreate.getHost()) || "127.0.0.1".equals(uriCreate.getHost()));
        if ((!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equalsIgnoreCase(uriCreate.getScheme()) && !z10) || uriCreate.getHost() == null || uriCreate.getUserInfo() != null || uriCreate.getQuery() != null || uriCreate.getFragment() != null || (!uriCreate.getPath().isEmpty() && !WatchConstant.FAT_FS_ROOT.equals(uriCreate.getPath()))) {
            C16412h0.m82600a("baseUrl must be an HTTPS origin or local test origin");
            throw null;
        }
        if ((accessTokenProvider instanceof DirectSessionClient) && !((DirectSessionClient) accessTokenProvider).m66129a(uriCreate)) {
            C16412h0.m82600a("session and short-link environments must match");
            throw null;
        }
        this.f68814a = uriCreate;
        this.f68815b = uriCreate.resolve("/api/v1/whatsapp/direct/short-links");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r14v3, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.OutputStream] */
    /* JADX INFO: renamed from: a */
    public final String m66154a(WaTypes.AccountSlot accountSlot, String str) throws Throwable {
        Throwable th2;
        String strCurrentAccessToken = this.f68816c.currentAccessToken(accountSlot);
        if (strCurrentAccessToken == null || !strCurrentAccessToken.matches("wc1_d_a_[A-Za-z0-9_-]{40,60}")) {
            C0315s1.m1252a(WaErrorCode.UNAUTHORIZED, "E_SHORT_LINK_ACCESS");
            return null;
        }
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) this.f68815b.toURL().openConnection();
                try {
                    try {
                        httpURLConnection2.setConnectTimeout(5000);
                        httpURLConnection2.setReadTimeout(5000);
                        boolean z10 = false;
                        httpURLConnection2.setInstanceFollowRedirects(false);
                        httpURLConnection2.setRequestMethod("POST");
                        httpURLConnection2.setDoOutput(true);
                        httpURLConnection2.setRequestProperty("Authorization", "Bearer ".concat(strCurrentAccessToken));
                        httpURLConnection2.setRequestProperty("Accept", "application/json");
                        httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                        httpURLConnection2.setRequestProperty("Cache-Control", "no-store");
                        httpURLConnection2.setRequestProperty("X-SDK-Version", "1.0.5");
                        httpURLConnection2.setRequestProperty("X-SDK-Platform", HttpConstants.OS_TYPE_VALUE);
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("accountSlot", accountSlot.slotId);
                        jsonObject.addProperty("url", str);
                        ?? bytes = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
                        httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                        ?? outputStream = httpURLConnection2.getOutputStream();
                        try {
                            try {
                                outputStream.write(bytes);
                                outputStream.close();
                                bytes = httpURLConnection2.getResponseCode();
                                if (bytes == 429) {
                                    long jM66151a = m66151a(httpURLConnection2.getHeaderField("Retry-After"));
                                    synchronized (this.f68817d) {
                                        this.f68818e.put(accountSlot, Long.valueOf((1000000 * jM66151a) + System.nanoTime()));
                                    }
                                    throw new WaException(WaErrorCode.RATE_LIMITED, "E_SHORT_LINK_RATE_LIMITED", true, jM66151a, null);
                                }
                                if (bytes != 401 && bytes != 403) {
                                    if (bytes == 400 || bytes == 422) {
                                        throw new WaException(WaErrorCode.INVALID_ARGUMENT, "E_SHORT_LINK_REQUEST_REJECTED");
                                    }
                                    if (bytes == 503 && "short_link_source_unavailable".equals(m66152a(httpURLConnection2))) {
                                        throw new WaException(WaErrorCode.NETWORK, "E_SHORT_LINK_SOURCE_UNAVAILABLE", true, 30000L, null);
                                    }
                                    ?? inputStream = 200;
                                    if (bytes != 200) {
                                        inputStream = 201;
                                        if (bytes != 201) {
                                            throw new WaException(WaErrorCode.NETWORK, "E_SHORT_LINK_HTTP", bytes >= 500, 3000L, null);
                                        }
                                    }
                                    try {
                                        inputStream = httpURLConnection2.getInputStream();
                                        try {
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            byte[] bArr = new byte[2048];
                                            while (true) {
                                                int i10 = inputStream.read(bArr);
                                                if (i10 == -1) {
                                                    JsonObject asJsonObject = JsonParser.parseString(byteArrayOutputStream.toString(StandardCharsets.UTF_8.name())).getAsJsonObject();
                                                    inputStream.close();
                                                    String strM66153a = m66153a(this.f68814a, asJsonObject);
                                                    httpURLConnection2.disconnect();
                                                    return strM66153a;
                                                }
                                                if (byteArrayOutputStream.size() > 16384 - i10) {
                                                    throw new IOException("response too large");
                                                }
                                                byteArrayOutputStream.write(bArr, 0, i10);
                                            }
                                        } catch (RuntimeException unused) {
                                            throw new WaException(WaErrorCode.NETWORK, "E_SHORT_LINK_RESPONSE");
                                        }
                                    } catch (Throwable th3) {
                                        if (inputStream == 0) {
                                            throw th3;
                                        }
                                        inputStream.close();
                                        throw th3;
                                    }
                                }
                                String strM66152a = m66152a(httpURLConnection2);
                                if (bytes == 403 && "short_link_entitlement_expired".equals(strM66152a)) {
                                    throw new WaException(WaErrorCode.LOGIN_EXPIRED, "E_SHORT_LINK_ENTITLEMENT_EXPIRED");
                                }
                                if (bytes == 403 && "account_mismatch".equals(strM66152a)) {
                                    z10 = true;
                                }
                                throw new WaException(z10 ? WaErrorCode.ACCOUNT_MISMATCH : WaErrorCode.UNAUTHORIZED, z10 ? "E_SHORT_LINK_ACCOUNT_MISMATCH" : "E_SHORT_LINK_ACCESS_REJECTED");
                            } catch (Throwable th4) {
                                if (outputStream == 0) {
                                    throw th4;
                                }
                                outputStream.close();
                                throw th4;
                            }
                        } catch (Throwable th5) {
                            bytes.addSuppressed(th5);
                            throw bytes;
                        }
                    } catch (IOException | RuntimeException unused2) {
                        throw new WaException(WaErrorCode.NETWORK, "E_SHORT_LINK_NETWORK", true, 3000L, null);
                    }
                } catch (WaException e10) {
                    throw e10;
                } catch (SocketTimeoutException unused3) {
                    throw new WaException(WaErrorCode.NETWORK, "E_SHORT_LINK_TIMEOUT", true, 3000L, null);
                } catch (SSLException unused4) {
                    throw new WaException(WaErrorCode.NETWORK, "E_SHORT_LINK_TLS", true, 3000L, null);
                } catch (Throwable th6) {
                    th2 = th6;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection == null) {
                        throw th2;
                    }
                    httpURLConnection.disconnect();
                    throw th2;
                }
            } catch (Throwable th7) {
                th2 = th7;
            }
        } catch (WaException e11) {
            throw e11;
        } catch (SocketTimeoutException unused5) {
        } catch (SSLException unused6) {
        } catch (IOException | RuntimeException unused7) {
        }
    }

    public String create(WaTypes.AccountSlot accountSlot, String str) {
        boolean z10;
        C12062A c12062a;
        Objects.requireNonNull(accountSlot, "slot");
        if (str == null || !str.matches("https://wa.me/qr/[A-Za-z0-9_-]{1,128}")) {
            C0315s1.m1252a(WaErrorCode.INVALID_ARGUMENT, "E_SHORT_LINK_CONTACT_URL");
            return null;
        }
        synchronized (this.f68817d) {
            try {
                Long l10 = (Long) this.f68818e.get(accountSlot);
                long jNanoTime = System.nanoTime();
                if (l10 != null && l10.longValue() - jNanoTime > 0) {
                    throw new WaException(WaErrorCode.RATE_LIMITED, "E_SHORT_LINK_RATE_LIMITED", true, Math.max(1L, (l10.longValue() - jNanoTime) / 1000000), null);
                }
                this.f68818e.remove(accountSlot);
                C12062A c12062a2 = (C12062A) this.f68817d.get(accountSlot);
                z10 = c12062a2 == null;
                if (z10) {
                    c12062a2 = new C12062A(str);
                    this.f68817d.put(accountSlot, c12062a2);
                } else if (!c12062a2.f69022a.equals(str)) {
                    throw new WaException(WaErrorCode.RATE_LIMITED, "E_SHORT_LINK_BUSY", true, 1000L, null);
                }
                c12062a = c12062a2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            if (!z10) {
                try {
                    return (String) c12062a.f69023b.join();
                } catch (WaFuture.WaFutureException e10) {
                    if (e10.getCause() instanceof WaException) {
                        throw ((WaException) e10.getCause());
                    }
                    throw new WaException(WaErrorCode.NETWORK, "E_SHORT_LINK_NETWORK", true, 3000L, null);
                }
            }
            try {
                String strM66154a = m66154a(accountSlot, str);
                c12062a.f69023b.complete(strM66154a);
                synchronized (this.f68817d) {
                    try {
                        if (this.f68817d.get(accountSlot) == c12062a) {
                            this.f68817d.remove(accountSlot);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return strM66154a;
            } catch (Error | RuntimeException e11) {
                c12062a.f69023b.completeExceptionally(e11);
                throw e11;
            }
        } catch (Throwable th4) {
            synchronized (this.f68817d) {
                try {
                    if (this.f68817d.get(accountSlot) == c12062a) {
                        this.f68817d.remove(accountSlot);
                    }
                    throw th4;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66152a(HttpURLConnection httpURLConnection) {
        JsonElement jsonElement;
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            if (errorStream == null) {
                if (errorStream != null) {
                    errorStream.close();
                }
                return "";
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[2048];
                while (true) {
                    int i10 = errorStream.read(bArr);
                    if (i10 == -1) {
                        JsonElement jsonElement2 = JsonParser.parseString(byteArrayOutputStream.toString(StandardCharsets.UTF_8.name())).getAsJsonObject().get(C11869f.f67394U);
                        if (jsonElement2 != null && jsonElement2.isJsonObject() && (jsonElement = jsonElement2.getAsJsonObject().get("code")) != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
                            String asString = jsonElement.getAsString();
                            if ("account_mismatch".equals(asString) || "short_link_source_unavailable".equals(asString) || "short_link_entitlement_expired".equals(asString)) {
                                errorStream.close();
                                return asString;
                            }
                        }
                        errorStream.close();
                        return "";
                    }
                    if (byteArrayOutputStream.size() > 16384 - i10) {
                        throw new IOException("response too large");
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                if (errorStream != null) {
                    try {
                        errorStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException | RuntimeException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m66151a(String str) {
        if (str != null) {
            try {
                long j10 = Long.parseLong(str.trim());
                if (j10 >= 0) {
                    return Math.max(1000L, Math.min(86400L, j10) * 1000);
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (str == null) {
            return 30000L;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setLenient(false);
            Date date = simpleDateFormat.parse(str);
            if (date != null) {
                return Math.max(1000L, Math.min(86400000L, date.getTime() - System.currentTimeMillis()));
            }
            return 30000L;
        } catch (ParseException unused2) {
            return 30000L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66153a(URI uri, JsonObject jsonObject) {
        JsonElement jsonElement;
        JsonElement jsonElement2 = jsonObject == null ? null : jsonObject.get("data");
        JsonElement jsonElement3 = jsonObject != null ? jsonObject.get("ok") : null;
        if (jsonElement3 != null && jsonElement3.isJsonPrimitive() && jsonElement3.getAsJsonPrimitive().isBoolean() && jsonElement3.getAsBoolean() && jsonElement2 != null && jsonElement2.isJsonObject() && (jsonElement = jsonElement2.getAsJsonObject().get("shortUrl")) != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
            String asString = jsonElement.getAsString();
            try {
                URI uriCreate = URI.create(asString);
                if (uri.getScheme().equalsIgnoreCase(uriCreate.getScheme()) && uri.getHost().equalsIgnoreCase(uriCreate.getHost()) && uri.getPort() == uriCreate.getPort() && uriCreate.getUserInfo() == null && uriCreate.getQuery() == null && uriCreate.getFragment() == null && uriCreate.getRawPath().matches("/s/sl1_[A-Za-z0-9_-]{24}")) {
                    return asString;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        C0315s1.m1252a(WaErrorCode.NETWORK, "E_SHORT_LINK_RESPONSE");
        return null;
    }
}
