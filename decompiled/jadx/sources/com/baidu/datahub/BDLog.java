package com.baidu.datahub;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class BDLog {
    public static boolean LOG_ENABLE = false;

    /* JADX INFO: renamed from: d */
    public static final void m15578d(String str, String str2) throws Throwable {
        if (LOG_ENABLE) {
            Log.d(str + "-" + getMethodName() + "-" + getLineInfo(), str2);
            LogFile.m15584d(str, str2);
        }
    }

    public static final void dforce(String str, String str2) throws Throwable {
        String str3 = str + "-" + getMethodName() + "-" + getLineInfo();
        Log.d(str3, str2);
        LogFile.m15584d(str3, str2);
    }

    /* JADX INFO: renamed from: e */
    public static final void m15580e(String str, String str2) throws Throwable {
        if (LOG_ENABLE) {
            String str3 = str + "-" + getMethodName() + "-" + getLineInfo();
            Log.e(str3, str2);
            LogFile.m15585e(str3, str2);
        }
    }

    private static String getFileName() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }

    private static String getLineInfo() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + ": Line " + stackTraceElement.getLineNumber();
    }

    private static String getMethodName() {
        return new Throwable().getStackTrace()[2].getMethodName();
    }

    private static String getShortTraceInfo() {
        StringBuffer stringBuffer = new StringBuffer("[method: ");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stringBuffer.append(stackTrace[2].getMethodName());
        stringBuffer.append("; line: ");
        stringBuffer.append(stackTrace[2].getLineNumber());
        stringBuffer.append("; class: ");
        stringBuffer.append(stackTrace[2].getFileName());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    private static String getTraceInfo() {
        StringBuffer stringBuffer = new StringBuffer("method: ");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stringBuffer.append(stackTrace[2].getMethodName());
        stringBuffer.append("; line: ");
        stringBuffer.append(stackTrace[2].getLineNumber());
        stringBuffer.append("; class: ");
        stringBuffer.append(stackTrace[2].getClassName());
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: i */
    public static final void m15582i(String str, String str2) throws Throwable {
        if (LOG_ENABLE) {
            String str3 = str + "-" + getMethodName() + "-" + getLineInfo();
            Log.i(str3, str2);
            LogFile.m15586i(str3, str2);
        }
    }

    public static void setLogEnable(boolean z10) {
        LOG_ENABLE = z10;
    }

    public static final void dforce(String str, String str2, Throwable th2) throws Throwable {
        String str3 = str + "-" + getMethodName() + "-" + getLineInfo();
        Log.d(str3, str2, th2);
        LogFile.m15584d(str3, str2);
    }

    /* JADX INFO: renamed from: d */
    public static final void m15579d(String str, String str2, Throwable th2) throws Throwable {
        if (LOG_ENABLE) {
            String str3 = str + "-" + getMethodName() + "-" + getLineInfo();
            Log.d(str3, str2, th2);
            LogFile.m15584d(str3, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m15581e(String str, String str2, Throwable th2) throws Throwable {
        if (LOG_ENABLE) {
            String str3 = str + "-" + getMethodName() + "-" + getLineInfo();
            Log.e(str3, str2, th2);
            LogFile.m15585e(str3, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m15583i(String str, String str2, Throwable th2) throws Throwable {
        if (LOG_ENABLE) {
            String str3 = str + "-" + getMethodName() + "-" + getLineInfo();
            Log.i(str3, str2, th2);
            LogFile.m15586i(str3, str2);
        }
    }
}
