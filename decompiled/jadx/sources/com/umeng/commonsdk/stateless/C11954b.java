package com.umeng.commonsdk.stateless;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.IntentFilter;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C11934a;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.vchannel.C11997a;
import java.io.File;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.umeng.commonsdk.stateless.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11954b {

    /* JADX INFO: renamed from: a */
    public static final int f68203a = 273;

    /* JADX INFO: renamed from: b */
    private static Context f68204b = null;

    /* JADX INFO: renamed from: c */
    private static HandlerThread f68205c = null;

    /* JADX INFO: renamed from: d */
    private static Handler f68206d = null;

    /* JADX INFO: renamed from: f */
    private static final int f68208f = 274;

    /* JADX INFO: renamed from: g */
    private static final int f68209g = 275;

    /* JADX INFO: renamed from: h */
    private static final int f68210h = 512;

    /* JADX INFO: renamed from: i */
    private static a f68211i = null;

    /* JADX INFO: renamed from: j */
    private static IntentFilter f68212j = null;

    /* JADX INFO: renamed from: k */
    private static volatile boolean f68213k = false;

    /* JADX INFO: renamed from: e */
    private static Object f68207e = new Object();

    /* JADX INFO: renamed from: l */
    private static LinkedList<String> f68214l = new LinkedList<>();

    /* JADX INFO: renamed from: com.umeng.commonsdk.stateless.b$a */
    public static class a extends FileObserver {
        public a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i10, String str) {
            if ((i10 & 8) != 8) {
                return;
            }
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C11954b.m65498a(274);
        }
    }

    public C11954b(Context context) {
        synchronized (f68207e) {
            if (context != null) {
                try {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        f68204b = applicationContext;
                        if (applicationContext != null && f68205c == null) {
                            HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                            f68205c = handlerThread;
                            handlerThread.start();
                            if (f68211i == null) {
                                String str = f68204b.getFilesDir() + File.separator + C11953a.f68198f;
                                File file = new File(str);
                                if (!file.exists()) {
                                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                    file.mkdir();
                                }
                                a aVar = new a(str);
                                f68211i = aVar;
                                aVar.startWatching();
                                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                            }
                            if (f68206d == null) {
                                f68206d = new Handler(f68205c.getLooper()) { // from class: com.umeng.commonsdk.stateless.b.1
                                    @Override // android.os.Handler
                                    public void handleMessage(Message message) {
                                        int i10 = message.what;
                                        if (i10 != 512) {
                                            switch (i10) {
                                                case 273:
                                                    C11954b.m65512l();
                                                    return;
                                                case 274:
                                                    C11954b.m65514n();
                                                    return;
                                                case 275:
                                                    C11954b.m65516p();
                                                    break;
                                                default:
                                                    return;
                                            }
                                        }
                                        C11954b.m65517q();
                                    }
                                };
                            }
                        }
                    } catch (Throwable th2) {
                        UMCrashManager.reportCrash(context, th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65499a(boolean z10) {
        f68213k = z10;
        if (!z10) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
        } else {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
            m65502b(274);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m65502b(int i10) {
        Handler handler;
        try {
            if (!f68213k || (handler = f68206d) == null || handler.hasMessages(i10)) {
                return;
            }
            Message messageObtainMessage = f68206d.obtainMessage();
            messageObtainMessage.what = i10;
            f68206d.sendMessage(messageObtainMessage);
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f68204b, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m65503c() {
        m65502b(275);
    }

    /* JADX INFO: renamed from: d */
    public static void m65504d() {
        m65502b(512);
    }

    /* JADX INFO: renamed from: i */
    private static void m65509i() {
        File[] fileArrM65536c = C11956d.m65536c(f68204b);
        if (fileArrM65536c != null) {
            if (f68214l.size() > 0) {
                f68214l.clear();
            }
            for (File file : fileArrM65536c) {
                f68214l.add(file.getAbsolutePath());
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private static String m65510j() {
        try {
            String strPeek = f68214l.peek();
            if (strPeek == null) {
                return strPeek;
            }
            try {
                f68214l.removeFirst();
                return strPeek;
            } catch (Throwable unused) {
                return strPeek;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: k */
    private static void m65511k() {
        String strPollFirst;
        byte[] bArrM65529a;
        if (f68214l.size() <= 0) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            strPollFirst = f68214l.pollFirst();
            if (!TextUtils.isEmpty(strPollFirst)) {
                File file = new File(strPollFirst);
                if (file.exists()) {
                    C11955c c11955c = new C11955c(f68204b);
                    try {
                        bArrM65529a = C11956d.m65529a(strPollFirst);
                    } catch (Exception unused) {
                        bArrM65529a = null;
                    }
                    String name = file.getName();
                    String strSubstring = !TextUtils.isEmpty(name) ? name.substring(0, 1) : C11807bt.f67030aN;
                    String strM65535c = C11956d.m65535c(C11956d.m65537d(name));
                    if (SdkVersion.SDK_TYPE == 0) {
                        c11955c.m65519a();
                    } else {
                        C11953a.f68199g = C11953a.f68202j;
                        c11955c.m65521b();
                    }
                    if (c11955c.m65520a(bArrM65529a, strM65535c, C11997a.f68545c.equalsIgnoreCase(strM65535c) ? C11997a.f68543a : C11953a.f68200h, strSubstring) && !file.delete()) {
                        file.delete();
                    }
                } else {
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                }
            }
        } while (strPollFirst != null);
        f68214l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static void m65512l() {
        File fileM65523a;
        byte[] bArrM65529a;
        if (!f68213k || f68204b == null) {
            return;
        }
        do {
            try {
                fileM65523a = C11956d.m65523a(f68204b);
                if (fileM65523a != null && fileM65523a.getParentFile() != null && !TextUtils.isEmpty(fileM65523a.getParentFile().getName())) {
                    C11955c c11955c = new C11955c(f68204b);
                    String str = new String(Base64.decode(fileM65523a.getParentFile().getName(), 0));
                    if (C11934a.f68099a.equalsIgnoreCase(str) || C11934a.f68100b.equalsIgnoreCase(str) || C11934a.f68094H.equalsIgnoreCase(str)) {
                        new File(fileM65523a.getAbsolutePath()).delete();
                    } else {
                        ULog.m65606i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                        try {
                            bArrM65529a = C11956d.m65529a(fileM65523a.getAbsolutePath());
                        } catch (Exception unused) {
                            bArrM65529a = null;
                        }
                        String str2 = C11807bt.f67030aN;
                        if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str)) {
                            str2 = "s";
                        }
                        if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str)) {
                            str2 = "p";
                        }
                        if (SdkVersion.SDK_TYPE == 0) {
                            c11955c.m65519a();
                        } else {
                            C11953a.f68199g = C11953a.f68202j;
                            c11955c.m65521b();
                        }
                        if (!c11955c.m65520a(bArrM65529a, str, C11997a.f68545c.equalsIgnoreCase(str) ? C11997a.f68543a : C11953a.f68200h, str2)) {
                            ULog.m65606i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.m65606i("walle", "[stateless] Send envelope file success, delete it.");
                        File file = new File(fileM65523a.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.m65606i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                        }
                    }
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(f68204b, th2);
            }
        } while (fileM65523a != null);
        m65513m();
    }

    /* JADX INFO: renamed from: m */
    private static void m65513m() {
        try {
            File file = new File(f68204b.getFilesDir() + File.separator + C11953a.f68197e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
                C11956d.m65528a(file);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static void m65514n() {
        if (!f68213k || f68204b == null) {
            return;
        }
        m65509i();
        m65511k();
        m65503c();
    }

    /* JADX INFO: renamed from: o */
    private static void m65515o() {
        try {
            File file = new File(f68204b.getFilesDir() + File.separator + C11953a.f68197e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
                m65502b(273);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static void m65516p() {
        m65515o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static void m65517q() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65500a() {
        synchronized (f68207e) {
            try {
                return f68211i != null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65498a(int i10) {
        Handler handler;
        if (!f68213k || (handler = f68206d) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i10;
        f68206d.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: b */
    public static void m65501b() {
        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        m65502b(274);
    }
}
