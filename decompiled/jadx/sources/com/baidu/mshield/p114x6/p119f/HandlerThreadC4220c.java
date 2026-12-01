package com.baidu.mshield.p114x6.p119f;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.c */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerThreadC4220c extends HandlerThread {

    /* JADX INFO: renamed from: a */
    public static volatile HandlerThreadC4220c f20908a;

    /* JADX INFO: renamed from: b */
    public static Handler f20909b;

    public HandlerThreadC4220c() {
        super("BackgroundThread", 10);
    }

    /* JADX INFO: renamed from: a */
    public static void m18619a() {
        if (f20908a == null) {
            f20908a = new HandlerThreadC4220c();
            f20908a.start();
            f20909b = new Handler(f20908a.getLooper());
        }
    }

    /* JADX INFO: renamed from: b */
    public static Handler m18620b() {
        Handler handler;
        try {
            synchronized (HandlerThreadC4220c.class) {
                m18619a();
                handler = f20909b;
            }
            return handler;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return f20909b;
        }
    }
}
