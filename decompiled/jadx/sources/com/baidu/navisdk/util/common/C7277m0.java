package com.baidu.navisdk.util.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.m0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7277m0 {

    /* JADX INFO: renamed from: c */
    private static C7277m0 f34793c;

    /* JADX INFO: renamed from: a */
    private HandlerThread f34794a;

    /* JADX INFO: renamed from: b */
    private Handler f34795b;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.m0$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            if (message.what != 1) {
                return;
            }
            int i10 = message.arg1;
            BufferedWriter bufferedWriter = null;
            try {
                try {
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(C7277m0.this.m38174a("error_code.txt"), true));
                        try {
                            bufferedWriter2.write(C7277m0.this.m38176b(i10));
                            bufferedWriter2.newLine();
                            bufferedWriter2.flush();
                            bufferedWriter2.close();
                        } catch (IOException e10) {
                            e = e10;
                            bufferedWriter = bufferedWriter2;
                            LogUtil.m37974e("SDKDebugUtil", "e:" + e.getMessage());
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e12) {
                        e = e12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    private C7277m0() {
        HandlerThread handlerThread = new HandlerThread("sdkDebug");
        this.f34794a = handlerThread;
        this.f34795b = null;
        if (!handlerThread.isAlive()) {
            this.f34794a.start();
        }
        this.f34795b = new a(this.f34794a.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public File m38174a(String str) {
        File file = new File(C7285q0.m38240j().m38245b() + WatchConstant.FAT_FS_ROOT + str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException e10) {
            e10.printStackTrace();
            return file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public String m38176b(int i10) {
        return new SimpleDateFormat("yyyyMMdd_HH:mm:ss_").format(new Date()) + String.valueOf(i10);
    }

    /* JADX INFO: renamed from: a */
    public static C7277m0 m38172a() {
        if (f34793c == null) {
            synchronized (C7277m0.class) {
                try {
                    if (f34793c == null) {
                        f34793c = new C7277m0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f34793c;
    }

    /* JADX INFO: renamed from: a */
    public void m38177a(int i10) {
        Handler handler = this.f34795b;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(1);
            messageObtainMessage.arg1 = i10;
            messageObtainMessage.sendToTarget();
        }
    }
}
