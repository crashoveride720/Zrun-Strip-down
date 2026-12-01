package com.efs.sdk.base.core.p240b;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: renamed from: com.efs.sdk.base.core.b.g */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC8274g implements Runnable {

    /* JADX INFO: renamed from: a */
    private LogDto f40098a;

    /* JADX INFO: renamed from: b */
    private InterfaceC8271d f40099b;

    /* JADX INFO: renamed from: c */
    private String f40100c;

    public RunnableC8274g(LogDto logDto, InterfaceC8271d interfaceC8271d, String str) {
        this.f40098a = logDto;
        this.f40099b = interfaceC8271d;
        this.f40100c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC8271d interfaceC8271d;
        LogDto logDto = this.f40098a;
        HttpResponse httpResponse = (logDto == null || (interfaceC8271d = this.f40099b) == null) ? new HttpResponse() : interfaceC8271d.mo43928a(logDto, true);
        HandlerC8272e.m43938a().m43940b(this.f40100c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.f40100c = null;
        this.f40099b = null;
    }
}
