package com.baidu.p055ar;

import android.os.Build;
import android.util.Log;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.cm */
/* JADX INFO: loaded from: classes.dex */
public class C3035cm {
    /* JADX INFO: renamed from: a */
    public static void m13349a(InterfaceC3120fa interfaceC3120fa) {
        HashMap map = new HashMap();
        map.put(HttpConstants.HTTP_ENGINE_VERSION, Integer.valueOf(C3265kg.getVersionCode()));
        map.put("business", "cloud_recognize");
        map.put(C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE);
        map.put(HttpConstants.OS_CPU_ABI, Build.CPU_ABI);
        String strM14537hC = C3281kw.m14537hC();
        Log.e("getLibrary", "http->" + strM14537hC);
        try {
            HttpFactory.newRequest().setUrl(strM14537hC).addHeader("Content-Type: application/x-www-form-urlencoded").setMethod("POST").addFormData(map).enqueue(interfaceC3120fa);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m13348a(String str, HashMap map, byte[] bArr) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return null;
        }
        iHttpRequestNewRequest.setMethod("POST").setUrl(str).setAsMultipart();
        if (map != null) {
            iHttpRequestNewRequest.addPartMap(map);
        }
        iHttpRequestNewRequest.addFile("image", bArr);
        iHttpRequestNewRequest.setAsMultipart();
        return m13347a(iHttpRequestNewRequest);
    }

    /* JADX INFO: renamed from: a */
    private static String m13347a(IHttpRequest iHttpRequest) {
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

    /* JADX INFO: renamed from: a */
    public static void m13350a(InterfaceC3120fa interfaceC3120fa, byte[] bArr) {
        String strM14536hB = C3281kw.m14536hB();
        Log.e("artracker", "http->" + strM14536hB);
        try {
            HttpFactory.newRequest().setUrl(strM14536hB).addHeader("Content-Type:application/protobuf").setMethod("POST").setBody(bArr).enqueue(interfaceC3120fa);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
