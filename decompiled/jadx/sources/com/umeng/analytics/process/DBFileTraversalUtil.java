package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class DBFileTraversalUtil {

    /* JADX INFO: renamed from: a */
    private static ExecutorService f67766a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b */
    private static FileLockUtil f67767b = new FileLockUtil();

    /* JADX INFO: renamed from: com.umeng.analytics.process.DBFileTraversalUtil$a */
    public interface InterfaceC11891a {
        /* JADX INFO: renamed from: a */
        void mo65258a();
    }

    public static void traverseDBFiles(String str, final FileLockCallback fileLockCallback, final InterfaceC11891a interfaceC11891a) {
        final File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            f67766a.execute(new Runnable() { // from class: com.umeng.analytics.process.DBFileTraversalUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        for (File file2 : file.listFiles()) {
                            if (file2.getName().endsWith(InterfaceC11895a.f67789d)) {
                                DBFileTraversalUtil.f67767b.doFileOperateion(file2, fileLockCallback);
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> file: " + file2.getName());
                            }
                        }
                        InterfaceC11891a interfaceC11891a2 = interfaceC11891a;
                        if (interfaceC11891a2 != null) {
                            interfaceC11891a2.mo65258a();
                        }
                    } catch (Throwable unused) {
                    }
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
                }
            });
        }
    }
}
