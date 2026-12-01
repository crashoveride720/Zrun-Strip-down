package com.efs.sdk.base.core.p241c.p242a;

import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.config.remote.RemoteConfig;
import com.efs.sdk.base.core.model.LogDto;

/* JADX INFO: renamed from: com.efs.sdk.base.core.c.a.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8282f extends AbstractC8277a {
    @Override // com.efs.sdk.base.core.p241c.p242a.AbstractC8277a
    /* JADX INFO: renamed from: a */
    public final void mo43947a(LogDto logDto) {
        Double d10;
        C8296b c8296bM43978a = C8296b.m43978a();
        String logType = logDto.getLogType();
        RemoteConfig remoteConfig = c8296bM43978a.f40160d;
        if (C8296b.f40157a.nextDouble() * 100.0d <= ((!remoteConfig.mUploadSampleRateMap.containsKey(logType) || (d10 = remoteConfig.mUploadSampleRateMap.get(logType)) == null) ? 100.0d : d10.doubleValue())) {
            m43948b(logDto);
        }
    }
}
