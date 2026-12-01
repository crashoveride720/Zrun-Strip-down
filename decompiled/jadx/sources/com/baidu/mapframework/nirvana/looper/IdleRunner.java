package com.baidu.mapframework.nirvana.looper;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.baidu.mapframework.nirvana.Utils;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
class IdleRunner {

    /* JADX INFO: renamed from: e */
    private static final boolean f20136e = true;

    /* JADX INFO: renamed from: b */
    private final Handler f20138b;

    /* JADX INFO: renamed from: d */
    private final MessageQueue.IdleHandler f20140d = new MessageQueue.IdleHandler() { // from class: com.baidu.mapframework.nirvana.looper.IdleRunner.1
        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            try {
                if (!IdleRunner.this.f20137a.isEmpty()) {
                    ((Runnable) IdleRunner.this.f20137a.removeFirst()).run();
                }
            } catch (Exception e10) {
                Utils.loge("IdleRunner idleHandler exception", e10);
            }
            synchronized (IdleRunner.this) {
                try {
                    if (!IdleRunner.this.f20137a.isEmpty()) {
                        return true;
                    }
                    IdleRunner.this.f20139c = false;
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    };

    /* JADX INFO: renamed from: a */
    private final LinkedList<Runnable> f20137a = new LinkedList<>();

    /* JADX INFO: renamed from: c */
    private boolean f20139c = false;

    public IdleRunner(Handler handler) {
        this.f20138b = handler;
    }

    /* JADX INFO: renamed from: a */
    public void m17406a(Runnable runnable) {
        if (!f20136e) {
            this.f20138b.post(runnable);
            return;
        }
        synchronized (this) {
            try {
                this.f20137a.addLast(runnable);
                if (!this.f20139c) {
                    this.f20139c = true;
                    Looper.getMainLooper().getQueue().addIdleHandler(this.f20140d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
