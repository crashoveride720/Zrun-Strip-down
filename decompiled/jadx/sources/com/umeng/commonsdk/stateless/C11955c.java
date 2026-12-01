package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11812by;
import com.umeng.analytics.pro.C11818cc;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.C11958b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.OutputStream;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.umeng.commonsdk.stateless.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11955c {

    /* JADX INFO: renamed from: a */
    private String f68216a = "10.0.0.172";

    /* JADX INFO: renamed from: b */
    private int f68217b = 80;

    /* JADX INFO: renamed from: c */
    private Context f68218c;

    public C11955c(Context context) {
        this.f68218c = context;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0109, code lost:
    
        if (r8 != null) goto L18;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m65518a(byte[] bArr, String str, String str2) throws Throwable {
        OutputStream outputStream;
        HttpsURLConnection httpsURLConnection;
        boolean z10 = false;
        if (bArr == null || TextUtils.isEmpty(str)) {
            ULog.m65606i("walle", "[stateless] sendMessage, envelopeByte == null || url is empty ");
            return false;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[无状态] 上报url：" + str);
        HttpsURLConnection httpsURLConnection2 = null;
        outputStream = null;
        outputStream = null;
        OutputStream outputStream2 = null;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                try {
                    httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, null, new SecureRandom());
                    httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                    httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                    httpsURLConnection.setRequestProperty("Content-Type", C11807bt.f67039aW + str2);
                    httpsURLConnection.setRequestProperty("SM-IMP", "1");
                    httpsURLConnection.setRequestProperty("User-Agent", DeviceConfig.getCustomAgt());
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setUseCaches(false);
                    outputStream2 = httpsURLConnection.getOutputStream();
                    outputStream2.write(bArr);
                    outputStream2.flush();
                    httpsURLConnection.connect();
                    if (httpsURLConnection.getResponseCode() == 200) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> send stateless message success : " + str);
                        z10 = true;
                    }
                    try {
                        outputStream2.close();
                    } catch (Exception unused) {
                    }
                } catch (SSLHandshakeException e10) {
                    e = e10;
                    try {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "SSLHandshakeException, Failed to send message.\n" + e);
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (Exception unused2) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = outputStream2;
                        httpsURLConnection2 = httpsURLConnection;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (httpsURLConnection2 != null) {
                            throw th;
                        }
                        try {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                            httpsURLConnection2.disconnect();
                            throw th;
                        } catch (Throwable unused4) {
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = outputStream2;
                    httpsURLConnection2 = httpsURLConnection;
                    try {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "Exception,Failed to send message.\n" + th);
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception unused5) {
                            }
                        }
                        if (httpsURLConnection2 != null) {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                            httpsURLConnection2.disconnect();
                        }
                        return z10;
                    } catch (Throwable th4) {
                        th = th4;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpsURLConnection2 != null) {
                            throw th;
                        }
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                        httpsURLConnection2.disconnect();
                        throw th;
                    }
                }
            } catch (Throwable unused6) {
            }
        } catch (SSLHandshakeException e11) {
            e = e11;
            httpsURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
        httpsURLConnection.disconnect();
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public void m65521b() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f68218c, "sl_domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f68218c, "oversea_sl_domain_p", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            C11953a.f68199g = DataHelper.assembleStatelessURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            C11953a.f68202j = DataHelper.assembleStatelessURL(strImprintProperty2);
        }
        C11953a.f68200h = C11953a.f68202j;
        if (TextUtils.isEmpty(C11958b.f68227b)) {
            return;
        }
        if (C11958b.f68227b.startsWith("460") || C11958b.f68227b.startsWith("461")) {
            C11953a.f68200h = C11953a.f68199g;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m65520a(byte[] bArr, String str, String str2, String str3) throws Throwable {
        String str4 = str2 + WatchConstant.FAT_FS_ROOT + str;
        if (SdkVersion.SDK_TYPE == 1) {
            return m65518a(bArr, str4, str3);
        }
        if (C11812by.m64805a().m64811b()) {
            String strReplace = str4.replace("ulogs", "cnlogs");
            String strM64830c = C11818cc.m64827b().m64830c();
            if (!TextUtils.isEmpty(strM64830c)) {
                strReplace = C11812by.m64806a(strM64830c, str);
            }
            boolean zM65518a = m65518a(bArr, strReplace, str3);
            if (!zM65518a) {
                String strM64810a = C11812by.m64805a().m64810a(str);
                if (!TextUtils.isEmpty(strM64810a) && !strReplace.equalsIgnoreCase(strM64810a)) {
                    return m65518a(bArr, strM64810a, str3);
                }
            }
            return zM65518a;
        }
        return m65518a(bArr, str4, str3);
    }

    /* JADX INFO: renamed from: a */
    public void m65519a() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f68218c, "sl_domain_p", "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return;
        }
        C11953a.f68200h = DataHelper.assembleStatelessURL(strImprintProperty);
    }
}
