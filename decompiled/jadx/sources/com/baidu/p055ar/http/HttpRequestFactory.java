package com.baidu.p055ar.http;

import com.baidu.p055ar.C3106eo;
import com.baidu.p055ar.C3107ep;
import com.baidu.p055ar.C3108eq;
import com.baidu.p055ar.InterfaceC3122fb;
import com.baidu.p055ar.ihttp.IHttpRequest;

/* JADX INFO: loaded from: classes.dex */
public class HttpRequestFactory implements InterfaceC3122fb {

    /* JADX INFO: renamed from: rR */
    private volatile C3107ep f15154rR;

    public C3107ep getExecutor() {
        if (this.f15154rR == null) {
            synchronized (this) {
                try {
                    if (this.f15154rR == null) {
                        this.f15154rR = new C3107ep(2, 5, 1000, 60L);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f15154rR;
    }

    @Override // com.baidu.p055ar.InterfaceC3122fb
    public IHttpRequest newRequest() {
        C3108eq c3108eq = new C3108eq(this);
        c3108eq.setCharset(C3106eo.f14809rF);
        c3108eq.setConnectionTimeout(2000);
        c3108eq.setReadTimeout(30000);
        c3108eq.setUseCache(false);
        c3108eq.addHeaders(C3106eo.f14810rG);
        return c3108eq;
    }

    @Override // com.baidu.p055ar.InterfaceC3122fb
    public void release() {
        if (this.f15154rR != null) {
            this.f15154rR.shutdown();
            this.f15154rR = null;
        }
    }
}
