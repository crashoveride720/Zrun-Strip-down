package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* JADX INFO: loaded from: classes3.dex */
public class Log {
    /* JADX INFO: renamed from: d */
    public static void m44022d(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.d(str, str2);
            } else {
                android.util.Log.d(str, str2, th2);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m44026e(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.e(str, str2);
            } else {
                android.util.Log.e(str, str2, th2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m44030i(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.i(str, str2);
            } else {
                android.util.Log.i(str, str2, th2);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m44034v(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.v(str, str2);
            } else {
                android.util.Log.v(str, str2, th2);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m44038w(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.w(str, str2);
            } else {
                android.util.Log.w(str, str2, th2);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m44021d(String str, String str2) {
        m44022d(str, str2, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m44025e(String str, String str2) {
        m44026e(str, str2, null);
    }

    /* JADX INFO: renamed from: i */
    public static void m44029i(String str, String str2) {
        m44030i(str, str2, null);
    }

    /* JADX INFO: renamed from: v */
    public static void m44033v(String str, String str2) {
        m44034v(str, str2, null);
    }

    /* JADX INFO: renamed from: w */
    public static void m44037w(String str, String str2) {
        m44038w(str, str2, null);
    }

    /* JADX INFO: renamed from: d */
    public static void m44023d(String str, Throwable th2) {
        m44022d("efs.base", str, th2);
    }

    /* JADX INFO: renamed from: e */
    public static void m44027e(String str, Throwable th2) {
        m44026e("efs.base", str, th2);
    }

    /* JADX INFO: renamed from: i */
    public static void m44031i(String str, Throwable th2) {
        m44030i("efs.base", str, th2);
    }

    /* JADX INFO: renamed from: v */
    public static void m44035v(String str, Throwable th2) {
        m44034v("efs.base", str, th2);
    }

    /* JADX INFO: renamed from: w */
    public static void m44039w(String str, Throwable th2) {
        m44038w("efs.base", str, th2);
    }

    /* JADX INFO: renamed from: d */
    public static void m44020d(String str) {
        m44022d("efs.base", str, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m44024e(String str) {
        m44026e("efs.base", str, null);
    }

    /* JADX INFO: renamed from: i */
    public static void m44028i(String str) {
        m44030i("efs.base", str, null);
    }

    /* JADX INFO: renamed from: v */
    public static void m44032v(String str) {
        m44034v("efs.base", str, null);
    }

    /* JADX INFO: renamed from: w */
    public static void m44036w(String str) {
        m44038w("efs.base", str, null);
    }
}
