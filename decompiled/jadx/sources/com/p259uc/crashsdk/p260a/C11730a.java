package com.p259uc.crashsdk.p260a;

import android.util.Log;
import com.p259uc.crashsdk.C11739b;
import com.p259uc.crashsdk.C11744g;
import com.p259uc.crashsdk.JNIBridge;

/* JADX INFO: renamed from: com.uc.crashsdk.a.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C11730a {
    /* JADX INFO: renamed from: a */
    public static void m63967a(String str, String str2, Throwable th2) {
        if (C11744g.m64369P()) {
            if (th2 == null) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, th2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m63969b(String str, String str2) {
        if (C11739b.f66572d) {
            JNIBridge.nativeLog(4, str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m63970c(String str, String str2) {
        if (C11739b.f66572d) {
            JNIBridge.nativeLog(5, str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m63971d(String str, String str2) {
        if (C11739b.f66572d) {
            JNIBridge.nativeLog(6, str, str2);
        } else {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m63968b(String str) {
        if (C11744g.m64369P()) {
            Log.w("crashsdk", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63966a(String str, String str2) {
        if (C11744g.m64369P()) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63965a(String str) {
        if (C11744g.m64369P()) {
            Log.d("crashsdk", str);
        }
    }
}
