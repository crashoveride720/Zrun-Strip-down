package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.IHttpResponse;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.baidu.ar.et */
/* JADX INFO: loaded from: classes.dex */
class C3111et implements IHttpResponse {

    /* JADX INFO: renamed from: lV */
    private int f14831lV;

    /* JADX INFO: renamed from: nL */
    private String f14832nL;

    /* JADX INFO: renamed from: rA */
    private Charset f14833rA;

    /* JADX INFO: renamed from: rD */
    private HttpURLConnection f14834rD;

    /* JADX INFO: renamed from: sa */
    private String f14835sa;

    public C3111et(HttpURLConnection httpURLConnection, Charset charset) {
        this.f14834rD = httpURLConnection;
        this.f14833rA = charset;
        this.f14831lV = httpURLConnection.getResponseCode();
        this.f14832nL = httpURLConnection.getResponseMessage();
    }

    @Override // com.baidu.p055ar.ihttp.IHttpResponse
    public int getCode() {
        return this.f14831lV;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpResponse
    public String getContent() throws IOException {
        String str = this.f14835sa;
        if (str != null) {
            return str;
        }
        InputStream stream = getStream();
        if (stream == null) {
            C2923a0.m12816a("Http请求响应输入流已不可访问，请不要在关闭输入流后再调用该方法");
            return null;
        }
        String strName = this.f14833rA.name();
        InputStreamReader inputStreamReader = new InputStreamReader(stream, strName);
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[4096];
        while (true) {
            int i10 = inputStreamReader.read(cArr);
            if (i10 <= 0) {
                break;
            }
            stringWriter.write(cArr, 0, i10);
        }
        String string = stringWriter.toString();
        inputStreamReader.close();
        stringWriter.close();
        if (DataUtil.UTF8.equalsIgnoreCase(strName)) {
            string = C3112eu.m13682aE(string);
        }
        this.f14835sa = string;
        return string;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpResponse
    public int getContentLength() {
        return this.f14834rD.getContentLength();
    }

    @Override // com.baidu.p055ar.ihttp.IHttpResponse
    public String getHeader(String str) {
        return this.f14834rD.getHeaderField(str);
    }

    @Override // com.baidu.p055ar.ihttp.IHttpResponse
    public String getMessage() {
        return this.f14832nL;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpResponse
    public InputStream getStream() {
        return this.f14834rD.getInputStream();
    }

    @Override // com.baidu.p055ar.ihttp.IHttpResponse
    public boolean isSuccess() {
        int code = getCode();
        return code >= 200 && code < 300;
    }
}
