package com.efs.sdk.base.core.p241c.p242a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p241c.C8283b;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* JADX INFO: renamed from: com.efs.sdk.base.core.c.a.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8280d extends AbstractC8277a {

    /* JADX INFO: renamed from: b */
    private ILogEncryptAction f40108b;

    public C8280d() {
        if (ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null) {
            this.f40108b = new C8283b();
        } else {
            this.f40108b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
        }
    }

    @Override // com.efs.sdk.base.core.p241c.p242a.AbstractC8277a
    /* JADX INFO: renamed from: a */
    public final void mo43947a(LogDto logDto) {
        if (logDto.isDe() || "wa".equals(logDto.getLogType()) || !Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType()) || 1 == logDto.getLogBodyType()) {
            m43948b(logDto);
            return;
        }
        byte[] bArrEncrypt = this.f40108b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), logDto.getData());
        if (bArrEncrypt != null) {
            logDto.setData(bArrEncrypt);
            logDto.setDe(this.f40108b.getDeVal());
        }
        m43948b(logDto);
    }
}
