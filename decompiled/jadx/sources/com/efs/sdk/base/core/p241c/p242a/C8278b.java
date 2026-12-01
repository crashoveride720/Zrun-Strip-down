package com.efs.sdk.base.core.p241c.p242a;

import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.model.LogDto;

/* JADX INFO: renamed from: com.efs.sdk.base.core.c.a.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8278b extends AbstractC8277a {
    @Override // com.efs.sdk.base.core.p241c.p242a.AbstractC8277a
    /* JADX INFO: renamed from: a */
    public final void mo43947a(LogDto logDto) {
        if (logDto.isSendImediately()) {
            m43948b(logDto);
        } else {
            CacheManager.getInstance().put(logDto);
        }
    }
}
