package com.baidu.lbsapi.auth;

import android.util.Log;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.b */
/* JADX INFO: loaded from: classes2.dex */
class C3613b {

    /* JADX INFO: renamed from: a */
    public static boolean f16513a = false;

    /* JADX INFO: renamed from: b */
    private static String f16514b = "BaiduApiAuth";

    /* JADX INFO: renamed from: a */
    public static String m15621a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }

    /* JADX INFO: renamed from: b */
    public static void m15623b(String str) {
        if (Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.i(f16514b, str);
    }

    /* JADX INFO: renamed from: c */
    public static void m15624c(String str) {
        if (!f16513a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.e(f16514b, m15621a() + ";" + str);
    }

    /* JADX INFO: renamed from: a */
    public static void m15622a(String str) {
        if (!f16513a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.d(f16514b, m15621a() + ";" + str);
    }
}
