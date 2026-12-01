package com.efs.sdk.base.core.cache;

import android.os.Handler;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C8318a;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import java.io.File;

/* JADX INFO: renamed from: com.efs.sdk.base.core.cache.b */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC8289b extends Handler implements Runnable {

    /* JADX INFO: renamed from: a */
    boolean f40120a;

    /* JADX INFO: renamed from: b */
    boolean f40121b;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.cache.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final HandlerC8289b f40122a = new HandlerC8289b(0);
    }

    private HandlerC8289b() {
        super(C8318a.f40248a.getLooper());
        this.f40120a = true;
        this.f40121b = true;
        sendEmptyMessageDelayed(2, 60000L);
    }

    /* JADX INFO: renamed from: a */
    public static HandlerC8289b m43957a() {
        return a.f40122a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 2) {
            WorkThreadUtil.submit(this);
            return;
        }
        Log.m44037w("efs.cache", "disk listener not support command: " + message.what);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CacheManager.getInstance();
        File fileM44049h = C8311a.m44049h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM44049h.exists()) {
            for (File file : FileUtil.listFiles(fileM44049h)) {
                if (CacheManager.m43953a(file.getName())) {
                    CacheManager.m43952a(file);
                }
            }
        }
        CacheManager.getInstance();
        File fileM44050i = C8311a.m44050i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM44050i.exists()) {
            for (File file2 : FileUtil.listFiles(fileM44050i)) {
                if (CacheManager.m43953a(file2.getName())) {
                    CacheManager.m43952a(file2);
                }
            }
        }
        long j10 = Long.parseLong(C8296b.m43978a().m43990a("disk_bytes", "4194304"));
        long folderSize = FileUtil.getFolderSize(C8311a.m44049h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + FileUtil.getFolderSize(C8311a.m44045d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        boolean z10 = folderSize < j10;
        this.f40120a = z10;
        if (!z10) {
            Log.m44037w("efs.cache", "Cache Limited! curr " + folderSize + "byte, max " + j10 + " byte.");
        }
        long j11 = Long.parseLong(C8296b.m43978a().m43990a("apm_codelog_store_max", "5")) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        long folderSize2 = FileUtil.getFolderSize(C8311a.m44050i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())) + FileUtil.getFolderSize(C8311a.m44046e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
        boolean z11 = folderSize2 < j11;
        this.f40121b = z11;
        if (!z11) {
            Log.m44037w("efs.cache", "code log. Cache Limited! curr " + folderSize2 + "byte, max " + j11 + " byte.");
        }
        sendEmptyMessageDelayed(2, 600000L);
    }

    public /* synthetic */ HandlerC8289b(byte b10) {
        this();
    }
}
