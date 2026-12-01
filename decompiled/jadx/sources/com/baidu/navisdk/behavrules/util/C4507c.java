package com.baidu.navisdk.behavrules.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.util.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4507c {

    /* JADX INFO: renamed from: d */
    private static C4507c f21657d;

    /* JADX INFO: renamed from: a */
    private HandlerThread f21658a;

    /* JADX INFO: renamed from: b */
    private Handler f21659b;

    /* JADX INFO: renamed from: c */
    private Handler f21660c = new Handler(Looper.getMainLooper());

    private C4507c() {
        m19887b();
    }

    /* JADX INFO: renamed from: a */
    public static C4507c m19886a() {
        if (f21657d == null) {
            synchronized (C4507c.class) {
                try {
                    if (f21657d == null) {
                        f21657d = new C4507c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21657d;
    }

    /* JADX INFO: renamed from: b */
    private void m19887b() {
        if (this.f21658a == null) {
            HandlerThread handlerThread = new HandlerThread("BNAsrWorkCentersubThread");
            this.f21658a = handlerThread;
            handlerThread.start();
            this.f21659b = new Handler(this.f21658a.getLooper());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19889a(Runnable runnable, long j10) {
        this.f21660c.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: a */
    public void m19888a(Runnable runnable) {
        this.f21660c.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: b */
    public void m19891b(Runnable runnable, long j10) {
        this.f21659b.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: b */
    public void m19890b(Runnable runnable) {
        this.f21659b.removeCallbacks(runnable);
    }
}
