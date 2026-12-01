package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ap */
/* JADX INFO: loaded from: classes3.dex */
public class C11775ap {

    /* JADX INFO: renamed from: a */
    private static HostnameVerifier f66840a;

    /* JADX INFO: renamed from: a */
    public static void m64597a(String str, byte[] bArr, String str2) {
        byte[] bArrM64624a;
        int responseCode;
        HttpsURLConnection httpsURLConnectionM64596a = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C11783ax.m64623a(bArr, byteArrayOutputStream);
                bArrM64624a = C11783ax.m64624a(byteArrayOutputStream.toByteArray(), UMConfigure.sAppkey.getBytes());
            } catch (Throwable unused) {
                bArrM64624a = null;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "appkey";
            }
            httpsURLConnectionM64596a = m64596a(str, str2, bArrM64624a);
            if (httpsURLConnectionM64596a != null && (responseCode = httpsURLConnectionM64596a.getResponseCode()) != 200) {
                String str3 = "SC";
                if (RunnableC11776aq.f66842b.equals(str)) {
                    str3 = "UMC";
                } else if (RunnableC11776aq.f66843c.equals(str)) {
                    str3 = "EkvError";
                }
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, str3 + " event report error, http error code: " + responseCode);
            }
            if (httpsURLConnectionM64596a == null) {
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } finally {
                if (httpsURLConnectionM64596a != null) {
                    try {
                        httpsURLConnectionM64596a.disconnect();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m64598a(String str, String str2) {
        return m64599a(str, str2.getBytes());
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m64599a(String str, byte[] bArr) {
        byte[] bArrM64624a = null;
        try {
            HttpsURLConnection httpsURLConnectionM64596a = m64596a(str, "ak", C11783ax.m64624a(bArr, UMConfigure.sAppkey.getBytes()));
            if (httpsURLConnectionM64596a != null && httpsURLConnectionM64596a.getResponseCode() == 200) {
                InputStream inputStream = httpsURLConnectionM64596a.getInputStream();
                try {
                    byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                    try {
                        String headerField = httpsURLConnectionM64596a.getHeaderField("ak");
                        if (!TextUtils.isEmpty(headerField)) {
                            bArrM64624a = C11783ax.m64624a(streamToByteArray, headerField.getBytes());
                        } else {
                            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "ccg 应答不包含ak!");
                        }
                        HelperUtils.safeClose(inputStream);
                        return bArrM64624a;
                    } catch (Throwable th2) {
                        th = th2;
                        HelperUtils.safeClose(inputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static HostnameVerifier m64595a() {
        if (f66840a == null) {
            f66840a = new HostnameVerifier() { // from class: com.umeng.analytics.pro.ap.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    if (TextUtils.isEmpty(str)) {
                        return false;
                    }
                    return "pre-ucc.umeng.com".equalsIgnoreCase(str) || "ucc.umeng.com".equalsIgnoreCase(str) || "aspect-upush.umeng.com".equalsIgnoreCase(str) || "pre-msg.umengcloud.com".equalsIgnoreCase(str) || "ulogs.umeng.com".equalsIgnoreCase(str) || "preulogs.umeng.com".equalsIgnoreCase(str) || "cnlogs.umeng.com".equalsIgnoreCase(str);
                }
            };
        }
        return f66840a;
    }

    /* JADX INFO: renamed from: a */
    private static HttpsURLConnection m64596a(String str, String str2, byte[] bArr) {
        HttpsURLConnection httpsURLConnection = null;
        try {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection();
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection2.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection2.setHostnameVerifier(m64595a());
                httpsURLConnection2.setRequestMethod("POST");
                httpsURLConnection2.setConnectTimeout(15000);
                httpsURLConnection2.setDoOutput(true);
                httpsURLConnection2.setDoInput(true);
                httpsURLConnection2.setReadTimeout(15000);
                httpsURLConnection2.addRequestProperty("Content-Type", "application/octet-stream");
                httpsURLConnection2.addRequestProperty(str2, UMConfigure.sAppkey);
                httpsURLConnection2.setRequestProperty("User-Agent", DeviceConfig.getCustomAgt());
                httpsURLConnection2.connect();
                OutputStream outputStream = httpsURLConnection2.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.close();
                return httpsURLConnection2;
            } catch (Exception e10) {
                e = e10;
                httpsURLConnection = httpsURLConnection2;
                e.printStackTrace();
                return httpsURLConnection;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
