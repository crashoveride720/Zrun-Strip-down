package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.p */
/* JADX INFO: loaded from: classes2.dex */
class C3627p extends Thread {

    /* JADX INFO: renamed from: a */
    Handler f16555a;

    /* JADX INFO: renamed from: b */
    private Object f16556b;

    /* JADX INFO: renamed from: c */
    private boolean f16557c;

    public C3627p() {
        this.f16555a = null;
        this.f16556b = new Object();
        this.f16557c = false;
    }

    /* JADX INFO: renamed from: a */
    public void m15661a() {
        if (C3613b.f16513a) {
            C3613b.m15622a("Looper thread quit()");
        }
        Handler handler = this.f16555a;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.f16555a.getLooper().quit();
    }

    /* JADX INFO: renamed from: b */
    public void m15662b() {
        synchronized (this.f16556b) {
            try {
                if (!this.f16557c) {
                    this.f16556b.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15663c() {
        synchronized (this.f16556b) {
            this.f16557c = true;
            this.f16556b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f16555a = new Handler();
        if (C3613b.f16513a) {
            C3613b.m15622a("new Handler() finish!!");
        }
        Looper.loop();
        if (C3613b.f16513a) {
            C3613b.m15622a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }

    public C3627p(String str) {
        super(str);
        this.f16555a = null;
        this.f16556b = new Object();
        this.f16557c = false;
    }
}
