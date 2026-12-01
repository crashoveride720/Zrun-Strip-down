package com.baidu.mapframework.nirvana.looper;

import android.os.Handler;
import android.os.Looper;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class LooperBuffer {

    /* JADX INFO: renamed from: a */
    private final boolean f20142a;

    /* JADX INFO: renamed from: d */
    private volatile int f20145d = 0;

    /* JADX INFO: renamed from: e */
    private Handler f20146e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    private long f20147f = 0;

    /* JADX INFO: renamed from: b */
    private volatile boolean f20143b = false;

    /* JADX INFO: renamed from: c */
    private final LinkedList<Runnable> f20144c = new LinkedList<>();

    public LooperBuffer(boolean z10) {
        this.f20142a = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m17409a() {
        if (this.f20143b && this.f20147f != 0) {
            if (System.currentTimeMillis() - this.f20147f > 800) {
                stopAnim();
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m17410b() {
        try {
            if (this.f20147f == 0) {
                this.f20147f = System.currentTimeMillis();
            }
            this.f20146e.postDelayed(new Runnable() { // from class: com.baidu.mapframework.nirvana.looper.LooperBuffer.2
                @Override // java.lang.Runnable
                public void run() {
                    if (LooperBuffer.this.m17409a()) {
                        return;
                    }
                    LooperBuffer.this.m17410b();
                }
            }, 100L);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m17412c() {
        this.f20147f = 0L;
    }

    /* JADX INFO: renamed from: d */
    private void m17414d() {
        synchronized (this.f20144c) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (!this.f20144c.isEmpty() && System.currentTimeMillis() - jCurrentTimeMillis < 16) {
                    this.f20144c.removeFirst().run();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f20144c.isEmpty()) {
            return;
        }
        m17415e();
    }

    /* JADX INFO: renamed from: e */
    private void m17415e() {
        if (this.f20145d >= 3) {
            return;
        }
        this.f20145d++;
        LooperManager.executeTask(Module.BASE_FRAMEWORK_MODULE, new LooperTask() { // from class: com.baidu.mapframework.nirvana.looper.LooperBuffer.1
            @Override // java.lang.Runnable
            public void run() {
                LooperBuffer.m17407a(LooperBuffer.this);
            }
        }, ScheduleConfig.forData());
    }

    public void run(Runnable runnable) {
        if (!this.f20142a) {
            runnable.run();
            return;
        }
        m17408a(runnable);
        if (this.f20143b) {
            return;
        }
        m17414d();
    }

    public synchronized void startAnim() {
        this.f20143b = true;
        m17410b();
    }

    public synchronized void stopAnim() {
        this.f20143b = false;
        m17412c();
        m17415e();
    }

    /* JADX INFO: renamed from: a */
    private void m17408a(Runnable runnable) {
        synchronized (this.f20144c) {
            this.f20144c.addLast(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m17407a(LooperBuffer looperBuffer) {
        int i10 = looperBuffer.f20145d;
        looperBuffer.f20145d = i10 - 1;
        return i10;
    }
}
