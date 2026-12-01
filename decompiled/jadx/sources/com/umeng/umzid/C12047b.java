package com.umeng.umzid;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.umeng.umzid.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12047b implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68767a;

    public C12047b(String str) {
        this.f68767a = str;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f68767a.equalsIgnoreCase(str) || "pre-aaid.umeng.com".equalsIgnoreCase(str);
    }
}
