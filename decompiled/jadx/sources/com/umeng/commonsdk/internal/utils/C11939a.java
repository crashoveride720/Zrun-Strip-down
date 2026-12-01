package com.umeng.commonsdk.internal.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C11994b;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.utils.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11939a {

    /* JADX INFO: renamed from: com.umeng.commonsdk.internal.utils.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f68149a;

        /* JADX INFO: renamed from: b */
        public String f68150b;
    }

    /* JADX INFO: renamed from: a */
    public static long m65451a(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            PackageInfo packageInfoM65919a = C11994b.m65918a().m65919a(context, str, 64);
            if (packageInfoM65919a != null) {
                return packageInfoM65919a.firstInstallTime;
            }
            return 0L;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
            ULog.m65597e("getAppFirstInstallTime" + th2.getMessage());
            return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m65453b(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            PackageInfo packageInfoM65919a = C11994b.m65918a().m65919a(context, str, 64);
            if (packageInfoM65919a != null) {
                return packageInfoM65919a.lastUpdateTime;
            }
            return 0L;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
            ULog.m65597e("getAppLastUpdateTime:" + th2.getMessage());
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m65458c(Context context, String str) {
        try {
            return context.getPackageManager().getInstallerPackageName(str);
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            ULog.m65597e("getAppInstaller:" + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m65461d() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String string = declaredMethod.invoke(null, "net.hostname").toString();
            return (string == null || string.equalsIgnoreCase("")) ? string : HelperUtils.getUmengMD5(string);
        } catch (Exception e10) {
            ULog.m65597e("getHostName:" + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m65463e(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                return (String) applicationInfo.loadLabel(context.getPackageManager());
            }
            return null;
        } catch (Exception e10) {
            ULog.m65597e("getLabel:" + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static List<a> m65464f(Context context) {
        String[] list;
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(Environment.getExternalStorageDirectory() + "/Android/data/");
            if (file.isDirectory() && (list = file.list()) != null && list.length > 0) {
                for (String str : list) {
                    if (str != null && !str.startsWith(".")) {
                        a aVar = new a();
                        aVar.f68149a = str;
                        aVar.f68150b = m65463e(context, str);
                        arrayList.add(aVar);
                    }
                }
            }
            return arrayList;
        } catch (Exception e10) {
            ULog.m65597e("getAppList:" + e10.getMessage());
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: g */
    public static ActivityManager.MemoryInfo m65465g(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* JADX INFO: renamed from: h */
    public static String m65466h(Context context) {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static String m65467i(Context context) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m65456c(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE));
    }

    /* JADX INFO: renamed from: c */
    public static long m65457c() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65452a() {
        return C11946h.m65481a();
    }

    /* JADX INFO: renamed from: b */
    public static void m65455b(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public static float m65450a(Context context) {
        if (context == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        Configuration configuration = new Configuration();
        try {
            configuration.updateFrom(context.getResources().getConfiguration());
            return configuration.fontScale;
        } catch (Exception e10) {
            ULog.m65597e("getFontSize:" + e10.getMessage());
            return LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m65454b() {
        return new SimpleDateFormat().format(new Date());
    }

    /* JADX INFO: renamed from: e */
    public static DisplayMetrics m65462e(Context context) {
        if (context == null) {
            return null;
        }
        return context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: d */
    public static int m65459d(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE));
    }

    /* JADX INFO: renamed from: d */
    public static int m65460d(Context context, String str) {
        ApplicationInfo applicationInfo;
        if (context == null) {
            return 0;
        }
        try {
            PackageInfo packageInfoM65919a = C11994b.m65918a().m65919a(context, str, 64);
            if (packageInfoM65919a == null || (applicationInfo = packageInfoM65919a.applicationInfo) == null) {
                return 0;
            }
            return applicationInfo.uid;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
            ULog.m65597e("getAppUid:" + th2.getMessage());
            return 0;
        }
    }
}
