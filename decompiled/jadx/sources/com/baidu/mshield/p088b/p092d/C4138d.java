package com.baidu.mshield.p088b.p092d;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import com.baidu.mshield.p088b.p091c.C4134a;

/* JADX INFO: renamed from: com.baidu.mshield.b.d.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4138d {
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public static void m17984a() {
        try {
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public static void m17985b() {
        try {
            TrafficStats.setThreadStatsTag(155648);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
        }
    }
}
