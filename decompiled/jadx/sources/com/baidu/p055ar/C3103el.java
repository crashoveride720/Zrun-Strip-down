package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.HttpException;

/* JADX INFO: renamed from: com.baidu.ar.el */
/* JADX INFO: loaded from: classes.dex */
class C3103el implements InterfaceRunnableC3114ew {

    /* JADX INFO: renamed from: rx */
    private InterfaceC3120fa f14798rx;

    /* JADX INFO: renamed from: ry */
    private HttpException f14799ry;
    private Object mLock = new Object();

    /* JADX INFO: renamed from: rz */
    private volatile boolean f14800rz = false;

    public C3103el(HttpException httpException, InterfaceC3120fa interfaceC3120fa) {
        this.f14799ry = httpException;
        this.f14798rx = interfaceC3120fa;
    }

    @Override // com.baidu.p055ar.InterfaceRunnableC3114ew
    public void cancel() {
        if (this.f14800rz) {
            return;
        }
        synchronized (this.mLock) {
            this.f14800rz = true;
        }
    }

    @Override // com.baidu.p055ar.InterfaceRunnableC3114ew
    /* JADX INFO: renamed from: dH */
    public C3111et mo13662dH() {
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.mLock) {
            try {
                if (this.f14800rz) {
                    return;
                }
                InterfaceC3120fa interfaceC3120fa = this.f14798rx;
                if (interfaceC3120fa != null) {
                    interfaceC3120fa.mo13234a(this.f14799ry);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
