package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ni */
/* JADX INFO: loaded from: classes.dex */
public class C3354ni {
    /* JADX INFO: renamed from: a */
    public static void m14789a(String str, byte[] bArr, InterfaceC3120fa interfaceC3120fa) {
        try {
            HttpFactory.newRequest().setUrl(str).addHeader("Content-Type:application/protobuf").setMethod("POST").setBody(bArr).enqueue(interfaceC3120fa);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void release() {
        HttpFactory.release();
    }

    /* JADX INFO: renamed from: a */
    public static void m14788a(String str, JSONObject jSONObject, InterfaceC3120fa interfaceC3120fa) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest != null) {
            iHttpRequestNewRequest.setMethod("POST").setUrl(str).setBody(jSONObject);
            iHttpRequestNewRequest.enqueue(interfaceC3120fa);
        }
    }
}
