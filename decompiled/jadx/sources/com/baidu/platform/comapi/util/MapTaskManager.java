package com.baidu.platform.comapi.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class MapTaskManager {

    /* JADX INFO: renamed from: a */
    private static final ExecutorService f37233a = Executors.newSingleThreadExecutor(new ThreadFactoryC7689b("Single"));

    /* JADX INFO: renamed from: b */
    private static final ExecutorService f37234b = Executors.newFixedThreadPool(4, new ThreadFactoryC7689b("FixedPool"));

    /* JADX INFO: renamed from: c */
    private static final Handler f37235c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    private static final ExecutorService f37236d = C7693f.m40985a("DefaultPool");

    public static ExecutorService getDefaultThreadPool() {
        return f37236d;
    }

    public static ExecutorService getFixedThreadPool() {
        return f37234b;
    }

    public static ExecutorService getSingleThreadPool() {
        return f37233a;
    }

    public static void postToMainThread(Runnable runnable, long j10) {
        f37235c.postDelayed(runnable, j10);
    }
}
