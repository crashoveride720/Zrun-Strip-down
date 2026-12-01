package com.baidu.p055ar;

import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.content.IRequestCallback;

/* JADX INFO: renamed from: com.baidu.ar.cu */
/* JADX INFO: loaded from: classes.dex */
public class C3043cu<T> extends AbstractC3166gr<T, T> {

    /* JADX INFO: renamed from: nZ */
    private IRequestCallback<T> f14556nZ;

    public C3043cu(IRequestCallback<T> iRequestCallback) {
        this.f14556nZ = iRequestCallback;
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a */
    public void mo13372a(int i10, String str, IError iError) {
        IRequestCallback<T> iRequestCallback = this.f14556nZ;
        if (iRequestCallback != null) {
            iRequestCallback.onFail(i10, str);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: cK */
    public void mo13374cK() {
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a */
    public void mo13373a(T t10, ICallbackWith<T> iCallbackWith, IError iError) {
        IRequestCallback<T> iRequestCallback = this.f14556nZ;
        if (iRequestCallback != null) {
            iRequestCallback.onResponse(t10);
        }
    }
}
