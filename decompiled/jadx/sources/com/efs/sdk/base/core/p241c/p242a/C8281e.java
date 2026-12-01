package com.efs.sdk.base.core.p241c.p242a;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p240b.HandlerC8270c;
import com.efs.sdk.base.core.p240b.HandlerC8272e;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: renamed from: com.efs.sdk.base.core.c.a.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C8281e extends AbstractC8277a {
    @Override // com.efs.sdk.base.core.p241c.p242a.AbstractC8277a
    /* JADX INFO: renamed from: a */
    public final void mo43947a(LogDto logDto) {
        HttpResponse httpResponseMo43928a;
        if (!logDto.isSendImediately()) {
            m43948b(logDto);
            return;
        }
        HandlerC8272e handlerC8272eM43938a = HandlerC8272e.m43938a();
        if (!logDto.isLimitByFlow() || HandlerC8270c.m43930a().m43936a(logDto.getLogType(), logDto.getBodySize())) {
            C8306f.a.f40205a.f40203c.m44009b();
            C8306f.a.f40205a.f40203c.m44010c();
            httpResponseMo43928a = handlerC8272eM43938a.f40085c.mo43928a(logDto, false);
        } else {
            httpResponseMo43928a = new HttpResponse();
            httpResponseMo43928a.data = "flow_limit";
        }
        logDto.setResponseDto(httpResponseMo43928a);
        m43948b(logDto);
    }
}
