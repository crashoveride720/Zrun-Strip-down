package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;

/* JADX INFO: renamed from: com.baidu.ar.kn */
/* JADX INFO: loaded from: classes.dex */
public class C3272kn {
    /* JADX INFO: renamed from: a */
    public static String m14495a(IHttpRequest iHttpRequest) {
        if (iHttpRequest == null) {
            return null;
        }
        try {
            IHttpResponse iHttpResponseExecute = iHttpRequest.execute();
            if (iHttpResponseExecute.isSuccess()) {
                return iHttpResponseExecute.getContent();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: cn */
    public static String m14496cn(String str) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return null;
        }
        iHttpRequestNewRequest.setMethod("GET").setUrl(str);
        return m14495a(iHttpRequestNewRequest);
    }

    /* JADX INFO: renamed from: w */
    public static String m14497w(String str, String str2) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return null;
        }
        iHttpRequestNewRequest.setMethod("POST").setUrl(str).addHeader("Content-Type: application/x-www-form-urlencoded").setBody(str2);
        return m14495a(iHttpRequestNewRequest);
    }
}
