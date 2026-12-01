package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bf */
/* JADX INFO: loaded from: classes3.dex */
public class C11793bf {

    /* JADX INFO: renamed from: a */
    private static InterfaceC11792be f66955a = null;

    /* JADX INFO: renamed from: b */
    private static String f66956b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f66957c = false;

    /* JADX INFO: renamed from: a */
    public static synchronized String m64674a(Context context) {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getOAID(): oaid开关已关闭。");
            return null;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** real call OpenDeviceId.getOaid()");
        if (context == null) {
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        if (f66955a == null) {
            f66955a = C11795bh.m64686a();
        }
        InterfaceC11792be interfaceC11792be = f66955a;
        if (interfaceC11792be != null) {
            try {
                String strMo64673a = interfaceC11792be.mo64673a(context);
                if (!TextUtils.isEmpty(strMo64673a)) {
                    f66956b = strMo64673a;
                }
                f66957c = true;
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "OpenDeviceId:getOAID() result: " + f66956b);
                return f66956b;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m64675b(Context context) {
        if (UMConfigure.shouldCollectOaid()) {
            return f66957c ? f66956b : m64674a(context);
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getOAIDFromCache(): oaid开关已关闭。");
        return null;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static synchronized String m64676c(Context context) {
        if (UMConfigure.shouldCollectOaid()) {
            return null;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getHonorCompatibleOaid(): oaid开关已关闭。");
        return null;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static synchronized String m64677d(Context context) {
        if (UMConfigure.shouldCollectOaid()) {
            return null;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** OpenDeviceId.getHonorCompatibleOaidFromCache(): oaid开关已关闭。");
        return null;
    }
}
