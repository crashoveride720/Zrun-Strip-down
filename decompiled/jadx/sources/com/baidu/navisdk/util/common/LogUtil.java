package com.baidu.navisdk.util.common;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class LogUtil {
    public static final boolean DEBUG = false;
    private static final String DEFAULT_TAG = "BaiduNavi";
    public static boolean LOGGABLE = false;
    public static boolean LOGWRITE = false;
    public static boolean OUT_LOGGABLE = false;
    private static final String TAG = "LogUtil";

    public static void autoCheck(String str, String str2) {
        m37974e(TAG, "autoCheck--");
        if (LOGGABLE) {
            String str3 = "[auto_check]BN_AND[" + str + "]BN_AND" + str2;
            Log.e(SDKDebugFileUtil.AUTO_CHECK_LOG, str3);
            SDKDebugFileUtil.get(SDKDebugFileUtil.AUTO_CHECK_LOG).asyncAdd(str3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m37973d(String str, String str2) {
    }

    /* JADX INFO: renamed from: e */
    public static void m37974e(String str, String str2) {
        if (LOGWRITE) {
            SDKDebugFileUtil.getInstance().addCoreLog("ALL: ", makeLogDetailInfoString(str, str2, getValidStackTrace()));
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(str, str2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m37975f(String str, String str2) {
        if (LOGGABLE) {
            String strMakeLogDetailInfoString = makeLogDetailInfoString(str, str2, getValidStackTrace());
            Log.e(DEFAULT_TAG, strMakeLogDetailInfoString);
            SDKDebugFileUtil.get(SDKDebugFileUtil.FIX_ALL_LOG).asyncAdd(strMakeLogDetailInfoString);
            SDKDebugFileUtil.get(SDKDebugFileUtil.FIX_ALL_LOG).asyncAdd(getCallStack());
        }
    }

    public static String getCallStack(String str) {
        if (str == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace != null) {
            for (int i10 = 0; i10 < stackTrace.length; i10++) {
                if (stackTrace[i10].getClassName() != null && stackTrace[i10].getClassName().contains(str)) {
                    stringBuffer.append("at " + stackTrace[i10].getClassName() + "." + stackTrace[i10].getMethodName() + "(" + stackTrace[i10].getFileName() + SystemInfoUtil.COLON + stackTrace[i10].getLineNumber() + ")\n");
                }
            }
        }
        return stringBuffer.toString();
    }

    private static StackTraceElement getValidStackTrace() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        StackTraceElement stackTraceElement = null;
        if (stackTrace != null) {
            for (int i10 = 1; i10 < stackTrace.length; i10++) {
                StackTraceElement stackTraceElement2 = stackTrace[i10];
                if (stackTraceElement2.getFileName() == null || !(stackTraceElement2.getFileName().contains(TAG) || stackTraceElement2.getFileName().contains("NavLogUtils.java"))) {
                    stackTraceElement = stackTraceElement2;
                    break;
                }
            }
            if (stackTraceElement == null) {
                return stackTrace[0];
            }
        }
        return stackTraceElement;
    }

    private static String makeLogDetailInfoString(String str, String str2, StackTraceElement stackTraceElement) {
        return "[" + str + "]-" + stackTraceElement.getFileName() + "(" + stackTraceElement.getLineNumber() + "): " + str2;
    }

    public static void out(String str, String str2) {
        if (OUT_LOGGABLE) {
            String strMakeLogDetailInfoString = makeLogDetailInfoString(str, str2, getValidStackTrace());
            Log.e(DEFAULT_TAG, strMakeLogDetailInfoString);
            SDKDebugFileUtil.get(SDKDebugFileUtil.NORMAL_ALL_LOG).asyncAdd(strMakeLogDetailInfoString);
        }
    }

    public static void outPrintCallStack() {
        outPrintExceptionStack(TextUtils.isEmpty("message") ? new Throwable() : new Throwable("message"));
    }

    private static void outPrintExceptionStack(Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        StringBuilder sb2 = new StringBuilder();
        if (stackTrace != null) {
            sb2.append("printCallStack --> ");
            sb2.append(th2.getMessage());
            sb2.append("\n----------start----------\n");
            for (int i10 = 0; i10 < stackTrace.length; i10++) {
                sb2.append("        at ");
                sb2.append(stackTrace[i10].getClassName());
                sb2.append(".");
                sb2.append(stackTrace[i10].getMethodName());
                sb2.append("(");
                sb2.append(stackTrace[i10].getFileName());
                sb2.append(SystemInfoUtil.COLON);
                sb2.append(stackTrace[i10].getLineNumber());
                sb2.append(")\n");
            }
            sb2.append("----------end-----------");
        }
        out("printCallStack", sb2.toString());
    }

    public static void printCallStack(String str) {
        printExceptionStack(TextUtils.isEmpty(str) ? new Throwable() : new Throwable(str));
    }

    public static void printException(String str, Throwable th2) {
        m37974e("printException", "start exception");
        m37974e(str, th2.toString());
        printExceptionStack(th2);
    }

    public static void printExceptionStack(Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        StringBuilder sb2 = new StringBuilder();
        if (stackTrace != null) {
            sb2.append("printCallStack --> ");
            sb2.append(th2.getMessage());
            sb2.append("\n----------start----------\n");
            for (int i10 = 0; i10 < stackTrace.length; i10++) {
                sb2.append("        at ");
                sb2.append(stackTrace[i10].getClassName());
                sb2.append(".");
                sb2.append(stackTrace[i10].getMethodName());
                sb2.append("(");
                sb2.append(stackTrace[i10].getFileName());
                sb2.append(SystemInfoUtil.COLON);
                sb2.append(stackTrace[i10].getLineNumber());
                sb2.append(")\n");
            }
            sb2.append("----------end-----------");
        }
        m37974e("printCallStack", sb2.toString());
    }

    public static <T> void printList(String str, String str2, String str3, Collection<T> collection) {
        if (LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("\n----------------------------------------------------------------------------");
            sb2.append(str2);
            sb2.append("----------------------------------------------------------------------------\n");
            if (collection == null) {
                sb2.append(str3);
                sb2.append(" is null!!!\n----------------------------------------------------------------------------");
                sb2.append(str2);
                sb2.append("----------------------------------------------------------------------------\n");
                m37974e(str, sb2.toString());
                return;
            }
            if (collection.isEmpty()) {
                sb2.append(str3);
                sb2.append(" is empty!!!\n----------------------------------------------------------------------------");
                sb2.append(str2);
                sb2.append("----------------------------------------------------------------------------\n");
                m37974e(str, sb2.toString());
                return;
            }
            sb2.append(str3);
            sb2.append(" size is ");
            sb2.append(collection.size());
            sb2.append("\n");
            sb2.append(str3);
            sb2.append(" is ⬇⬇⬇⬇⬇⬇⬇⬇⬇\n");
            int i10 = 0;
            for (T t10 : collection) {
                sb2.append("        --> ");
                sb2.append(str3);
                sb2.append(": 第");
                sb2.append(i10);
                sb2.append("个: ");
                sb2.append(t10);
                sb2.append("\n");
                i10++;
            }
            sb2.append("\n----------------------------------------------------------------------------end----------------------------------------------------------------------------\n");
            m37974e(str, sb2.toString());
        }
    }

    public static void printViewList(String str, String str2, String str3, ArrayList<View> arrayList) {
        if (LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("\n----------------------------------------------------------------------------");
            sb2.append(str2);
            sb2.append("----------------------------------------------------------------------------\n");
            if (arrayList == null) {
                sb2.append(str3);
                sb2.append(" is null!!!\n----------------------------------------------------------------------------");
                sb2.append(str2);
                sb2.append("----------------------------------------------------------------------------\n");
                m37974e(str, sb2.toString());
                return;
            }
            if (arrayList.isEmpty()) {
                sb2.append(str3);
                sb2.append(" is empty!!!\n----------------------------------------------------------------------------");
                sb2.append(str2);
                sb2.append("----------------------------------------------------------------------------\n");
                m37974e(str, sb2.toString());
                return;
            }
            sb2.append(str3);
            sb2.append(" size is ");
            sb2.append(arrayList.size());
            sb2.append("\n");
            sb2.append(str3);
            sb2.append(" is ⬇⬇⬇⬇⬇⬇⬇⬇⬇\n");
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                sb2.append("        --> ");
                sb2.append(str3);
                sb2.append(": 第");
                sb2.append(i10);
                sb2.append("个: ");
                sb2.append(arrayList.get(i10));
                sb2.append(", tag: ");
                sb2.append(arrayList.get(i10) == null ? "null" : arrayList.get(i10).getTag());
                sb2.append("\n");
            }
            sb2.append("\n----------------------------------------------------------------------------end----------------------------------------------------------------------------\n");
            m37974e(str, sb2.toString());
        }
    }

    public static void setLoggable(boolean z10) {
        LOGGABLE = z10;
    }

    public static void printCallStack() {
        printCallStack("");
    }

    public static String getCallStack() {
        StringBuffer stringBuffer = new StringBuffer();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace != null) {
            for (int i10 = 0; i10 < stackTrace.length; i10++) {
                stringBuffer.append("at " + stackTrace[i10].getClassName() + "." + stackTrace[i10].getMethodName() + "(" + stackTrace[i10].getFileName() + SystemInfoUtil.COLON + stackTrace[i10].getLineNumber() + ")\n");
            }
        }
        return stringBuffer.toString();
    }
}
