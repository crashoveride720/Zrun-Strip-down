package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ca */
/* JADX INFO: loaded from: classes3.dex */
public class C11816ca {

    /* JADX INFO: renamed from: a */
    private static final String f67211a = "HttpClient";

    /* JADX INFO: renamed from: f */
    private static HostnameVerifier f67212f;

    /* JADX INFO: renamed from: b */
    private String f67213b;

    /* JADX INFO: renamed from: c */
    private a f67214c;

    /* JADX INFO: renamed from: d */
    private Map<String, String> f67215d;

    /* JADX INFO: renamed from: e */
    private InterfaceC11817cb f67216e;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ca$a */
    public enum a {
        POST,
        GET
    }

    public C11816ca(String str, a aVar, Map<String, String> map, InterfaceC11817cb interfaceC11817cb) {
        this.f67213b = str;
        this.f67214c = aVar;
        this.f67215d = map;
        this.f67216e = interfaceC11817cb;
    }

    /* JADX INFO: renamed from: a */
    public String m64823a(int i10, String str) {
        HttpsURLConnection httpsURLConnection;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(this.f67213b).openConnection();
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection.setHostnameVerifier(m64822a());
                Map<String, String> map = this.f67215d;
                if (map != null && !map.isEmpty()) {
                    for (String str2 : this.f67215d.keySet()) {
                        if (!TextUtils.isEmpty(str2)) {
                            httpsURLConnection.setRequestProperty(str2, this.f67215d.get(str2));
                        }
                    }
                }
                httpsURLConnection.setConnectTimeout(i10);
                httpsURLConnection.setReadTimeout(i10);
                if (this.f67214c == a.POST) {
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setDefaultUseCaches(false);
                    if (!TextUtils.isEmpty(str)) {
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
                        outputStreamWriter.write(str);
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                    }
                    httpsURLConnection.connect();
                } else {
                    httpsURLConnection.setRequestMethod("GET");
                }
                if (httpsURLConnection.getResponseCode() == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                    String str3 = "";
                    if (streamToByteArray != null) {
                        try {
                            if (streamToByteArray.length > 1) {
                                str3 = new String(streamToByteArray);
                            }
                        } catch (Throwable th2) {
                            HelperUtils.safeClose(inputStream);
                            throw th2;
                        }
                    }
                    InterfaceC11817cb interfaceC11817cb = this.f67216e;
                    if (interfaceC11817cb != null) {
                        interfaceC11817cb.mo64825a(str3);
                    }
                    HelperUtils.safeClose(inputStream);
                    httpsURLConnection.disconnect();
                    return str3;
                }
            } catch (MalformedURLException unused) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (SocketTimeoutException unused2) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (UnknownHostException unused3) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (SSLHandshakeException unused4) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (IOException unused5) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (Throwable unused6) {
                if (httpsURLConnection != null) {
                }
                return null;
            }
        } catch (MalformedURLException unused7) {
            httpsURLConnection = null;
        } catch (SocketTimeoutException unused8) {
            httpsURLConnection = null;
        } catch (UnknownHostException unused9) {
            httpsURLConnection = null;
        } catch (SSLHandshakeException unused10) {
            httpsURLConnection = null;
        } catch (IOException unused11) {
            httpsURLConnection = null;
        } catch (Throwable unused12) {
            httpsURLConnection = null;
        }
        httpsURLConnection.disconnect();
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static HostnameVerifier m64822a() {
        if (f67212f == null) {
            f67212f = new HostnameVerifier() { // from class: com.umeng.analytics.pro.ca.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return !TextUtils.isEmpty(str) && C11812by.f67188a.equalsIgnoreCase(str);
                }
            };
        }
        return f67212f;
    }
}
