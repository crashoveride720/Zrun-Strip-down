package com.efs.sdk.base.core.p240b;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.efs.sdk.base.core.b.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C8275h {

    /* JADX INFO: renamed from: b */
    static FileLock f40101b;

    /* JADX INFO: renamed from: a */
    volatile int f40102a;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.b.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8275h f40105a = new C8275h(0);
    }

    private C8275h() {
        this.f40102a = 0;
        m43942a(ControllerCenter.getGlobalEnvStruct().mAppContext);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m43942a(final Context context) {
        Log.m44037w("efs.send_log", "tryFileLock start! ");
        this.f40102a = 1;
        new Thread(new Runnable() { // from class: com.efs.sdk.base.core.b.h.1
            @Override // java.lang.Runnable
            public final void run() {
                FileLock fileLockLock;
                try {
                    File fileM44040a = C8311a.m44040a(context);
                    if (!fileM44040a.exists()) {
                        fileM44040a.mkdirs();
                    }
                    File file = new File(fileM44040a.getPath() + File.separator + "sendlock");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    do {
                        fileLockLock = new FileOutputStream(file).getChannel().lock();
                        C8275h.f40101b = fileLockLock;
                    } while (!fileLockLock.isValid());
                    Log.m44037w("efs.send_log", "tryFileLock sendlock sucess! processname: " + ProcessUtil.getCurrentProcessName());
                    C8275h.this.f40102a = 2;
                } catch (Exception e10) {
                    Log.m44037w("efs.send_log", "tryFileLock fail! " + e10.getMessage());
                    C8275h.this.f40102a = 0;
                }
            }
        }).start();
    }

    public /* synthetic */ C8275h(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m43943a() {
        if (this.f40102a == 2) {
            return true;
        }
        if (this.f40102a != 0) {
            return false;
        }
        m43942a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        return false;
    }
}
