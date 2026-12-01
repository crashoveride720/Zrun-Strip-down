package com.baidu.p055ar;

import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.baidu.ar.ee */
/* JADX INFO: loaded from: classes.dex */
public class C3096ee {

    /* JADX INFO: renamed from: qS */
    private static final int f14767qS;

    /* JADX INFO: renamed from: qT */
    private static final int f14768qT;

    /* JADX INFO: renamed from: qU */
    private static final int f14769qU;

    /* JADX INFO: renamed from: qV */
    private static final BlockingQueue<Runnable> f14770qV;

    /* JADX INFO: renamed from: qW */
    private static final BlockingQueue<Runnable> f14771qW;

    /* JADX INFO: renamed from: qX */
    private static final BlockingQueue<Runnable> f14772qX;

    /* JADX INFO: renamed from: qY */
    private static ThreadPoolExecutor f14773qY;

    /* JADX INFO: renamed from: qZ */
    private static ThreadPoolExecutor f14774qZ;

    /* JADX INFO: renamed from: ra */
    private static ThreadPoolExecutor f14775ra;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f14767qS = iAvailableProcessors;
        int i10 = iAvailableProcessors + 1;
        f14768qT = i10;
        int i11 = (iAvailableProcessors * 2) + 1;
        f14769qU = i11;
        Log.d("ThreadPoolFactory", "CPU_COUNT = " + iAvailableProcessors + ", CORE_POOL_SIZE = " + i10 + ", MAXIMUM_POOL_SIZE = " + i11 + ", KEEP_ALIVE = 15");
        f14770qV = new LinkedBlockingQueue(128);
        f14771qW = new LinkedBlockingQueue(128);
        f14772qX = new LinkedBlockingQueue(128);
        f14773qY = null;
        f14774qZ = null;
        f14775ra = null;
    }

    /* JADX INFO: renamed from: a */
    private static void m13634a(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
    }

    public static void shutdown() {
        try {
            m13634a(f14775ra);
            m13634a(f14773qY);
            m13634a(f14774qZ);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
