package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.umeng.commonsdk.utils.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC11993a {

    /* JADX INFO: renamed from: e */
    private static final int f68445e = 1;

    /* JADX INFO: renamed from: a */
    private final long f68446a;

    /* JADX INFO: renamed from: b */
    private final long f68447b;

    /* JADX INFO: renamed from: c */
    private long f68448c;

    /* JADX INFO: renamed from: f */
    private HandlerThread f68450f;

    /* JADX INFO: renamed from: g */
    private Handler f68451g;

    /* JADX INFO: renamed from: d */
    private boolean f68449d = false;

    /* JADX INFO: renamed from: h */
    private Handler.Callback f68452h = new Handler.Callback() { // from class: com.umeng.commonsdk.utils.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            AbstractC11993a abstractC11993a;
            synchronized (AbstractC11993a.this) {
                try {
                    if (AbstractC11993a.this.f68449d) {
                        return true;
                    }
                    long jElapsedRealtime = AbstractC11993a.this.f68448c - SystemClock.elapsedRealtime();
                    AbstractC11993a abstractC11993a2 = AbstractC11993a.this;
                    if (jElapsedRealtime <= 0) {
                        abstractC11993a2.m65917c();
                        if (AbstractC11993a.this.f68450f != null) {
                            AbstractC11993a.this.f68450f.quit();
                        }
                    } else if (jElapsedRealtime < abstractC11993a2.f68447b) {
                        AbstractC11993a.this.f68451g.sendMessageDelayed(AbstractC11993a.this.f68451g.obtainMessage(1), jElapsedRealtime);
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        AbstractC11993a.this.m65915a(jElapsedRealtime);
                        long jElapsedRealtime3 = (jElapsedRealtime2 + AbstractC11993a.this.f68447b) - SystemClock.elapsedRealtime();
                        while (true) {
                            abstractC11993a = AbstractC11993a.this;
                            if (jElapsedRealtime3 >= 0) {
                                break;
                            }
                            jElapsedRealtime3 += abstractC11993a.f68447b;
                        }
                        abstractC11993a.f68451g.sendMessageDelayed(AbstractC11993a.this.f68451g.obtainMessage(1), jElapsedRealtime3);
                    }
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    };

    public AbstractC11993a(long j10, long j11) {
        this.f68446a = j10;
        this.f68447b = j11;
        if (m65912d()) {
            this.f68451g = new Handler(this.f68452h);
            return;
        }
        HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
        this.f68450f = handlerThread;
        handlerThread.start();
        this.f68451g = new Handler(this.f68450f.getLooper(), this.f68452h);
    }

    /* JADX INFO: renamed from: d */
    private boolean m65912d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m65914a() {
        this.f68449d = true;
        this.f68451g.removeMessages(1);
    }

    /* JADX INFO: renamed from: a */
    public abstract void m65915a(long j10);

    /* JADX INFO: renamed from: b */
    public final synchronized AbstractC11993a m65916b() {
        this.f68449d = false;
        if (this.f68446a <= 0) {
            m65917c();
            return this;
        }
        this.f68448c = SystemClock.elapsedRealtime() + this.f68446a;
        Handler handler = this.f68451g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    /* JADX INFO: renamed from: c */
    public abstract void m65917c();
}
