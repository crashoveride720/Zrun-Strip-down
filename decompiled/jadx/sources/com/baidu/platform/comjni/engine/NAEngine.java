package com.baidu.platform.comjni.engine;

import android.content.Context;
import android.os.Bundle;
import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.longlink.LongLinkClient;
import com.baidu.platform.comjni.NativeComponent;

/* JADX INFO: loaded from: classes3.dex */
public class NAEngine extends NativeComponent {

    /* JADX INFO: renamed from: a */
    private static LongLinkClient f38345a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f38346b = false;

    public NAEngine() {
        create();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42476a(Context context, String str) {
        if (!f38346b) {
            m42470a();
        }
        try {
            return nativeInitEngine(context, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42478b() {
        return nativeStartSocketProc();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m42479c() {
        try {
            LongLinkClient longLinkClient = f38345a;
            if (longLinkClient != null) {
                longLinkClient.unRegister(null);
                f38345a.release();
                f38345a = null;
            }
            return nativeUninitEngine();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getIP(String str) {
        return nativeGetIP(str);
    }

    public static boolean initLongLinkClient() {
        if (f38345a == null) {
            try {
                f38345a = LongLinkClient.create();
            } catch (ComInitException unused) {
            }
        }
        return f38345a != null;
    }

    private native long nativeCreate();

    private static native void nativeEnableMonitor(boolean z10);

    private static native boolean nativeGetFlaxLength(Bundle bundle);

    private static native String nativeGetIP(String str);

    private static native void nativeInitCVLogFilePath(String str);

    private static native int nativeInitClass(Object obj, int i10);

    private static native boolean nativeInitEngine(Object obj, String str);

    private static native void nativeInitMonitor(String str);

    private static native void nativeMonitorAddLog(int i10, String str, String str2);

    private static native void nativeMonitorSetLogPriority(int i10);

    private static native void nativeMonitorSetOutPutType(int i10);

    private native int nativeRelease(long j10);

    private static native void nativeSetHttpsEnable(boolean z10);

    private static native void nativeSetMonitorLogFilter(String[] strArr);

    private static native void nativeSetNewDomainEnable(boolean z10);

    private static native void nativeSetProxyInfo(String str, int i10);

    private static native void nativeStartRunningRequest();

    private static native boolean nativeStartSocketProc();

    private static native boolean nativeStartSocketProcByCache(String str);

    private static native void nativeSyncAppRuntime(String str);

    private static native void nativeUninitCVLogFilePath();

    private static native boolean nativeUninitEngine();

    public static void restartLongLink() {
        LongLinkClient longLinkClient = f38345a;
        if (longLinkClient != null) {
            try {
                longLinkClient.start();
            } catch (Exception unused) {
            }
        }
    }

    public static void startRunningRequest() {
        nativeStartRunningRequest();
    }

    public static void stopLongLink() {
        LongLinkClient longLinkClient = f38345a;
        if (longLinkClient != null) {
            try {
                longLinkClient.stop();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        return nativeRelease(this.mNativePointer);
    }

    /* JADX INFO: renamed from: b */
    public static void m42477b(int i10) {
        nativeMonitorSetOutPutType(i10);
    }

    /* JADX INFO: renamed from: a */
    public static void m42470a() {
        nativeInitClass(new Bundle(), 0);
        f38346b = true;
    }

    /* JADX INFO: renamed from: a */
    public static void m42473a(String str) {
        nativeInitMonitor(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m42474a(boolean z10) {
        nativeEnableMonitor(z10);
        nativeMonitorSetLogPriority(1);
    }

    /* JADX INFO: renamed from: a */
    public static void m42471a(int i10) {
        nativeMonitorSetLogPriority(i10);
    }

    /* JADX INFO: renamed from: a */
    public static void m42475a(String[] strArr) {
        nativeSetMonitorLogFilter(strArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m42472a(int i10, String str, String str2) {
        nativeMonitorAddLog(i10, str, str2);
    }
}
