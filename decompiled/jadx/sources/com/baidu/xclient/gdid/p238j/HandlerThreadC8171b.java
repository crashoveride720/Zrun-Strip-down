package com.baidu.xclient.gdid.p238j;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.j.b */
/* JADX INFO: loaded from: classes3.dex */
public class HandlerThreadC8171b extends HandlerThread {

    /* JADX INFO: renamed from: a */
    public static HandlerThreadC8171b f39577a;

    /* JADX INFO: renamed from: b */
    public static Handler f39578b;

    public HandlerThreadC8171b() {
        super("BackgroundThread", 10);
    }

    /* JADX INFO: renamed from: b */
    public static Handler m43255b() {
        Handler handler;
        synchronized (HandlerThreadC8171b.class) {
            m43256c();
            handler = f39578b;
        }
        return handler;
    }

    /* JADX INFO: renamed from: c */
    public static void m43256c() {
        if (f39577a == null) {
            HandlerThreadC8171b handlerThreadC8171b = new HandlerThreadC8171b();
            f39577a = handlerThreadC8171b;
            handlerThreadC8171b.start();
            f39578b = new Handler(f39577a.getLooper());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43257a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            m43255b().post(runnable);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static HandlerThreadC8171b m43254a() {
        HandlerThreadC8171b handlerThreadC8171b;
        synchronized (HandlerThreadC8171b.class) {
            m43256c();
            handlerThreadC8171b = f39577a;
        }
        return handlerThreadC8171b;
    }
}
