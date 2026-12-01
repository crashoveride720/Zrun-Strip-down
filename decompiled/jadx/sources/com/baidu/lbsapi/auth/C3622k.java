package com.baidu.lbsapi.auth;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.k */
/* JADX INFO: loaded from: classes2.dex */
class C3622k implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C3620i f16541a;

    public C3622k(C3620i c3620i) {
        this.f16541a = c3620i;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        if ("api.map.baidu.com".equals(str)) {
            return true;
        }
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
    }
}
