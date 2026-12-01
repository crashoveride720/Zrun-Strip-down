package com.baidu.mshield.p088b.p092d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p089a.C4126a;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p089a.C4132g;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.tts.client.SpeechSynthesizer;
import com.efs.sdk.base.Constants;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.baidu.mshield.b.d.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4136b {

    /* JADX INFO: renamed from: a */
    public static final Map<String, SSLSocketFactory> f20666a = new HashMap();

    /* JADX INFO: renamed from: b */
    public Context f20667b;

    /* JADX INFO: renamed from: d */
    public HttpURLConnection f20669d;

    /* JADX INFO: renamed from: e */
    public String f20670e;

    /* JADX INFO: renamed from: f */
    public String f20671f;

    /* JADX INFO: renamed from: g */
    public String f20672g;

    /* JADX INFO: renamed from: c */
    public byte[] f20668c = new byte[1024];

    /* JADX INFO: renamed from: h */
    public int f20673h = 120000;

    /* JADX INFO: renamed from: i */
    public int f20674i = 120000;

    /* JADX INFO: renamed from: j */
    public boolean f20675j = false;

    /* JADX INFO: renamed from: k */
    public boolean f20676k = false;

    /* JADX INFO: renamed from: l */
    public String f20677l = "";

    /* JADX INFO: renamed from: com.baidu.mshield.b.d.b$a */
    public class a implements HostnameVerifier {
        public a(C4136b c4136b) {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return "mshield.baidu.com".equals(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.b.d.b$b */
    public class b implements X509TrustManager {

        /* JADX INFO: renamed from: a */
        public X509TrustManager f20678a;

        /* JADX INFO: renamed from: b */
        public X509TrustManagerExtensions f20679b = null;

        /* JADX INFO: renamed from: c */
        public String f20680c;

        public b(C4136b c4136b, X509TrustManager x509TrustManager, String str) {
            this.f20678a = x509TrustManager;
            this.f20680c = str;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f20678a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            C4134a.m17967b("... checkServerTrusted ...");
            try {
                C4134a.m17967b("checkServerTrusted host=" + this.f20680c);
                if (this.f20679b == null) {
                    this.f20679b = new X509TrustManagerExtensions(this.f20678a);
                }
                this.f20679b.checkServerTrusted(x509CertificateArr, str, this.f20680c);
            } catch (Throwable th2) {
                C4134a.m17967b("... checkServerTrusted .error ...");
                C4134a.m17966a(th2);
                for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
                    if ((cause instanceof CertificateExpiredException) || (cause instanceof CertificateNotYetValidException)) {
                        return;
                    }
                }
                if (th2 instanceof CertificateException) {
                    C4134a.m17967b("  throw e;");
                    throw th2;
                }
                C4134a.m17967b("  throw new CertificateException();...");
                throw new CertificateException();
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f20678a.getAcceptedIssuers();
        }
    }

    public C4136b(Context context, Handler handler) {
        this.f20667b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final HttpURLConnection m17976a(Map<String, String> map, String str) throws Throwable {
        int i10;
        HttpURLConnection httpURLConnection = null;
        String property = null;
        httpURLConnection = null;
        if (this.f20676k) {
            return null;
        }
        if (!TextUtils.isEmpty(this.f20670e) && !TextUtils.isEmpty(this.f20671f)) {
            if (!this.f20670e.equals("POST") && !this.f20670e.equals("GET")) {
                this.f20670e = "POST";
            }
            URL url = new URL(this.f20671f);
            if (C4129d.m17947c(this.f20667b)) {
                i10 = 80;
            } else {
                property = System.getProperties().getProperty("http.proxyHost");
                String property2 = System.getProperties().getProperty("http.proxyPort");
                if (TextUtils.isEmpty(property2)) {
                    i10 = -1;
                } else {
                    try {
                        i10 = Integer.parseInt(property2);
                    } catch (Throwable unused) {
                        i10 = -1;
                    }
                }
            }
            httpURLConnection = (property == null || i10 <= 0) ? (HttpURLConnection) url.openConnection() : (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(property, i10)));
            if (SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equals(url.getProtocol())) {
                m17978a((HttpsURLConnection) httpURLConnection, str);
            }
            httpURLConnection.setRequestMethod(this.f20670e);
            httpURLConnection.setDoInput(true);
            if ("POST".equals(this.f20670e)) {
                httpURLConnection.setDoOutput(true);
            }
            this.f20672g = C4146e.m18016a(m17980b());
            C4134a.m17965a("sdkhttputilcuid====" + this.f20672g);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setConnectTimeout(this.f20673h);
            httpURLConnection.setReadTimeout(this.f20674i);
            httpURLConnection.setRequestProperty("x-device-id", this.f20672g);
            String str2 = C4126a.f20658a;
            String strM17945a = C4129d.m17945a(this.f20667b);
            if (!TextUtils.isEmpty(str)) {
                httpURLConnection.setRequestProperty("Host", str);
            }
            String str3 = "mshield/" + str2 + WatchConstant.FAT_FS_ROOT + strM17945a + "/4.2.6";
            C4134a.m17965a("useragent==".concat(str3));
            httpURLConnection.setRequestProperty("User-Agent", str3);
            httpURLConnection.setRequestProperty("Pragma", "no-cache");
            httpURLConnection.setRequestProperty("Accept", "*/*");
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Accept-Encoding", Constants.CP_GZIP);
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().getLanguage());
            httpURLConnection.setRequestProperty("x-sdk-ver", "mshield/4.2.6");
            httpURLConnection.setRequestProperty("x-plu-ver", "x0/4.2.6");
            httpURLConnection.setRequestProperty("x-app-ver", this.f20667b.getPackageName() + WatchConstant.FAT_FS_ROOT + strM17945a);
            StringBuilder sb2 = new StringBuilder("android/");
            sb2.append(C4132g.m17957b());
            httpURLConnection.setRequestProperty("x-sys-ver", sb2.toString());
            httpURLConnection.setRequestProperty("x-sys-dev", C4132g.m17954a(this.f20667b) + WatchConstant.FAT_FS_ROOT + C4132g.m17953a());
            httpURLConnection.setRequestProperty("x-api-ver", String.valueOf(Build.VERSION.SDK_INT));
            if (map != null) {
                for (String str4 : map.keySet()) {
                    httpURLConnection.setRequestProperty(str4, map.get(str4));
                }
            }
        }
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: b */
    public String m17982b(String str, String str2) throws Throwable {
        InputStream inputStreamM17983c;
        C4138d.m17985b();
        try {
            try {
                try {
                    m17977a("GET", str);
                    inputStreamM17983c = m17983c(null, str2);
                    if (inputStreamM17983c == null) {
                        if (inputStreamM17983c != null) {
                            try {
                                inputStreamM17983c.close();
                            } catch (Throwable th2) {
                                C4134a.m17966a(th2);
                            }
                        }
                        HttpURLConnection httpURLConnection = this.f20669d;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            this.f20669d = null;
                        }
                        C4138d.m17984a();
                        return null;
                    }
                    try {
                        String strM17981b = m17981b(inputStreamM17983c);
                        try {
                            inputStreamM17983c.close();
                            HttpURLConnection httpURLConnection2 = this.f20669d;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                                this.f20669d = null;
                            }
                        } catch (Throwable th3) {
                            C4134a.m17966a(th3);
                        }
                        C4138d.m17984a();
                        return strM17981b;
                    } catch (Throwable th4) {
                        th = th4;
                        if (inputStreamM17983c != null) {
                            try {
                                inputStreamM17983c.close();
                            } catch (Throwable th5) {
                                C4134a.m17966a(th5);
                                throw th;
                            }
                        }
                        HttpURLConnection httpURLConnection3 = this.f20669d;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                            this.f20669d = null;
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamM17983c = null;
                }
            } catch (Throwable th7) {
                C4134a.m17966a(th7);
                return "";
            }
            C4134a.m17966a(th7);
            return "";
        } finally {
            C4138d.m17984a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final InputStream m17983c(String str, String str2) throws Throwable {
        if (!C4129d.m17946b(this.f20667b)) {
            throw new NetworkErrorException("requestFromServerStream no network");
        }
        HttpURLConnection httpURLConnectionM17976a = m17976a((Map<String, String>) null, str2);
        this.f20669d = httpURLConnectionM17976a;
        if (httpURLConnectionM17976a == null || httpURLConnectionM17976a.getResponseCode() != 200) {
            return null;
        }
        if (str == null) {
            if (Constants.CP_GZIP.equalsIgnoreCase(this.f20669d.getContentEncoding())) {
                this.f20675j = true;
            } else {
                this.f20675j = false;
            }
            return this.f20669d.getInputStream();
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f20669d.getOutputStream());
        bufferedOutputStream.write(AbstractC4128c.m17942a(str.getBytes()));
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        if (Constants.CP_GZIP.equalsIgnoreCase(this.f20669d.getContentEncoding())) {
            this.f20675j = true;
        } else {
            this.f20675j = false;
        }
        return this.f20669d.getInputStream();
    }

    /* JADX INFO: renamed from: b */
    public final String m17981b(InputStream inputStream) throws Throwable {
        byte[] bArrM17979a;
        if (inputStream == null || (bArrM17979a = m17979a(inputStream)) == null) {
            return null;
        }
        if (this.f20675j) {
            bArrM17979a = AbstractC4128c.m17944b(bArrM17979a);
        }
        if (bArrM17979a == null) {
            return null;
        }
        return new String(bArrM17979a);
    }

    /* JADX INFO: renamed from: b */
    public final String m17980b() {
        try {
            Method declaredMethod = C4124F.class.getDeclaredMethod("getInstance", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = C4124F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod2.setAccessible(true);
            return (String) declaredMethod2.invoke(objInvoke, this.f20667b);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17978a(HttpsURLConnection httpsURLConnection, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f20677l = str;
            }
            Map<String, SSLSocketFactory> map = f20666a;
            SSLSocketFactory sSLSocketFactory = map.get(this.f20677l);
            if (sSLSocketFactory != null) {
                httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                return;
            }
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length >= 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    sSLContext.init(null, new TrustManager[]{new b(this, (X509TrustManager) trustManager, this.f20677l)}, new SecureRandom());
                    SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                    if (!TextUtils.isEmpty(this.f20677l)) {
                        map.put(this.f20677l, socketFactory);
                        httpsURLConnection.setHostnameVerifier(new a(this));
                    } else {
                        httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    }
                    httpsURLConnection.setSSLSocketFactory(socketFactory);
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17977a(String str, String str2) {
        this.f20670e = str;
        this.f20671f = str2;
        try {
            this.f20677l = new URL(str2).getHost();
        } catch (MalformedURLException e10) {
            C4134a.m17966a(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m17973a(String str) throws Throwable {
        return m17982b(str, "");
    }

    /* JADX INFO: renamed from: a */
    public String m17975a(String str, byte[] bArr) throws Throwable {
        return m17974a(str, "", bArr);
    }

    /* JADX INFO: renamed from: a */
    public String m17974a(String str, String str2, byte[] bArr) throws Throwable {
        InputStream inputStreamM17971a;
        C4138d.m17985b();
        try {
            m17977a("POST", str);
            try {
                inputStreamM17971a = m17971a(bArr, str2);
                if (inputStreamM17971a == null) {
                    if (inputStreamM17971a != null) {
                        inputStreamM17971a.close();
                    }
                    HttpURLConnection httpURLConnection = this.f20669d;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.f20669d = null;
                    }
                    C4138d.m17984a();
                    return null;
                }
                try {
                    String strM17981b = m17981b(inputStreamM17971a);
                    inputStreamM17971a.close();
                    HttpURLConnection httpURLConnection2 = this.f20669d;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                        this.f20669d = null;
                    }
                    C4138d.m17984a();
                    return strM17981b;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStreamM17971a != null) {
                        inputStreamM17971a.close();
                    }
                    HttpURLConnection httpURLConnection3 = this.f20669d;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        this.f20669d = null;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamM17971a = null;
            }
        } catch (Throwable th4) {
            C4138d.m17984a();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: a */
    public final InputStream m17971a(byte[] bArr, String str) throws Throwable {
        if (C4129d.m17946b(this.f20667b)) {
            HttpURLConnection httpURLConnectionM17976a = m17976a((Map<String, String>) null, str);
            this.f20669d = httpURLConnectionM17976a;
            if (httpURLConnectionM17976a == null) {
                return null;
            }
            if (bArr == null) {
                if (Constants.CP_GZIP.equalsIgnoreCase(httpURLConnectionM17976a.getContentEncoding())) {
                    this.f20675j = true;
                } else {
                    this.f20675j = false;
                }
                return this.f20669d.getInputStream();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f20669d.getOutputStream());
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            int responseCode = this.f20669d.getResponseCode();
            try {
                C4134a.m17967b("httpcode:" + responseCode);
                C4134a.m17967b("httpcontent:" + this.f20669d.getContent());
                C4134a.m17967b("httpresponse:" + this.f20669d.getResponseMessage());
            } catch (Throwable th2) {
                C4134a.m17966a(th2);
            }
            if (Constants.CP_GZIP.equalsIgnoreCase(this.f20669d.getContentEncoding())) {
                this.f20675j = true;
            } else {
                this.f20675j = false;
            }
            if (responseCode == 200) {
                return this.f20669d.getInputStream();
            }
            throw new C4137c(responseCode);
        }
        throw new NetworkErrorException("requestFromServerStreamByte no network");
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m17979a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read(this.f20668c);
            if (i10 != -1) {
                byteArrayOutputStream.write(this.f20668c, 0, i10);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m17972a() {
        return this.f20672g;
    }
}
