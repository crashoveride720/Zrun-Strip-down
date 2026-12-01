package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.http.HttpRequestFactory;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.eq */
/* JADX INFO: loaded from: classes.dex */
public class C3108eq implements IHttpRequest {

    /* JADX INFO: renamed from: oe */
    private IProgressCallback f14817oe;

    /* JADX INFO: renamed from: rC */
    private C3109er f14818rC;

    /* JADX INFO: renamed from: rN */
    private HttpRequestFactory f14819rN;

    /* JADX INFO: renamed from: rO */
    private C3117ez f14820rO = new C3117ez();

    /* JADX INFO: renamed from: rP */
    private InterfaceC3113ev f14821rP = null;

    /* JADX INFO: renamed from: rQ */
    private InterfaceRunnableC3114ew f14822rQ;

    public C3108eq(HttpRequestFactory httpRequestFactory) {
        this.f14819rN = httpRequestFactory;
        C3109er c3109er = new C3109er();
        this.f14818rC = c3109er;
        c3109er.method = "GET";
        c3109er.f14825rU = new HashMap();
        this.f14818rC.f14824rT = new C3110es();
        this.f14822rQ = null;
    }

    /* JADX INFO: renamed from: a */
    private String m13672a(InterfaceC3113ev interfaceC3113ev) {
        if (interfaceC3113ev instanceof C3116ey) {
            return "该请求已通过setBody设置请求体数据，不能再使用其他方式添加数据";
        }
        if (interfaceC3113ev instanceof C3104em) {
            return "该请求是FormData方式传输数据，请使用addFormData或addFormField添加请求体数据";
        }
        return interfaceC3113ev instanceof C3115ex ? "该请求是Multipart方式传输数据，请使用addPart、addPartMap或addFile添加请求体数据" : "";
    }

    /* JADX INFO: renamed from: aA */
    private boolean m13673aA(String str) {
        InterfaceC3113ev interfaceC3113ev = this.f14821rP;
        if (interfaceC3113ev != null && !(interfaceC3113ev instanceof C3116ey)) {
            this.f14818rC.m13677aB(m13672a(interfaceC3113ev));
            return false;
        }
        if (interfaceC3113ev == null) {
            C3116ey c3116ey = new C3116ey();
            this.f14821rP = c3116ey;
            c3116ey.mo13663a(this.f14818rC.f14823rS);
        }
        if (TextUtils.isEmpty(str) || this.f14818rC.f14825rU.containsKey("Content-Type")) {
            return true;
        }
        addHeader("Content-Type", str);
        return true;
    }

    /* JADX INFO: renamed from: az */
    private boolean m13674az(String str) {
        C3109er c3109er;
        String strM13672a;
        InterfaceC3113ev interfaceC3113ev = this.f14821rP;
        if (interfaceC3113ev != null && !(interfaceC3113ev instanceof C3115ex)) {
            c3109er = this.f14818rC;
            strM13672a = m13672a(interfaceC3113ev);
        } else {
            if (interfaceC3113ev == null) {
                C3115ex c3115ex = new C3115ex();
                this.f14821rP = c3115ex;
                c3115ex.mo13663a(this.f14818rC.f14823rS);
                C3115ex c3115ex2 = (C3115ex) this.f14821rP;
                if (TextUtils.isEmpty(str)) {
                    return true;
                }
                c3115ex2.m13685aF(str);
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            C3115ex c3115ex3 = (C3115ex) this.f14821rP;
            if (c3115ex3.isEmpty() || str.equals(c3115ex3.getBoundary())) {
                return true;
            }
            c3109er = this.f14818rC;
            strM13672a = "已经添加请求体内容，不能再更改boundary";
        }
        c3109er.m13677aB(strM13672a);
        return false;
    }

    /* JADX INFO: renamed from: dL */
    private boolean m13675dL() {
        InterfaceC3113ev interfaceC3113ev = this.f14821rP;
        if (interfaceC3113ev != null && !(interfaceC3113ev instanceof C3104em)) {
            this.f14818rC.m13677aB(m13672a(interfaceC3113ev));
            return false;
        }
        if (interfaceC3113ev != null) {
            return true;
        }
        C3104em c3104em = new C3104em();
        this.f14821rP = c3104em;
        c3104em.mo13663a(this.f14818rC.f14823rS);
        return true;
    }

    /* JADX INFO: renamed from: dM */
    private C3109er m13676dM() throws HttpException {
        if (this.f14818rC.hasError()) {
            throw new HttpException(3, this.f14818rC.m13678dN());
        }
        Charset charset = this.f14818rC.f14823rS;
        if (charset != null) {
            addHeader("charset", charset.name());
        }
        try {
            this.f14818rC.url = this.f14820rO.m13690dO();
            if (this.f14821rP != null) {
                if (!this.f14818rC.f14825rU.containsKey("Content-Type")) {
                    String contentType = this.f14821rP.getContentType();
                    if (!TextUtils.isEmpty(contentType)) {
                        this.f14818rC.f14825rU.put("Content-Type", contentType);
                    }
                }
                this.f14818rC.f14826rV = this.f14821rP;
            }
            return this.f14818rC;
        } catch (MalformedURLException e10) {
            throw new HttpException(3, e10);
        }
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addFile(String str, String str2) {
        if (m13674az(null)) {
            ((C3115ex) this.f14821rP).m13687l(str, str2);
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addFormData(Map<String, Object> map) {
        if (map != null && m13675dL()) {
            C3104em c3104em = (C3104em) this.f14821rP;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    c3104em.m13665j(entry.getKey(), entry.getValue().toString());
                }
            }
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addFormField(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null && m13675dL()) {
            ((C3104em) this.f14821rP).m13665j(str, obj.toString());
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addHeader(String str) {
        String[] strArrM13680aC = C3112eu.m13680aC(str);
        if (strArrM13680aC != null) {
            addHeader(strArrM13680aC[0], strArrM13680aC[1]);
            return this;
        }
        this.f14818rC.m13677aB(String.format("Header 格式必须是： \\\"Name: Value\\\". Found: \\\"%s\\\"", str));
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addHeaders(String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                addHeader(str);
            }
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addPart(String str, Object obj) {
        if (obj != null && m13674az(null)) {
            ((C3115ex) this.f14821rP).m13686k(str, obj.toString());
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addPartMap(Map<String, Object> map) {
        if (map != null && m13674az(null)) {
            C3115ex c3115ex = (C3115ex) this.f14821rP;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    c3115ex.m13686k(entry.getKey(), entry.getValue().toString());
                }
            }
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addQueryField(String str, Object obj) {
        if (obj != null) {
            this.f14820rO.m13691m(str, obj.toString());
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addQueryMap(Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    this.f14820rO.m13691m(entry.getKey(), entry.getValue().toString());
                }
            }
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public void cancel() {
        this.f14817oe = null;
        InterfaceRunnableC3114ew interfaceRunnableC3114ew = this.f14822rQ;
        if (interfaceRunnableC3114ew != null) {
            interfaceRunnableC3114ew.cancel();
        }
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public void enqueue(InterfaceC3120fa interfaceC3120fa) {
        InterfaceRunnableC3114ew interfaceRunnableC3114ewM13670a;
        InterfaceRunnableC3114ew interfaceRunnableC3114ew = this.f14822rQ;
        if (interfaceRunnableC3114ew != null) {
            interfaceRunnableC3114ew.cancel();
        }
        C3107ep executor = this.f14819rN.getExecutor();
        try {
            C3109er c3109erM13676dM = m13676dM();
            if (c3109erM13676dM != null) {
                interfaceRunnableC3114ewM13670a = executor.m13668a(c3109erM13676dM, interfaceC3120fa, this.f14817oe);
                this.f14822rQ = interfaceRunnableC3114ewM13670a;
            }
        } catch (HttpException e10) {
            interfaceRunnableC3114ewM13670a = executor.m13670a(e10, interfaceC3120fa);
        }
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpResponse execute() throws Throwable {
        InterfaceRunnableC3114ew interfaceRunnableC3114ew = this.f14822rQ;
        if (interfaceRunnableC3114ew != null) {
            interfaceRunnableC3114ew.cancel();
        }
        InterfaceRunnableC3114ew interfaceRunnableC3114ewM13669a = this.f14819rN.getExecutor().m13669a(m13676dM(), this.f14817oe);
        this.f14822rQ = interfaceRunnableC3114ewM13669a;
        return interfaceRunnableC3114ewM13669a.mo13662dH();
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setAsMultipart() {
        InterfaceC3113ev interfaceC3113ev = this.f14821rP;
        return (interfaceC3113ev == null || !(interfaceC3113ev instanceof C3115ex)) ? setAsMultipart(C3106eo.MULTIPART_BOUNDARY) : this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setBody(String str) {
        if (!TextUtils.isEmpty(str)) {
            m13671a(str.getBytes(this.f14818rC.f14823rS), "application/x-www-form-urlencoded");
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setCharset(Charset charset) {
        this.f14818rC.f14823rS = charset;
        this.f14820rO.m13688a(charset);
        InterfaceC3113ev interfaceC3113ev = this.f14821rP;
        if (interfaceC3113ev != null) {
            interfaceC3113ev.mo13663a(charset);
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setConnectionTimeout(int i10) {
        this.f14818rC.f14824rT.f14828rX = i10;
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setMethod(String str) {
        if (str != null) {
            this.f14818rC.method = str.toUpperCase();
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public void setProgressCallback(IProgressCallback iProgressCallback) {
        this.f14817oe = iProgressCallback;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setReadTimeout(int i10) {
        this.f14818rC.f14824rT.f14829rY = i10;
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setUrl(String str) {
        this.f14820rO.m13689aG(str);
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setUseCache(boolean z10) {
        this.f14818rC.f14824rT.f14830rZ = z10;
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest addFile(String str, byte[] bArr) {
        if (m13674az(null)) {
            ((C3115ex) this.f14821rP).m13684a(str, bArr);
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setAsMultipart(String str) {
        if (m13674az(str)) {
            ((C3115ex) this.f14821rP).m13685aF(str);
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setBody(JSONObject jSONObject) {
        if (jSONObject != null) {
            m13671a(jSONObject.toString().getBytes(this.f14818rC.f14823rS), "application/json");
        }
        return this;
    }

    @Override // com.baidu.p055ar.ihttp.IHttpRequest
    public IHttpRequest setBody(byte[] bArr) {
        return m13671a(bArr, null);
    }

    /* JADX INFO: renamed from: a */
    private IHttpRequest m13671a(byte[] bArr, String str) {
        if (m13673aA(str)) {
            ((C3116ey) this.f14821rP).setData(bArr);
        }
        return this;
    }

    private void addHeader(String str, String str2) {
        this.f14818rC.f14825rU.put(str, str2);
    }
}
