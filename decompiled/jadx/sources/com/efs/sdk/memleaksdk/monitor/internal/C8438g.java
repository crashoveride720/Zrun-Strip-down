package com.efs.sdk.memleaksdk.monitor.internal;

import android.util.Log;
import com.efs.sdk.memleaksdk.MemLeakManager;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.g */
/* JADX INFO: loaded from: classes3.dex */
public class C8438g {
    /* JADX INFO: renamed from: a */
    public static void m44641a(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m44643b(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m44645c(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m44646d(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44642a(String str, String str2, Throwable th2) {
        if (MemLeakManager.isDebug) {
            Log.w(str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m44644b(String str, String str2, Throwable th2) {
        if (MemLeakManager.isDebug) {
            Log.e(str, str2, th2);
        }
    }
}
