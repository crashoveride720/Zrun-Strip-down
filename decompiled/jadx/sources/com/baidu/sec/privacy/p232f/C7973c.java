package com.baidu.sec.privacy.p232f;

import android.app.ActivityManager;
import android.content.Context;
import android.os.PowerManager;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.sec.privacy.f.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7973c {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f38474a = false;

    /* JADX INFO: renamed from: b */
    public static volatile boolean f38475b = false;

    /* JADX INFO: renamed from: c */
    public static long f38476c = 0;

    /* JADX INFO: renamed from: d */
    public static boolean f38477d = false;

    /* JADX INFO: renamed from: a */
    public static boolean m42771a(Context context) {
        String[] strArr;
        try {
            if (f38474a) {
                return f38475b;
            }
            if (context == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.importanceReasonCode == 0 && (strArr = runningAppProcessInfo.pkgList) != null && strArr.length != 0 && Arrays.asList(strArr).contains(context.getPackageName())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            m42769a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42772b(Context context) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        try {
            if (!C7975e.m42808a(context, new String[]{"android.permission.GET_TASKS"})) {
                return true;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager.getRunningTasks(1) == null || (runningTaskInfo = activityManager.getRunningTasks(1).get(0)) == null) {
                return false;
            }
            return context.getPackageName().equals(runningTaskInfo.topActivity.getPackageName());
        } catch (Throwable th2) {
            m42769a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m42773c(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isScreenOn();
        } catch (Throwable th2) {
            m42769a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m42774d(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - f38476c < 1000) {
                return f38477d;
            }
            f38477d = m42773c(context) && m42771a(context);
            f38476c = jCurrentTimeMillis;
            return f38477d;
        } catch (Throwable th2) {
            m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42769a(Throwable th2) {
    }

    /* JADX INFO: renamed from: a */
    public static void m42770a(boolean z10) {
        f38474a = true;
        f38475b = z10;
    }
}
