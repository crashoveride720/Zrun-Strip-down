package com.baidu.navisdk.util.common;

import android.app.ActivityManager;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.a0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7253a0 {
    /* JADX INFO: renamed from: a */
    public static ActivityManager.MemoryInfo m37980a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MemUtils", "系统总内存:" + (memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + "M");
            LogUtil.m37974e("MemUtils", "系统剩余内存:" + (memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + "M");
            StringBuilder sb2 = new StringBuilder("系统是否处于低内存运行：");
            sb2.append(memoryInfo.lowMemory);
            LogUtil.m37974e("MemUtils", sb2.toString());
            LogUtil.m37974e("MemUtils", "系统剩余内存低于" + (memoryInfo.threshold / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + "M时为低内存运行");
        }
        return memoryInfo;
    }
}
