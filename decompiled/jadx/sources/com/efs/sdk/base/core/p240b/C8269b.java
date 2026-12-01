package com.efs.sdk.base.core.p240b;

import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p239a.C8264a;
import com.efs.sdk.base.core.p239a.C8266c;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: renamed from: com.efs.sdk.base.core.b.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8269b implements InterfaceC8271d {
    @Override // com.efs.sdk.base.core.p240b.InterfaceC8271d
    /* JADX INFO: renamed from: a */
    public final HttpResponse mo43928a(LogDto logDto, boolean z10) {
        HttpResponse httpResponseM43913a;
        C8266c c8266cM43920a = C8266c.m43920a();
        c8266cM43920a.f40062d = logDto.getCp();
        c8266cM43920a.f40063e = logDto.getDe();
        c8266cM43920a.f40065g = logDto.getLogProtocol();
        c8266cM43920a.f40066h = logDto.getLogType();
        c8266cM43920a.f40073o = logDto.getBodySize();
        String strM43991a = C8296b.m43978a().m43991a(false);
        Log.m44029i("efs.LogSendAction.Codelog", "send data url is ".concat(String.valueOf(strM43991a)));
        if (logDto.getLogBodyType() == 0) {
            httpResponseM43913a = C8264a.m43909a().m43914a(strM43991a, c8266cM43920a, logDto.getData(), logDto.isLimitByFlow());
        } else {
            httpResponseM43913a = 1 == logDto.getLogBodyType() ? C8264a.m43909a().m43913a(strM43991a, c8266cM43920a, logDto.getFile(), logDto.isLimitByFlow()) : new HttpResponse();
        }
        if (httpResponseM43913a.succ && z10) {
            FileUtil.delete(logDto.getFile());
        }
        return httpResponseM43913a;
    }
}
