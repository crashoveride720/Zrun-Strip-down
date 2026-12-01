package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11875l;
import com.umeng.common.C11907b;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;
    public static boolean CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    public static boolean CLEAR_EKV_BL = false;
    public static boolean CLEAR_EKV_WL = false;
    public static final String DEBUG_KEY = "debugkey";
    public static final String DEBUG_MODE_PERIOD = "sendaging";
    public static String GPU_RENDERER = "";
    public static String GPU_VENDER = "";
    public static final String RTD_PERIOD = "period";
    public static final String RTD_START_TIME = "startTime";

    /* JADX INFO: renamed from: a */
    static double[] f66695a = null;

    /* JADX INFO: renamed from: b */
    private static String f66696b = null;

    /* JADX INFO: renamed from: c */
    private static String f66697c = null;

    /* JADX INFO: renamed from: d */
    private static String f66698d = null;

    /* JADX INFO: renamed from: e */
    private static int f66699e = 0;
    public static boolean enable = true;
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType;
    public static String mWrapperVersion;
    public static final String RTD_SP_FILE = C11791bd.m64668b().m64671b(C11791bd.f66923A);

    /* JADX INFO: renamed from: f */
    private static Object f66700f = new Object();

    /* JADX INFO: renamed from: g */
    private static boolean f66701g = false;

    /* JADX INFO: renamed from: h */
    private static String f66702h = "";

    /* JADX INFO: renamed from: a */
    public static void m64422a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.m65373aq(C11875l.f67561A, 0, "\\|");
        } else {
            f66698d = str;
            C11907b.m65327a(context).m65333a(f66698d);
        }
    }

    public static String getAppkey(Context context) {
        return UMUtils.getAppkey(context);
    }

    public static String getChannel(Context context) {
        return UMUtils.getChannel(context);
    }

    public static String getGameSdkVersion(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.analytics.game.GameSdkVersion");
            return (String) cls.getDeclaredField("SDK_VERSION").get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static double[] getLocation() {
        return f66695a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f66700f) {
            str = f66702h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f66698d)) {
            f66698d = C11907b.m65327a(context).m65337c();
        }
        return f66698d;
    }

    public static int getVerticalType(Context context) {
        if (f66699e == 0) {
            f66699e = C11907b.m65327a(context).m65338d();
        }
        return f66699e;
    }

    public static boolean isRealTimeDebugMode() {
        boolean z10;
        synchronized (f66700f) {
            z10 = f66701g;
        }
        return z10;
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f66700f) {
            f66701g = false;
            f66702h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f66700f) {
            try {
                f66701g = true;
                if (map != null && map.containsKey("debugkey")) {
                    f66702h = map.get("debugkey");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64423a(String str) {
        f66697c = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m64421a(Context context, int i10) {
        f66699e = i10;
        C11907b.m65327a(context).m65332a(f66699e);
    }
}
