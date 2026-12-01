package com.baidu.tts.chainofresponsibility.logger;

import android.util.Log;
import com.baidu.tts.C8135y0;
import com.baidu.tts.C8141z0;
import com.baidu.tts.InterfaceC8121w0;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LoggerProxy {

    /* JADX INFO: renamed from: a */
    public static C8135y0 f38574a;
    public static ILoggerUploadCallBack loggerUploadCallBack;

    static {
        if (C8135y0.f39447g == null) {
            synchronized (C8135y0.class) {
                try {
                    if (C8135y0.f39447g == null) {
                        C8135y0.f39447g = new C8135y0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        f38574a = C8135y0.f39447g;
    }

    /* JADX INFO: renamed from: a */
    public static void m42869a(String str, String str2) {
        log(7, str, str2);
    }

    public static void addPrintString(String str) {
        List<String> list;
        C8141z0 c8141z0 = f38574a.f39451d;
        if (c8141z0 == null || (list = c8141z0.f39492a) == null || list.contains(str)) {
            return;
        }
        c8141z0.f39492a.add(str);
    }

    public static void addPrintStrings(List<String> list) {
        List<String> list2;
        C8141z0 c8141z0 = f38574a.f39451d;
        if (c8141z0 == null || (list2 = c8141z0.f39492a) == null) {
            return;
        }
        list2.addAll(list);
    }

    public static void addUnPrintString(String str) {
        List<String> list;
        C8141z0 c8141z0 = f38574a.f39451d;
        if (c8141z0 == null || (list = c8141z0.f39493b) == null || list.contains(str)) {
            return;
        }
        c8141z0.f39493b.add(str);
    }

    public static void clearHandler() {
        List<InterfaceC8121w0> list = f38574a.f39448a;
        if (list != null) {
            list.clear();
        }
    }

    public static void clearSpecifyStrings() {
        C8141z0 c8141z0 = f38574a.f39451d;
        if (c8141z0 != null) {
            List<String> list = c8141z0.f39492a;
            if (list != null) {
                list.clear();
            }
            List<String> list2 = c8141z0.f39493b;
            if (list2 != null) {
                list2.clear();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m42870d(String str, String str2) {
        log(3, str, str2);
        ILoggerUploadCallBack iLoggerUploadCallBack = loggerUploadCallBack;
        if (iLoggerUploadCallBack != null) {
            iLoggerUploadCallBack.loggerUpload(3, str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m42871e(String str, String str2) {
        log(6, str, str2);
        ILoggerUploadCallBack iLoggerUploadCallBack = loggerUploadCallBack;
        if (iLoggerUploadCallBack != null) {
            iLoggerUploadCallBack.loggerUpload(6, str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m42872i(String str, String str2) {
        log(4, str, str2);
        ILoggerUploadCallBack iLoggerUploadCallBack = loggerUploadCallBack;
        if (iLoggerUploadCallBack != null) {
            iLoggerUploadCallBack.loggerUpload(4, str, str2);
        }
    }

    public static boolean isModeRelease() {
        C8135y0.a aVar = f38574a.f39452e;
        return aVar == null || aVar == C8135y0.a.RELEASE;
    }

    public static void log(int i10, String str, String str2) {
        try {
            f38574a.m43051a(i10, str, str2);
        } catch (Exception e10) {
            Log.e("LoggerProxy", "log exception=" + e10.toString());
        }
    }

    public static boolean needPrint(int i10) {
        return f38574a.f39453f || Log.isLoggable("TTSLOG", i10);
    }

    public static void printable(boolean z10) {
        f38574a.f39453f = z10;
        EmbeddedSynthesizerEngine.bdTTSSetNativeLogLevel(6);
    }

    public static void saveNativeLogFile(String str) {
        if (str.isEmpty()) {
            return;
        }
        EmbeddedSynthesizerEngine.bdTTSSetLogFilePath(str);
    }

    public static void setBaseTag(String str) {
        C8141z0 c8141z0 = f38574a.f39451d;
        if (c8141z0 != null) {
            c8141z0.f39494c = str;
        }
    }

    public static void setLoggerListener(ILoggerUploadCallBack iLoggerUploadCallBack) {
        loggerUploadCallBack = iLoggerUploadCallBack;
    }

    public static void setModeDevelop() {
        f38574a.f39452e = C8135y0.a.DEVELOP;
    }

    public static void setModeRelease() {
        f38574a.f39452e = C8135y0.a.RELEASE;
    }

    public static void setNativeLogLevel(int i10) {
        if (i10 >= 7 || i10 <= 0) {
            return;
        }
        EmbeddedSynthesizerEngine.bdTTSSetNativeLogLevel(i10);
    }

    /* JADX INFO: renamed from: v */
    public static void m42873v(String str, String str2) {
        log(2, str, str2);
        ILoggerUploadCallBack iLoggerUploadCallBack = loggerUploadCallBack;
        if (iLoggerUploadCallBack != null) {
            iLoggerUploadCallBack.loggerUpload(2, str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m42874w(String str, String str2) {
        log(5, str, str2);
        ILoggerUploadCallBack iLoggerUploadCallBack = loggerUploadCallBack;
        if (iLoggerUploadCallBack != null) {
            iLoggerUploadCallBack.loggerUpload(5, str, str2);
        }
    }
}
