package com.baidu.p055ar;

import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;

/* JADX INFO: renamed from: com.baidu.ar.jd */
/* JADX INFO: loaded from: classes.dex */
class C3235jd<T> extends AbstractC3166gr<T, T> {

    /* JADX INFO: renamed from: zU */
    private ICallback f15323zU;

    /* JADX INFO: renamed from: zV */
    private IError f15324zV;

    public C3235jd(ICallback iCallback, IError iError) {
        this.f15323zU = iCallback;
        this.f15324zV = iError;
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a */
    public void mo13372a(int i10, String str, IError iError) {
        IError iError2 = this.f15324zV;
        if (iError2 != null) {
            iError2.onError(i10, str, null);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: cK */
    public void mo13374cK() {
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a */
    public void mo13373a(T t10, ICallbackWith<T> iCallbackWith, IError iError) {
        ICallback iCallback = this.f15323zU;
        if (iCallback != null) {
            iCallback.run();
        }
    }
}
