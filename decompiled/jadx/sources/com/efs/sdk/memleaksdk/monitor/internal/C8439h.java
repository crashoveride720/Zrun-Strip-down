package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Application;
import android.content.SharedPreferences;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.h */
/* JADX INFO: loaded from: classes3.dex */
public class C8439h {

    /* JADX INFO: renamed from: a */
    private static SharedPreferences f41125a;

    /* JADX INFO: renamed from: b */
    private static String f41126b;

    /* JADX INFO: renamed from: a */
    public static void m44648a(long j10) {
        SharedPreferences sharedPreferences = f41125a;
        if (sharedPreferences == null) {
            return;
        }
        if (sharedPreferences.contains(f41126b + "first_analysis_time")) {
            return;
        }
        sharedPreferences.edit().putLong(f41126b + "first_analysis_time", j10).apply();
    }

    /* JADX INFO: renamed from: b */
    public static void m44650b() {
        SharedPreferences sharedPreferences = f41125a;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt(f41126b + "times", sharedPreferences.getInt(f41126b + "times", 0) + 1).apply();
    }

    /* JADX INFO: renamed from: c */
    public static long m44651c() {
        SharedPreferences sharedPreferences = f41125a;
        if (sharedPreferences == null) {
            return 0L;
        }
        long j10 = sharedPreferences.getLong(f41126b + "first_analysis_time", 0L);
        if (j10 != 0) {
            return j10;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m44648a(jCurrentTimeMillis);
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: a */
    public static int m44647a() {
        SharedPreferences sharedPreferences = f41125a;
        if (sharedPreferences == null) {
            return 0;
        }
        return sharedPreferences.getInt(f41126b + "times", 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m44649a(Application application) {
        f41125a = application.getSharedPreferences("u_monitor", 0);
        f41126b = UMUtils.getAppVersionName(UMonitor.getContext()) + JNISearchConst.LAYER_ID_DIVIDER;
    }
}
