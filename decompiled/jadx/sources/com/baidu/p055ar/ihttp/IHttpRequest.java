package com.baidu.p055ar.ihttp;

import com.baidu.p055ar.InterfaceC3120fa;
import java.nio.charset.Charset;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface IHttpRequest {
    IHttpRequest addFile(String str, String str2);

    IHttpRequest addFile(String str, byte[] bArr);

    IHttpRequest addFormData(Map<String, Object> map);

    IHttpRequest addFormField(String str, Object obj);

    IHttpRequest addHeader(String str);

    IHttpRequest addHeaders(String[] strArr);

    IHttpRequest addPart(String str, Object obj);

    IHttpRequest addPartMap(Map<String, Object> map);

    IHttpRequest addQueryField(String str, Object obj);

    IHttpRequest addQueryMap(Map<String, Object> map);

    void cancel();

    void enqueue(InterfaceC3120fa interfaceC3120fa);

    IHttpResponse execute();

    IHttpRequest setAsMultipart();

    IHttpRequest setAsMultipart(String str);

    IHttpRequest setBody(String str);

    IHttpRequest setBody(JSONObject jSONObject);

    IHttpRequest setBody(byte[] bArr);

    IHttpRequest setCharset(Charset charset);

    IHttpRequest setConnectionTimeout(int i10);

    IHttpRequest setMethod(String str);

    void setProgressCallback(IProgressCallback iProgressCallback);

    IHttpRequest setReadTimeout(int i10);

    IHttpRequest setUrl(String str);

    IHttpRequest setUseCache(boolean z10);
}
