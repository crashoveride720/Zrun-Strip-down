package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.r */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12121r {
    /* JADX WARN: Code duplicated, block: B:32:0x003c  */
    /* JADX INFO: renamed from: a */
    public static WaException m66560a(String str, int i10, int i11) {
        WaErrorCode waErrorCode;
        String str2;
        long jMax;
        if (i11 == 401 || i11 == 403) {
            waErrorCode = WaErrorCode.UNAUTHORIZED;
        } else if (i11 == 429) {
            waErrorCode = WaErrorCode.RATE_LIMITED;
        } else if (i11 == 404 || i11 == 405 || i11 == 426) {
            waErrorCode = WaErrorCode.NOT_READY;
        } else if (i11 == 409) {
            waErrorCode = WaErrorCode.ACCOUNT_MISMATCH;
        } else if (i11 == 400 || i11 == 422) {
            waErrorCode = WaErrorCode.INVALID_ARGUMENT;
        } else if (i11 >= 500 || i11 == 408) {
            waErrorCode = WaErrorCode.NETWORK;
        } else {
            waErrorCode = WaErrorCode.NOT_READY;
        }
        WaErrorCode waErrorCode2 = waErrorCode;
        boolean z10 = waErrorCode2 == WaErrorCode.RATE_LIMITED || waErrorCode2 == WaErrorCode.NETWORK;
        if (i11 < 100 || i11 > 599) {
            str2 = "HTTP_INVALID";
        } else {
            str2 = "HTTP_" + i11;
        }
        String str3 = "E_DIRECT_" + AbstractC12117p.m66554a(i10) + JNISearchConst.LAYER_ID_DIVIDER + str2;
        if (!z10) {
            jMax = 0;
        } else if (str == null || !str.matches("[0-9]{1,8}")) {
            jMax = 3000;
        } else {
            try {
                jMax = Math.max(1000L, Math.min(86400000L, Long.parseLong(str) * 1000));
            } catch (NumberFormatException unused) {
                jMax = 3000;
            }
        }
        return new WaException(waErrorCode2, str3, z10, jMax, null);
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66557a(int i10) {
        return new WaException(WaErrorCode.NOT_READY, "E_DIRECT_" + AbstractC12117p.m66554a(i10) + "_RESPONSE_INVALID");
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66558a(int i10, IOException iOException) {
        String str;
        if (iOException instanceof UnknownHostException) {
            str = "DNS";
        } else if (iOException instanceof SSLException) {
            str = "TLS";
        } else if (iOException instanceof SocketTimeoutException) {
            str = "TIMEOUT";
        } else {
            str = ((iOException instanceof ConnectException) || (iOException instanceof NoRouteToHostException)) ? "CONNECT" : "IO";
        }
        return new WaException(WaErrorCode.NETWORK, "E_DIRECT_" + AbstractC12117p.m66554a(i10) + JNISearchConst.LAYER_ID_DIVIDER + str, true, 3000L, null);
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66559a(int i10, HttpsURLConnection httpsURLConnection) {
        JsonObject jsonObjectM66556a;
        long jMax;
        if (i10 == 409) {
            JsonObject jsonObjectM66556a2 = m66556a(httpsURLConnection);
            if (jsonObjectM66556a2 != null && "native_authorization_policy_changed".equals(m66561a(jsonObjectM66556a2))) {
                return new WaException(WaErrorCode.NOT_READY, "E_DIRECT_AUTH_POLICY_CHANGED", true, 1000L, null);
            }
            if (jsonObjectM66556a2 != null && "native_lease_handover_pending".equals(m66561a(jsonObjectM66556a2))) {
                String headerField = httpsURLConnection.getHeaderField("Retry-After");
                if (headerField == null || !headerField.matches("[0-9]{1,8}")) {
                    jMax = 3000;
                } else {
                    try {
                        jMax = Math.max(1000L, Math.min(86400000L, Long.parseLong(headerField) * 1000));
                    } catch (NumberFormatException unused) {
                        jMax = 3000;
                    }
                }
                try {
                    jMax = Math.max(1L, Math.min(86400000L, jsonObjectM66556a2.get("retryAfterMs").getAsLong()));
                } catch (RuntimeException unused2) {
                }
                return new WaException(WaErrorCode.NOT_READY, "E_AUTH_NATIVE_LEASE_HANDOVER_PENDING", true, jMax, null);
            }
        }
        return (i10 == 401 && (jsonObjectM66556a = m66556a(httpsURLConnection)) != null && "token_expired".equals(m66561a(jsonObjectM66556a))) ? new WaException(WaErrorCode.LOGIN_EXPIRED, "E_DIRECT_AUTH_ACCESS_EXPIRED", true, 1000L, null) : m66560a(httpsURLConnection.getHeaderField("Retry-After"), 1, i10);
    }

    /* JADX INFO: renamed from: a */
    public static JsonObject m66556a(HttpsURLConnection httpsURLConnection) {
        try {
            InputStream errorStream = httpsURLConnection.getErrorStream();
            if (errorStream == null) {
                if (errorStream != null) {
                }
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = errorStream.read(bArr);
                    if (i10 == -1) {
                        JsonObject asJsonObject = JsonParser.parseString(byteArrayOutputStream.toString("UTF-8")).getAsJsonObject();
                        JsonObject asJsonObject2 = (asJsonObject.has(C11869f.f67394U) && asJsonObject.get(C11869f.f67394U).isJsonObject()) ? asJsonObject.getAsJsonObject(C11869f.f67394U) : null;
                        errorStream.close();
                        return asJsonObject2;
                    }
                    if (byteArrayOutputStream.size() <= 8192 - i10) {
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                }
            } catch (Throwable th2) {
                try {
                    errorStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
            errorStream.close();
            return null;
        } catch (IOException | RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66561a(JsonObject jsonObject) {
        try {
            if (jsonObject.has("code")) {
                return jsonObject.get("code").getAsString();
            }
        } catch (RuntimeException unused) {
        }
        return "";
    }
}
