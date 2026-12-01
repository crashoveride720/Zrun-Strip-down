package com.umeng.commonsdk.internal.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.utils.k */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"NewApi"})
public class C11949k {

    /* JADX INFO: renamed from: b */
    public static final String f68184b = "_dsk_s";

    /* JADX INFO: renamed from: c */
    public static final String f68185c = "_thm_z";

    /* JADX INFO: renamed from: d */
    public static final String f68186d = "_gdf_r";

    /* JADX INFO: renamed from: a */
    public static final String f68183a = C11791bd.m64668b().m64671b(C11791bd.f66946s);

    /* JADX INFO: renamed from: e */
    private static Object f68187e = new Object();

    /* JADX INFO: renamed from: a */
    public static String m65490a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f68183a, 0);
            if (sharedPreferences == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            synchronized (f68187e) {
                jSONObject.put(f68184b, sharedPreferences.getString(f68184b, ""));
                jSONObject.put(f68185c, sharedPreferences.getString(f68185c, ""));
                jSONObject.put(f68186d, sharedPreferences.getString(f68186d, ""));
            }
            return jSONObject.toString();
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m65494b(Context context, String[] strArr) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f68183a, 0)) == null) {
            return;
        }
        synchronized (f68187e) {
            sharedPreferences.edit().putString(f68184b, strArr[0]).putString(f68185c, strArr[1]).putString(f68186d, strArr[2]).commit();
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m65495c() {
        BufferedReader bufferedReader;
        String line;
        String str = "mtd";
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/diskstats"));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        str = NetworkUtil.NETWORK_CLASS_UNKNOWN;
                        break;
                    }
                    if (line.contains("mmcblk")) {
                        str = "mmcblk";
                        break;
                    }
                    if (line.contains("sda")) {
                        str = "sda";
                        break;
                    }
                } catch (Throwable unused) {
                    bufferedReader2 = bufferedReader;
                    str = "noper";
                    bufferedReader = bufferedReader2;
                }
            } while (!line.contains("mtd"));
        } catch (Throwable unused2) {
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable unused3) {
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static void m65493b(final Context context) {
        if (m65496c(context)) {
            return;
        }
        final String[] strArr = {NetworkUtil.NETWORK_CLASS_UNKNOWN, NetworkUtil.NETWORK_CLASS_UNKNOWN, NetworkUtil.NETWORK_CLASS_UNKNOWN};
        new Thread() { // from class: com.umeng.commonsdk.internal.utils.k.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                try {
                    strArr[0] = C11949k.m65495c();
                    strArr[1] = C11949k.m65489a();
                    strArr[2] = C11949k.m65492b();
                    ULog.m65603i("diskType = " + strArr[0] + "; ThremalZone = " + strArr[1] + "; GoldFishRc = " + strArr[2]);
                    C11949k.m65494b(context, strArr);
                } catch (Throwable th2) {
                    UMCrashManager.reportCrash(context, th2);
                }
            }
        }.start();
    }

    /* JADX INFO: renamed from: b */
    public static String m65492b() {
        int iM65488a;
        try {
            iM65488a = m65488a("ls /", "goldfish");
        } catch (Throwable unused) {
            iM65488a = -1;
        }
        if (iM65488a > 0) {
            return "goldfish";
        }
        if (iM65488a < 0) {
            return "noper";
        }
        return NetworkUtil.NETWORK_CLASS_UNKNOWN;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m65496c(Context context) {
        SharedPreferences sharedPreferences;
        return (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f68183a, 0)) == null || TextUtils.isEmpty(sharedPreferences.getString(f68184b, ""))) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m65488a(String str, String str2) throws IOException {
        int i10;
        if (Build.VERSION.SDK_INT > 28) {
            return -1;
        }
        Process processExec = Runtime.getRuntime().exec(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                i10 = -1;
                break;
            }
            if (line.contains(str2)) {
                i10 = 1;
                break;
            }
        }
        try {
            if (processExec.waitFor() != 0) {
                return -1;
            }
            return i10;
        } catch (InterruptedException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65489a() {
        int iM65488a;
        try {
            iM65488a = m65488a("ls /sys/class/thermal", "thermal_zone");
        } catch (Throwable unused) {
            iM65488a = -1;
        }
        if (iM65488a > 0) {
            return "thermal_zone";
        }
        if (iM65488a < 0) {
            return "noper";
        }
        return NetworkUtil.NETWORK_CLASS_UNKNOWN;
    }
}
