package com.baidu.p055ar;

import android.util.Log;

/* JADX INFO: renamed from: com.baidu.ar.kf */
/* JADX INFO: loaded from: classes.dex */
public final class C3264kf {

    /* JADX INFO: renamed from: Df */
    private static int f15554Df = 2;

    /* JADX INFO: renamed from: ae */
    public static void m14457ae(boolean z10) {
        f15554Df = z10 ? 2 : 6;
    }

    /* JADX INFO: renamed from: b */
    public static void m14458b(String str, String str2) {
        if (f15554Df > 6) {
            return;
        }
        Log.e(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m14459c(String str, String str2) {
        if (f15554Df > 3) {
            return;
        }
        Log.d(str, str2);
    }

    /* JADX INFO: renamed from: ci */
    public static void m14460ci(String str) {
        m14465t("ARLOG", m14464hf() + " " + str);
    }

    /* JADX INFO: renamed from: cj */
    public static void m14461cj(String str) {
        m14459c("ARLOG", m14464hf() + " " + str);
    }

    /* JADX INFO: renamed from: ck */
    public static void m14462ck(String str) {
        m14466u("ARLOG", m14464hf() + " " + str);
    }

    /* JADX INFO: renamed from: cl */
    public static void m14463cl(String str) {
        m14458b("ARLOG", m14464hf() + " " + str);
    }

    /* JADX INFO: renamed from: hf */
    public static String m14464hf() {
        StackTraceElement stackTraceElement = new Exception().getStackTrace()[2];
        StringBuffer stringBuffer = new StringBuffer("[");
        stringBuffer.append(stackTraceElement.getFileName());
        stringBuffer.append(" | ");
        stringBuffer.append(stackTraceElement.getLineNumber());
        stringBuffer.append(" | ");
        stringBuffer.append(stackTraceElement.getMethodName());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: t */
    public static void m14465t(String str, String str2) {
        if (f15554Df > 2) {
            return;
        }
        Log.v(str, str2);
    }

    /* JADX INFO: renamed from: u */
    public static void m14466u(String str, String str2) {
        if (f15554Df > 4) {
            return;
        }
        Log.i(str, str2);
    }

    /* JADX INFO: renamed from: v */
    public static void m14467v(String str, String str2) {
        if (f15554Df > 5) {
            return;
        }
        Log.w(str, str2);
    }
}
