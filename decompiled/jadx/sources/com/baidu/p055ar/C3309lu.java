package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.lu */
/* JADX INFO: loaded from: classes.dex */
public class C3309lu {
    /* JADX INFO: renamed from: a */
    public static void m14659a(String str, JSONObject jSONObject, InterfaceC3120fa interfaceC3120fa) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest != null) {
            iHttpRequestNewRequest.setMethod("POST").setUrl(str).setBody(jSONObject);
            iHttpRequestNewRequest.enqueue(interfaceC3120fa);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14660b(InterfaceC3120fa interfaceC3120fa, byte[] bArr) {
        try {
            HttpFactory.newRequest().setUrl(C3281kw.m14549hw()).addHeader("Content-Type:application/protobuf").setMethod("POST").setBody(bArr).enqueue(interfaceC3120fa);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
