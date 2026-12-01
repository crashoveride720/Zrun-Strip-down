package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.iw */
/* JADX INFO: loaded from: classes.dex */
public final class C3227iw extends C3223is implements InterfaceC3218in {
    @Override // com.baidu.p055ar.C3223is
    /* JADX INFO: renamed from: a */
    public JSONObject mo14206a(JSONObject jSONObject, C3213ij c3213ij) {
        return jSONObject;
    }

    @Override // com.baidu.p055ar.C3223is
    /* JADX INFO: renamed from: i */
    public Map<String, Object> mo14209i(List<C3213ij> list) {
        return null;
    }

    @Override // com.baidu.p055ar.C3223is
    /* JADX INFO: renamed from: k */
    public void mo14210k(JSONObject jSONObject) {
    }

    @Override // com.baidu.p055ar.C3223is
    /* JADX INFO: renamed from: l */
    public void mo14211l(JSONObject jSONObject) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return;
        }
        iHttpRequestNewRequest.setUrl(C3281kw.m14542hp()).setMethod("POST").setBody("info=" + URLEncoder.encode(jSONObject.toString(), "UTF-8")).addHeader("Content-Type: application/x-www-form-urlencoded");
        iHttpRequestNewRequest.execute();
    }
}
