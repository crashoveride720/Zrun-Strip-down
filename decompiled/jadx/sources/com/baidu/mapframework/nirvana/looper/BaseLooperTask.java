package com.baidu.mapframework.nirvana.looper;

import com.baidu.mapframework.nirvana.NirvanaTask;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLooperTask extends NirvanaTask implements Runnable {

    /* JADX INFO: renamed from: c */
    private boolean f20131c = false;

    /* JADX INFO: renamed from: d */
    private Runnable f20132d = null;

    /* JADX INFO: renamed from: a */
    public synchronized void m17400a(Runnable runnable) {
        this.f20132d = runnable;
    }

    public synchronized void cancel() {
        this.f20131c = true;
        Runnable runnable = this.f20132d;
        if (runnable != null) {
            runnable.run();
        }
    }

    public synchronized boolean isCancel() {
        return this.f20131c;
    }
}
