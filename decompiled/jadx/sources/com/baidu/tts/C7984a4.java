package com.baidu.tts;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.baidu.tts.a4 */
/* JADX INFO: loaded from: classes3.dex */
public class C7984a4 {

    /* JADX INFO: renamed from: g */
    public static final HostnameVerifier f38512g = new a();

    /* JADX INFO: renamed from: a */
    public boolean f38513a = true;

    /* JADX INFO: renamed from: b */
    public int f38514b = 5000;

    /* JADX INFO: renamed from: c */
    public String f38515c = null;

    /* JADX INFO: renamed from: d */
    public int f38516d = -1;

    /* JADX INFO: renamed from: e */
    public HttpURLConnection f38517e = null;

    /* JADX INFO: renamed from: f */
    public Map<String, String> f38518f = null;

    /* JADX INFO: renamed from: com.baidu.tts.a4$a */
    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            try {
                String peerHost = sSLSession.getPeerHost();
                for (X509Certificate x509Certificate : (X509Certificate[]) sSLSession.getPeerCertificates()) {
                    X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                    try {
                        x509Certificate.getSubjectAlternativeNames();
                    } catch (CertificateParsingException e10) {
                        e10.printStackTrace();
                    }
                    for (String str2 : subjectX500Principal.getName().split(SystemInfoUtil.COMMA)) {
                        if (str2.startsWith("CN") && peerHost.equals(str)) {
                            return true;
                        }
                    }
                }
            } catch (SSLPeerUnverifiedException e11) {
                e11.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m42843a(String str, String str2, String str3, AbstractC8040i4 abstractC8040i4) {
        IOException iOException;
        SocketTimeoutException socketTimeoutException;
        MalformedURLException malformedURLException;
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> headerFields = null;
        try {
            try {
                try {
                    try {
                        try {
                            URL url = !this.f38513a ? new URL(URLDecoder.decode(str, "UTF-8")) : new URL(str);
                            if (url.getProtocol().toLowerCase().equals(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS)) {
                                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                                this.f38517e = httpsURLConnection;
                                httpsURLConnection.setHostnameVerifier(f38512g);
                            } else {
                                this.f38517e = (HttpURLConnection) url.openConnection();
                            }
                            Map<String, String> map = this.f38518f;
                            if (map != null) {
                                for (String str4 : map.keySet()) {
                                    this.f38517e.setRequestProperty(str4, this.f38518f.get(str4));
                                }
                            }
                            if (abstractC8040i4 instanceof AbstractC8033h4) {
                                ((AbstractC8033h4) abstractC8040i4).m42944a(this.f38517e);
                            }
                            abstractC8040i4.f38898a = URI.create(str);
                            this.f38517e.setRequestMethod(str3);
                            this.f38517e.setConnectTimeout(this.f38514b);
                            this.f38517e.setReadTimeout(this.f38514b);
                            HttpURLConnection httpURLConnection2 = this.f38517e;
                            if (str3 == "POST") {
                                httpURLConnection2.setDoInput(true);
                                this.f38517e.setDoOutput(true);
                                OutputStream outputStream = this.f38517e.getOutputStream();
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
                                bufferedOutputStream.write(str2.getBytes());
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                outputStream.close();
                            } else {
                                httpURLConnection2.setDoInput(true);
                            }
                            this.f38516d = this.f38517e.getResponseCode();
                            LoggerProxy.m42870d("HttpClientUtil", "ResponseCode: " + this.f38516d);
                            this.f38515c = this.f38517e.getContentType();
                            headerFields = this.f38517e.getHeaderFields();
                            C8005d4 c8005d4 = new C8005d4();
                            c8005d4.f38685a = this.f38517e.getContentLength();
                            c8005d4.f38686b = this.f38517e.getInputStream();
                            c8005d4.f38687c = headerFields;
                            this.f38517e.getContentEncoding();
                            c8005d4.f38689e = this.f38515c;
                            c8005d4.f38688d = this.f38516d;
                            abstractC8040i4.mo42943a(c8005d4);
                            httpURLConnection = this.f38517e;
                            if (httpURLConnection == null) {
                                return;
                            }
                        } catch (MalformedURLException e10) {
                            malformedURLException = e10;
                            Map<String, List<String>> map2 = headerFields;
                            if (abstractC8040i4 != 0) {
                                abstractC8040i4.mo42852a(this.f38516d, map2, this.f38515c, null, malformedURLException);
                            }
                            malformedURLException.printStackTrace();
                            httpURLConnection = this.f38517e;
                            if (httpURLConnection == null) {
                                return;
                            }
                        } catch (SocketTimeoutException e11) {
                            socketTimeoutException = e11;
                            Map<String, List<String>> map3 = headerFields;
                            if (abstractC8040i4 != 0) {
                                abstractC8040i4.mo42852a(this.f38516d, map3, this.f38515c, null, socketTimeoutException);
                            }
                            socketTimeoutException.printStackTrace();
                            httpURLConnection = this.f38517e;
                            if (httpURLConnection == null) {
                                return;
                            }
                        } catch (IOException e12) {
                            iOException = e12;
                            Map<String, List<String>> map4 = headerFields;
                            if (abstractC8040i4 != 0) {
                                abstractC8040i4.mo42852a(this.f38516d, map4, this.f38515c, null, iOException);
                            }
                            iOException.printStackTrace();
                            httpURLConnection = this.f38517e;
                            if (httpURLConnection == null) {
                                return;
                            }
                        }
                    } catch (InterruptedIOException e13) {
                        LoggerProxy.m42870d("HttpClientUtil", e13.toString());
                        httpURLConnection = this.f38517e;
                        if (httpURLConnection == null) {
                            return;
                        }
                    }
                } catch (Exception e14) {
                    Map<String, List<String>> map5 = headerFields;
                    if (abstractC8040i4 != null) {
                        abstractC8040i4.mo42852a(this.f38516d, map5, this.f38515c, null, e14);
                    }
                    httpURLConnection = this.f38517e;
                    if (httpURLConnection == null) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                HttpURLConnection httpURLConnection3 = this.f38517e;
                if (httpURLConnection3 == null) {
                    throw th2;
                }
                httpURLConnection3.disconnect();
                throw th2;
            }
        } catch (MalformedURLException e15) {
            malformedURLException = e15;
        } catch (SocketTimeoutException e16) {
            socketTimeoutException = e16;
        } catch (IOException e17) {
            iOException = e17;
        }
        httpURLConnection.disconnect();
    }
}
