package com.efs.sdk.base.core.p241c.p242a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.util.C8316b;
import com.efs.sdk.base.core.util.Log;

/* JADX INFO: renamed from: com.efs.sdk.base.core.c.a.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8279c extends AbstractC8277a {
    /* JADX INFO: renamed from: c */
    private static boolean m43949c(LogDto logDto) {
        return logDto.isCp() || (1 == logDto.getLogProtocol() && !logDto.isSendImediately()) || 1 == logDto.getLogBodyType();
    }

    @Override // com.efs.sdk.base.core.p241c.p242a.AbstractC8277a
    /* JADX INFO: renamed from: a */
    public final void mo43947a(LogDto logDto) {
        if (m43949c(logDto)) {
            m43948b(logDto);
            return;
        }
        byte[] bArrM44064a = C8316b.m44064a(logDto.getData());
        if (bArrM44064a == null) {
            Log.m44037w("efs.base", "gzip error");
            m43948b(logDto);
        } else {
            logDto.setData(bArrM44064a);
            logDto.setCp(Constants.CP_GZIP);
            m43948b(logDto);
        }
    }
}
