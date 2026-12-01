package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.internal.C11938d;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C11941c;
import com.umeng.commonsdk.internal.utils.C11949k;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C11996d;

/* JADX INFO: loaded from: classes2.dex */
public class UMInnerImpl {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f67925a = 0;
    private static boolean isInternal = false;

    public static synchronized void initAndSendInternal(final Context context) {
        if (context != null) {
            try {
                if (!isInternal) {
                    new Thread(new Runnable() { // from class: com.umeng.commonsdk.UMInnerImpl.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                String currentProcessName = UMFrUtils.getCurrentProcessName(context);
                                String packageName = context.getPackageName();
                                if (TextUtils.isEmpty(currentProcessName) || TextUtils.isEmpty(packageName) || !currentProcessName.equals(packageName)) {
                                    return;
                                }
                                try {
                                    if (FieldManager.allow(C11996d.f68511aq) && !C11941c.m65468a(context).m65470a()) {
                                        C11941c.m65468a(context).m65471b();
                                    }
                                } catch (Throwable th2) {
                                    ULog.m65600e(UMModuleRegister.INNER, "e is " + th2);
                                }
                                try {
                                    C11949k.m65493b(context);
                                } catch (Throwable th3) {
                                    ULog.m65600e(UMModuleRegister.INNER, "e is " + th3);
                                }
                            } catch (Throwable th4) {
                                UMCrashManager.reportCrash(context, th4);
                            }
                        }
                    }).start();
                    isInternal = true;
                    sendInternal(context);
                }
            } catch (Throwable th2) {
                ULog.m65600e(UMModuleRegister.INNER, "e is " + th2.getMessage());
                UMCrashManager.reportCrash(context, th2);
            }
        }
    }

    private static synchronized void sendInternal(final Context context) {
        if (context != null) {
            try {
                new Thread(new Runnable() { // from class: com.umeng.commonsdk.UMInnerImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String currentProcessName = UMFrUtils.getCurrentProcessName(context);
                            String packageName = context.getPackageName();
                            if (TextUtils.isEmpty(currentProcessName) || TextUtils.isEmpty(packageName) || !currentProcessName.equals(packageName)) {
                                return;
                            }
                            try {
                                C11938d.m65439b(context);
                            } catch (Throwable th2) {
                                ULog.m65600e(UMModuleRegister.INNER, "e is " + th2);
                            }
                        } catch (Throwable th3) {
                            UMCrashManager.reportCrash(context, th3);
                        }
                    }
                }).start();
                isInternal = true;
            } catch (Throwable th2) {
                ULog.m65600e(UMModuleRegister.INNER, "e is " + th2.getMessage());
                UMCrashManager.reportCrash(context, th2);
            }
        }
    }
}
