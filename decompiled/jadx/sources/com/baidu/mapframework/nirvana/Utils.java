package com.baidu.mapframework.nirvana;

import android.util.Log;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import p614rp.C18227h;

/* JADX INFO: loaded from: classes2.dex */
public class Utils {
    public static void asserts(boolean z10, String str) {
        if (!NirvanaFramework.isDebug() || z10) {
            return;
        }
        C18227h.m88594a(str);
    }

    public static boolean executeParamCheck(Module module, NirvanaTask nirvanaTask, ScheduleConfig scheduleConfig) {
        asserts(module != null, "executeTask module 不能为空");
        asserts(nirvanaTask != null, "executeTask task 不能为空");
        asserts(scheduleConfig != null, "executeTask config 不能为空");
        if (module != null && nirvanaTask != null && scheduleConfig != null) {
            return true;
        }
        loge("executeTask param error", new Throwable());
        return false;
    }

    public static void logd(String str) {
        if (NirvanaFramework.isDebug()) {
            Log.d("NIRVANA", str);
        }
    }

    public static void loge(String str, Throwable th2) {
        Log.e("NIRVANA", str, th2);
    }

    public static void logi(String str, String str2) {
        if (NirvanaFramework.isDebug()) {
            Log.i(str, str2);
        }
    }

    public static void loge(String str, String str2) {
        Log.e(str, str2);
    }

    public static void loge(String str, String str2, Throwable th2) {
        Log.e(str, str2, th2);
    }

    public static void logd(String str, String str2) {
        if (NirvanaFramework.isDebug()) {
            Log.d(str, str2);
        }
    }
}
