package com.p259uc.crashsdk;

import android.os.Looper;
import android.os.Process;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11735f;
import com.p259uc.crashsdk.p260a.C11736g;
import com.p259uc.crashsdk.p260a.RunnableC11734e;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class JNIBridge {
    private static int addCachedInfo(String str, String str2) {
        return C11729a.m63945b(str, str2);
    }

    private static int addDumpFile(String str, String str2, boolean z10, boolean z11, int i10, boolean z12) {
        return C11729a.m63932a(str, str2, z10, z11, i10, z12);
    }

    private static void addHeaderInfo(String str, String str2) {
        C11729a.m63941a(str, str2);
    }

    public static long cmd(int i10) {
        return nativeCmd(i10, 0L, null, null);
    }

    private static int createCachedInfo(String str, int i10, int i11) {
        return C11729a.m63930a(str, i10, i11);
    }

    private static boolean generateCustomLog(String str, String str2, long j10, String str3, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return C11742e.m64234a(stringBuffer, str2, j10, C11729a.m63951c(str3), C11729a.m63951c(str4), C11729a.m63951c(str5), str6);
    }

    public static String getCallbackInfo(String str, boolean z10) {
        return C11729a.m63935a(str, z10);
    }

    private static String getDatasForClientJavaLog(int i10, String str) {
        boolean zEquals = "$all$".equals(str);
        if (i10 == 1) {
            return zEquals ? C11729a.m63956h() : C11729a.m63934a(str);
        }
        if (i10 == 2) {
            return zEquals ? C11729a.m63958j() : C11729a.m63935a(str, true);
        }
        if (i10 == 3) {
            return zEquals ? C11729a.m63960l() : C11729a.m63947b(str);
        }
        if (i10 == 4) {
            return C11742e.m64263d(str) ? "1" : "0";
        }
        return null;
    }

    private static String getJavaStackTrace(Thread thread, int i10) {
        if (i10 != 0 && i10 == Process.myPid()) {
            thread = Looper.getMainLooper().getThread();
        }
        if (thread != null) {
            return C11742e.m64215a(thread.getStackTrace(), "getJavaStackTrace").toString();
        }
        return null;
    }

    public static native boolean nativeAddCachedInfo(String str, String str2);

    public static native int nativeAddCallbackInfo(String str, int i10, long j10, int i11);

    public static native int nativeAddDumpFile(String str, String str2, boolean z10, boolean z11, int i10, boolean z12);

    public static native void nativeAddHeaderInfo(String str, String str2);

    public static native boolean nativeChangeState(String str, String str2, boolean z10);

    public static native void nativeClientCloseConnection(long j10);

    public static native long nativeClientCreateConnection(String str, String str2, String str3, int i10);

    public static native int nativeClientWriteData(long j10, String str);

    public static native void nativeCloseFile(int i10);

    public static native long nativeCmd(int i10, long j10, String str, Object[] objArr);

    public static native void nativeCrash(int i10, int i11);

    public static native int nativeCreateCachedInfo(String str, int i10, int i11);

    public static native String nativeDumpThreads(String str, long j10);

    public static native int nativeGenerateUnexpLog(long j10, int i10);

    public static native String nativeGet(int i10, long j10, String str);

    public static native String nativeGetCallbackInfo(String str, long j10, int i10, boolean z10);

    public static native boolean nativeIsCrashing();

    public static native boolean nativeLockFile(int i10, boolean z10);

    public static native int nativeLog(int i10, String str, String str2);

    public static native int nativeOpenFile(String str);

    public static native long nativeSet(int i10, long j10, String str, Object[] objArr);

    public static native void nativeSetForeground(boolean z10);

    private static void onCrashLogGenerated(String str, String str2, String str3, boolean z10) {
        boolean zEquals = C11742e.m64280h().equals(str2);
        boolean zEquals2 = "jni".equals(str3);
        if (!C11742e.m64185F()) {
            if (zEquals && zEquals2) {
                try {
                    C11743f.m64346c(true);
                } catch (Throwable th2) {
                    C11736g.m64018a(th2);
                }
            }
            str = C11742e.m64211a(str);
        }
        C11741d.m64174a(str, str2, str3);
        if (C11742e.m64185F()) {
            return;
        }
        if (z10 || (!zEquals && C11744g.m64414t())) {
            C11742e.m64235a(false, false);
        } else if (zEquals) {
            C11742e.m64249b(zEquals2);
        }
    }

    private static void onCrashRestarting() {
        C11741d.m64175a(false);
        C11739b.m64108N();
    }

    private static void onKillProcess(String str, int i10, int i11) {
        String str2 = "onKillProcess. SIG: " + i11;
        if (C11742e.m64228a()) {
            C11730a.m63969b("crashsdk", str2);
        } else {
            C11730a.m63966a("crashsdk", str2);
        }
        StringBuilder sbM64272f = C11742e.m64272f("onKillProcess");
        Locale locale = Locale.US;
        sbM64272f.insert(0, String.format(locale, "State in disk: '%s'\n", C11739b.m64157p()));
        sbM64272f.insert(0, String.format(locale, "SIG: %d, fg: %s, exiting: %s, main process: %s, time: %s\n", Integer.valueOf(i11), Boolean.valueOf(C11739b.m64096B()), Boolean.valueOf(C11739b.m64162u()), Boolean.valueOf(C11739b.m64100F()), C11742e.m64292n()));
        sbM64272f.insert(0, String.format(locale, "Kill PID: %d (%s) by pid: %d (%s) tid: %d (%s)\n", Integer.valueOf(i10), C11742e.m64209a(i10), Integer.valueOf(Process.myPid()), C11742e.m64209a(Process.myPid()), Integer.valueOf(Process.myTid()), Thread.currentThread().getName()));
        String string = sbM64272f.toString();
        if (C11742e.m64228a()) {
            C11730a.m63969b("crashsdk", string);
        } else {
            C11730a.m63966a("crashsdk", string);
        }
        if (C11739b.m64106L()) {
            return;
        }
        C11736g.m64022a(new File(str), string.getBytes());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static String onNativeEvent(int i10, long j10, Object[] objArr) {
        switch (i10) {
            case 1:
                return String.valueOf(Runtime.getRuntime().maxMemory());
            case 2:
                return C11742e.m64259d();
            case 3:
                if (objArr != null && objArr.length == 2) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        Object obj2 = objArr[1];
                        if (obj2 instanceof String) {
                            return C11742e.m64212a((String) obj, (String) obj2);
                        }
                    }
                }
                return null;
            case 4:
                return C11742e.m64275g();
            case 5:
                C11729a.m63944a(true);
                return null;
            case 6:
                return C11736g.m64032d();
            case 7:
                C11735f.m64005a(2, new RunnableC11734e(102), 8000L);
                C11742e.m64300r();
                return null;
            default:
                return null;
        }
    }

    private static int onPreClientCustomLog(String str, String str2, boolean z10) {
        C11744g.m64383a();
        C11742e.m64227a(false);
        if (C11742e.m64233a(str, str2, z10)) {
            return 0;
        }
        C11742e.m64248b(str, str2, z10);
        return 1;
    }

    private static int registerCurrentThread(String str, int i10) {
        return C11729a.m63929a(i10, str);
    }

    private static int registerInfoCallback(String str, int i10, long j10, int i11) {
        return C11729a.m63931a(str, i10, null, j10, i11);
    }

    public static long set(int i10, boolean z10) {
        return nativeSet(i10, z10 ? 1L : 0L, null, null);
    }

    public static long cmd(int i10, String str) {
        return nativeCmd(i10, 0L, str, null);
    }

    public static long set(int i10, long j10) {
        return nativeSet(i10, j10, null, null);
    }

    public static long set(int i10, String str) {
        return nativeSet(i10, 0L, str, null);
    }
}
