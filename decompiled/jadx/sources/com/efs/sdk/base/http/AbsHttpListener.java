package com.efs.sdk.base.http;

import com.efs.sdk.base.core.util.concurrent.InterfaceC8319b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbsHttpListener implements InterfaceC8319b<HttpResponse> {
    public abstract void onError(HttpResponse httpResponse);

    public abstract void onSuccess(HttpResponse httpResponse);

    @Override // com.efs.sdk.base.core.util.concurrent.InterfaceC8319b
    public void result(HttpResponse httpResponse) {
        if (httpResponse == null || !httpResponse.succ) {
            onError(httpResponse);
        } else {
            onSuccess(httpResponse);
        }
    }
}
