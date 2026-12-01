package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.baidu.tts.o4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8078o4 implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
        boolean z10 = defaultHostnameVerifier.verify("tts.baidu.com", sSLSession) || defaultHostnameVerifier.verify("audiotest.baidu.com", sSLSession);
        LoggerProxy.m42870d("SslSocketClient", "verify: " + str + " " + z10);
        return z10;
    }
}
