package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C11812by;
import com.umeng.analytics.pro.C11818cc;
import com.umeng.analytics.pro.C11877n;
import com.umeng.analytics.pro.C11880q;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C11934a;
import com.umeng.commonsdk.internal.C11935b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.C11958b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.C11996d;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.internal.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11980c {

    /* JADX INFO: renamed from: e */
    private static boolean f68328e = false;

    /* JADX INFO: renamed from: f */
    private static boolean f68329f = false;

    /* JADX INFO: renamed from: g */
    private static boolean f68330g = false;

    /* JADX INFO: renamed from: a */
    private String f68331a = "10.0.0.172";

    /* JADX INFO: renamed from: b */
    private int f68332b = 80;

    /* JADX INFO: renamed from: c */
    private Context f68333c;

    /* JADX INFO: renamed from: d */
    private InterfaceC11979b f68334d;

    public C11980c(Context context) {
        this.f68333c = context;
    }

    /* JADX INFO: renamed from: b */
    private void m65713b() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f68333c, "domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f68333c, "domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(strImprintProperty2);
        }
        String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(this.f68333c, "oversea_domain_p", "");
        String strImprintProperty4 = UMEnvelopeBuild.imprintProperty(this.f68333c, "oversea_domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty3)) {
            UMServerURL.OVERSEA_DEFAULT_URL = DataHelper.assembleURL(strImprintProperty3);
        }
        if (!TextUtils.isEmpty(strImprintProperty4)) {
            UMServerURL.OVERSEA_SECONDARY_URL = DataHelper.assembleURL(strImprintProperty4);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.OVERSEA_DEFAULT_URL, UMServerURL.OVERSEA_SECONDARY_URL};
        if (TextUtils.isEmpty(C11958b.f68227b)) {
            return;
        }
        if (C11958b.f68227b.startsWith("460") || C11958b.f68227b.startsWith("461")) {
            AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
        }
    }

    /* JADX INFO: renamed from: c */
    private byte[] m65716c(byte[] bArr, String str) {
        return C11812by.m64805a().m64811b() ? m65719a(bArr, str.replace("ulogs", "cnlogs")) : m65719a(bArr, str);
    }

    /* JADX INFO: renamed from: d */
    private void m65717d() {
        if (f68329f) {
            return;
        }
        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 注册零号报文 imprint 应答处理回调。");
        ImprintHandler.getImprintService(this.f68333c).registPreProcessCallback(AnalyticsConstants.ZERO_RESPONSE_FLAG, new UMImprintPreProcessCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.2
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback
            public boolean onPreProcessImprintKey(String str, String str2) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> onImprintValueChanged: key=" + str + "; value= " + str2);
                FieldManager.m65353a().m65355a(C11980c.this.f68333c);
                UMWorkDispatch.sendEvent(C11980c.this.f68333c, C11934a.f68117s, C11935b.m65413a(C11980c.this.f68333c).m65414a(), null);
                ImprintHandler.getImprintService(C11980c.this.f68333c).m65657a(AnalyticsConstants.ZERO_RESPONSE_FLAG);
                return true;
            }
        });
        ImprintHandler.getImprintService(this.f68333c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.3
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> first onImprintValueChanged: key=" + str + "; value= " + str2);
                FieldManager.m65353a().m65356a(C11980c.this.f68333c, str2);
                UMWorkDispatch.sendEvent(C11980c.this.f68333c, C11934a.f68117s, C11935b.m65413a(C11980c.this.f68333c).m65414a(), null);
                if (FieldManager.allow(C11996d.f68472E)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: foregound count timer enabled.");
                    if (!UMWorkDispatch.eventHasExist()) {
                        UMWorkDispatch.sendEventEx(C11980c.this.f68333c, C11880q.a.f67688E, CoreProtocol.getInstance(C11980c.this.f68333c), null, 0L);
                    }
                }
                if (FieldManager.allow(C11996d.f68473F)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: FirstResumeTrigger enabled.");
                    C11877n.m65110a(C11980c.this.f68333c).m65130b(C11980c.this.f68333c);
                }
                ImprintHandler.getImprintService(C11980c.this.f68333c).unregistImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, this);
            }
        });
        f68329f = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0186: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:85:0x0192, block:B:80:0x0186 */
    /* JADX INFO: renamed from: a */
    public byte[] m65719a(byte[] bArr, String str) {
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[有状态] 上报url: " + str);
        try {
            try {
                InterfaceC11979b interfaceC11979b = this.f68334d;
                if (interfaceC11979b != null) {
                    interfaceC11979b.onRequestStart();
                }
                httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                try {
                    boolean z10 = true;
                    if (!f68328e) {
                        httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, null, new SecureRandom());
                        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                        f68328e = true;
                    }
                    httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpsURLConnection.setRequestProperty("X-Umeng-Sdk", C11978a.m65700a(this.f68333c).m65705b());
                    httpsURLConnection.setRequestProperty("Content-Type", C11978a.m65700a(this.f68333c).m65703a());
                    httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                    httpsURLConnection.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
                    httpsURLConnection.setRequestProperty("SM-IMP", "1");
                    httpsURLConnection.setRequestProperty("User-Agent", DeviceConfig.getCustomAgt());
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setUseCaches(false);
                    outputStream = httpsURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        outputStream.flush();
                        httpsURLConnection.connect();
                        InterfaceC11979b interfaceC11979b2 = this.f68334d;
                        if (interfaceC11979b2 != null) {
                            interfaceC11979b2.onRequestEnd();
                        }
                        int responseCode = httpsURLConnection.getResponseCode();
                        String headerField = httpsURLConnection.getHeaderField("Content-Type");
                        if (TextUtils.isEmpty(headerField) || !headerField.equalsIgnoreCase("application/thrift")) {
                            z10 = false;
                        }
                        String str2 = AnalyticsConstants.f68222OS;
                        if (responseCode != 200 || !z10) {
                            try {
                                outputStream.close();
                            } catch (Exception e10) {
                                UMCrashManager.reportCrash(this.f68333c, e10);
                            }
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused) {
                            }
                            httpsURLConnection.disconnect();
                            return null;
                        }
                        InputStream inputStream = httpsURLConnection.getInputStream();
                        try {
                            byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                            HelperUtils.safeClose(inputStream);
                            try {
                                outputStream.close();
                            } catch (Exception e11) {
                                UMCrashManager.reportCrash(this.f68333c, e11);
                            }
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused2) {
                            }
                            httpsURLConnection.disconnect();
                            return streamToByteArray;
                        } catch (Throwable th2) {
                            HelperUtils.safeClose(inputStream);
                            throw th2;
                        }
                    } catch (UnknownHostException unused3) {
                        UMLog.m65373aq("A_10200", 2, "\\|");
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e12) {
                                UMCrashManager.reportCrash(this.f68333c, e12);
                            }
                        }
                        if (httpsURLConnection != null) {
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused4) {
                            }
                            httpsURLConnection.disconnect();
                        }
                        return null;
                    } catch (SSLHandshakeException unused5) {
                        UMLog.m65373aq("A_10201", 2, "\\|");
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e13) {
                                UMCrashManager.reportCrash(this.f68333c, e13);
                            }
                        }
                        if (httpsURLConnection != null) {
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused6) {
                            }
                            httpsURLConnection.disconnect();
                        }
                        return null;
                    } catch (Throwable unused7) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e14) {
                                UMCrashManager.reportCrash(this.f68333c, e14);
                            }
                        }
                        if (httpsURLConnection != null) {
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused8) {
                            }
                            httpsURLConnection.disconnect();
                        }
                        return null;
                    }
                } catch (UnknownHostException unused9) {
                    outputStream = null;
                } catch (SSLHandshakeException unused10) {
                    outputStream = null;
                } catch (Throwable unused11) {
                    outputStream = null;
                }
            } catch (Throwable th3) {
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (Exception e15) {
                        UMCrashManager.reportCrash(this.f68333c, e15);
                    }
                }
                if (str == 0) {
                    throw th3;
                }
                try {
                    str.getInputStream().close();
                } catch (IOException unused12) {
                }
                str.disconnect();
                throw th3;
            }
        } catch (UnknownHostException unused13) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (SSLHandshakeException unused14) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable unused15) {
            httpsURLConnection = null;
            outputStream = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m65715c() {
        if (f68330g) {
            return;
        }
        ImprintHandler.getImprintService(this.f68333c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.1
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                if (FieldManager.m65354b()) {
                    FieldManager.m65353a().m65356a(C11980c.this.f68333c, str2);
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> apply imprint change and exit: key=" + str + "; value= " + str2);
                    UMWorkDispatch.sendEvent(C11980c.this.f68333c, C11934a.f68121w, C11935b.m65413a(C11980c.this.f68333c).m65414a(), null);
                }
            }
        });
        f68330g = true;
    }

    /* JADX INFO: renamed from: b */
    private byte[] m65714b(byte[] bArr, String str) {
        if (C11812by.m64805a().m64811b()) {
            if (!str.contains("preulogs")) {
                str = str.replace("ulogs", "cnlogs");
            }
            String strM64807b = C11812by.m64807b(str);
            String strM64830c = C11818cc.m64827b().m64830c();
            if (!TextUtils.isEmpty(strM64830c)) {
                str = C11812by.m64806a(strM64830c, strM64807b);
            }
            byte[] bArrM65719a = m65719a(bArr, str);
            if (bArrM65719a == null) {
                String strM64810a = C11812by.m64805a().m64810a(strM64807b);
                if (!TextUtils.isEmpty(strM64810a) && !str.equalsIgnoreCase(strM64810a)) {
                    return m65719a(bArr, strM64810a);
                }
            }
            return bArrM65719a;
        }
        return m65719a(bArr, str);
    }

    /* JADX INFO: renamed from: a */
    public void m65718a(InterfaceC11979b interfaceC11979b) {
        this.f68334d = interfaceC11979b;
    }

    /* JADX INFO: renamed from: a */
    private void m65712a() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f68333c, "domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f68333c, "domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(strImprintProperty2);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
    }

    /* JADX INFO: renamed from: a */
    public byte[] m65720a(byte[] bArr, boolean z10, boolean z11, String str) {
        if (SdkVersion.SDK_TYPE == 0) {
            m65712a();
        } else {
            UMServerURL.DEFAULT_URL = UMServerURL.OVERSEA_DEFAULT_URL;
            UMServerURL.SECONDARY_URL = UMServerURL.OVERSEA_SECONDARY_URL;
            m65713b();
        }
        byte[] bArrM65719a = null;
        int i10 = 0;
        while (true) {
            String[] strArr = AnalyticsConstants.APPLOG_URL_LIST;
            if (i10 >= strArr.length) {
                return bArrM65719a;
            }
            String str2 = strArr[i10];
            if (z11) {
                m65717d();
            } else {
                m65715c();
            }
            String str3 = str2 + File.separator + str;
            if (SdkVersion.SDK_TYPE != 0) {
                bArrM65719a = m65719a(bArr, str3);
            } else if (i10 == 0) {
                bArrM65719a = m65714b(bArr, str3);
            } else {
                bArrM65719a = m65716c(bArr, str3);
            }
            InterfaceC11979b interfaceC11979b = this.f68334d;
            if (bArrM65719a != null) {
                if (interfaceC11979b != null) {
                    interfaceC11979b.onRequestSucceed(z10);
                }
                return bArrM65719a;
            }
            if (interfaceC11979b != null) {
                interfaceC11979b.onRequestFailed();
            }
            i10++;
        }
    }
}
