package com.efs.sdk.memoryinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;

/* JADX INFO: renamed from: com.efs.sdk.memoryinfo.c */
/* JADX INFO: loaded from: classes3.dex */
final class C8460c {
    final String activity;

    /* JADX INFO: renamed from: bg */
    final String f41198bg;

    /* JADX INFO: renamed from: n */
    final long f41199n;

    /* JADX INFO: renamed from: o */
    final long f41200o;

    /* JADX INFO: renamed from: p */
    final long f41201p;

    /* JADX INFO: renamed from: q */
    final long f41202q;

    /* JADX INFO: renamed from: r */
    final float f41203r;

    /* JADX INFO: renamed from: s */
    final long f41204s;

    /* JADX INFO: renamed from: t */
    final long f41205t;

    public C8460c(Context context) {
        Debug.MemoryInfo[] processMemoryInfo;
        Debug.MemoryInfo memoryInfo = null;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})) != null && processMemoryInfo.length > 0) {
                memoryInfo = processMemoryInfo[0];
            }
        } catch (Throwable unused) {
        }
        if (memoryInfo == null) {
            memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
        }
        this.f41198bg = UMMemoryMonitor.get().isForeground() ? "fg" : "bg";
        this.f41199n = ((long) memoryInfo.getTotalPss()) * 1024;
        this.f41200o = ((long) memoryInfo.dalvikPss) * 1024;
        this.f41201p = ((long) memoryInfo.nativePss) * 1024;
        this.f41204s = C8463f.m44734a(memoryInfo) * 1024;
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        this.f41202q = jFreeMemory;
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        if (jMaxMemory != 0) {
            this.f41203r = (jFreeMemory * 1.0f) / jMaxMemory;
        } else {
            this.f41203r = 1.0f;
        }
        this.f41205t = C8463f.m44733a() * 1024;
        this.activity = UMMemoryMonitor.get().getCurrentActivity();
    }
}
