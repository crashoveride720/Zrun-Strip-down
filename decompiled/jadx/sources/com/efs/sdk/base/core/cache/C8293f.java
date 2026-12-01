package com.efs.sdk.base.core.cache;

import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p240b.HandlerC8270c;
import com.efs.sdk.base.core.util.FileUtil;
import java.io.File;

/* JADX INFO: renamed from: com.efs.sdk.base.core.cache.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8293f implements IFileFilter {
    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final boolean filter(File file) {
        String name = file.getName();
        LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
        if (logDtoCreateLogDtoByName != null) {
            return ("wa".equals(logDtoCreateLogDtoByName.getLogType()) || HandlerC8270c.m43930a().m43936a(logDtoCreateLogDtoByName.getLogType(), file.length())) ? false : true;
        }
        CacheManager.getInstance().onChangeDtoError(file);
        return true;
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final void finish() {
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final void finish(boolean z10, boolean z11) {
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final boolean hasTask() {
        return false;
    }
}
