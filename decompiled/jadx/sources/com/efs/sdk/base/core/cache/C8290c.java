package com.efs.sdk.base.core.cache;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import java.io.File;

/* JADX INFO: renamed from: com.efs.sdk.base.core.cache.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8290c implements InterfaceC8291d {
    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final void mo43959a(LogDto logDto) {
        if (logDto.getData() == null) {
            return;
        }
        String fileName = FileUtil.getFileName(logDto);
        File file = new File(C8311a.m44049h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), fileName);
        FileUtil.write(file, logDto.getData());
        try {
            if (ControllerCenter.getGlobalEnvStruct().isEnablePaBackup() && "patrace".equals(logDto.getLogType())) {
                File file2 = new File(ControllerCenter.getGlobalEnvStruct().mAppContext.getApplicationInfo().dataDir + File.separator + "apm_backup_files", fileName);
                FileUtil.copy(file, file2);
                if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
                    Log.m44021d("efs.base", "backup patrace file to " + file2.getAbsolutePath());
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        C8306f.a.f40205a.f40203c.m44009b();
        C8306f.a.f40205a.f40203c.m44010c();
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final void mo43961a(String str) {
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final void mo43960a(File file) throws Throwable {
        FileUtil.move(file, C8311a.m44049h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final boolean mo43962a(File file, LogDto logDto) {
        if (!file.exists()) {
            return false;
        }
        logDto.setFile(file);
        logDto.setSendImediately(true);
        logDto.setLogBodyType(1);
        return true;
    }
}
