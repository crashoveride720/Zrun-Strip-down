package com.baidu.navisdk.util.statistic;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.baidu.navisdk.framework.C4665a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.k */
/* JADX INFO: loaded from: classes3.dex */
public class C7398k {

    /* JADX INFO: renamed from: a */
    ActivityManager f35455a;

    /* JADX INFO: renamed from: b */
    int[] f35456b;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.k$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C7398k f35457a = new C7398k();
    }

    private C7398k() {
        this.f35456b = new int[]{Process.myPid()};
        if (C4665a.m20958c().m20959a() != null) {
            this.f35455a = (ActivityManager) C4665a.m20958c().m20959a().getSystemService("activity");
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7398k m38988c() {
        return b.f35457a;
    }

    /* JADX INFO: renamed from: a */
    public int m38989a() {
        if (this.f35455a == null && C4665a.m20958c().m20959a() != null) {
            this.f35456b = new int[]{Process.myPid()};
            this.f35455a = (ActivityManager) C4665a.m20958c().m20959a().getSystemService("activity");
        }
        ActivityManager activityManager = this.f35455a;
        if (activityManager == null) {
            return 0;
        }
        try {
            Debug.MemoryInfo memoryInfo = activityManager.getProcessMemoryInfo(this.f35456b)[0];
            if (memoryInfo == null) {
                return 0;
            }
            return memoryInfo.getTotalPss();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m38990b() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (this.f35455a == null && contextM20959a != null) {
            this.f35456b = new int[]{Process.myPid()};
            this.f35455a = (ActivityManager) contextM20959a.getSystemService("activity");
        }
        ActivityManager activityManager = this.f35455a;
        if (activityManager == null) {
            return null;
        }
        try {
            Debug.MemoryInfo memoryInfo = activityManager.getProcessMemoryInfo(this.f35456b)[0];
            if (memoryInfo == null) {
                return null;
            }
            return "total" + memoryInfo.getTotalPss() + "&dalvik" + memoryInfo.dalvikPss + "&native" + memoryInfo.nativePss + "&private" + memoryInfo.otherPss;
        } catch (Exception unused) {
            return null;
        }
    }
}
