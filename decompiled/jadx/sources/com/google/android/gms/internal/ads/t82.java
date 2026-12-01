package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes4.dex */
public final class t82 {

    /* JADX INFO: renamed from: a */
    public static final Object f56895a = new Object();

    /* JADX INFO: renamed from: a */
    public static void m56033a(String str, String str2) {
        synchronized (f56895a) {
            Log.d(str, m56039g(str2, null));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m56034b(String str, String str2) {
        synchronized (f56895a) {
            Log.i(str, m56039g(str2, null));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m56035c(String str, String str2) {
        synchronized (f56895a) {
            Log.w(str, m56039g(str2, null));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m56036d(String str, String str2, Throwable th2) {
        synchronized (f56895a) {
            Log.w(str, m56039g(str2, th2));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m56037e(String str, String str2) {
        synchronized (f56895a) {
            Log.e(str, m56039g(str2, null));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m56038f(String str, String str2, Throwable th2) {
        synchronized (f56895a) {
            Log.e(str, m56039g(str2, th2));
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m56039g(String str, Throwable th2) {
        String strReplace;
        if (th2 != null) {
            synchronized (f56895a) {
                Throwable cause = th2;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th2).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        String strReplace2 = strReplace.replace("\n", "\n  ");
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(strReplace2).length() + 1);
        sb2.append(str);
        sb2.append("\n  ");
        sb2.append(strReplace2);
        sb2.append("\n");
        return sb2.toString();
    }
}
