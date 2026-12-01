package com.google.android.gms.internal.ads;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rk */
/* JADX INFO: loaded from: classes4.dex */
public final class C9418rk {

    /* JADX INFO: renamed from: a */
    public static final String f55660a = "Volley";

    /* JADX INFO: renamed from: b */
    public static final boolean f55661b = Log.isLoggable("Volley", 2);

    /* JADX INFO: renamed from: c */
    public static final String f55662c = C9418rk.class.getName();

    /* JADX INFO: renamed from: a */
    public static void m55136a(String str, Object... objArr) {
        if (f55661b) {
            Log.v(f55660a, m55140e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m55137b(String str, Object... objArr) {
        Log.d(f55660a, m55140e(str, objArr));
    }

    /* JADX INFO: renamed from: c */
    public static void m55138c(String str, Object... objArr) {
        Log.e(f55660a, m55140e(str, objArr));
    }

    /* JADX INFO: renamed from: d */
    public static void m55139d(Throwable th2, String str, Object... objArr) {
        Log.e(f55660a, m55140e(str, objArr), th2);
    }

    /* JADX INFO: renamed from: e */
    public static String m55140e(String str, Object... objArr) {
        String string;
        String str2 = String.format(Locale.US, str, objArr);
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i10 = 2; i10 < stackTrace.length; i10++) {
            if (!stackTrace[i10].getClassName().equals(f55662c)) {
                String className = stackTrace[i10].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1);
                String methodName = stackTrace[i10].getMethodName();
                StringBuilder sb2 = new StringBuilder(strSubstring2.length() + 1 + String.valueOf(methodName).length());
                sb2.append(strSubstring2);
                sb2.append(".");
                sb2.append(methodName);
                string = sb2.toString();
                return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), string, str2);
            }
        }
        string = "<unknown>";
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), string, str2);
    }
}
