package com.baidu.navisdk.p159ui.util;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7086h {

    /* JADX INFO: renamed from: a */
    private static long f34561a = 800;

    /* JADX INFO: renamed from: b */
    private static long f34562b;

    /* JADX INFO: renamed from: a */
    public static boolean m37839a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = jElapsedRealtime - f34562b;
        if (0 < j10 && j10 < f34561a) {
            return true;
        }
        f34562b = jElapsedRealtime;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37840a(long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = jElapsedRealtime - f34562b;
        if (0 < j11 && j11 < j10) {
            return true;
        }
        f34562b = jElapsedRealtime;
        return false;
    }
}
