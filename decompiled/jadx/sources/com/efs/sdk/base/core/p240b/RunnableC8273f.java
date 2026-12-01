package com.efs.sdk.base.core.p240b;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: renamed from: com.efs.sdk.base.core.b.f */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC8273f implements Runnable {

    /* JADX INFO: renamed from: a */
    private LogDto f40095a;

    /* JADX INFO: renamed from: b */
    private InterfaceC8271d f40096b;

    /* JADX INFO: renamed from: c */
    private String f40097c;

    public RunnableC8273f(LogDto logDto, InterfaceC8271d interfaceC8271d, String str) {
        this.f40095a = logDto;
        this.f40096b = interfaceC8271d;
        this.f40097c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC8271d interfaceC8271d;
        LogDto logDto = this.f40095a;
        HttpResponse httpResponse = (logDto == null || (interfaceC8271d = this.f40096b) == null) ? new HttpResponse() : interfaceC8271d.mo43928a(logDto, true);
        HandlerC8272e.m43938a().m43939a(this.f40097c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.f40097c = null;
        this.f40096b = null;
    }
}
