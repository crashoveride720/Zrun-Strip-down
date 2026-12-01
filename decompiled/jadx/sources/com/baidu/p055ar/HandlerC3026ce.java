package com.baidu.p055ar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.baidu.ar.ce */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC3026ce extends Handler {

    /* JADX INFO: renamed from: md */
    private final C3028cg f14484md;

    /* JADX INFO: renamed from: me */
    private final int f14485me;

    /* JADX INFO: renamed from: mf */
    private final C3025cd f14486mf;

    /* JADX INFO: renamed from: mg */
    private boolean f14487mg;

    /* JADX INFO: renamed from: mh */
    private boolean f14488mh;

    public HandlerC3026ce(C3025cd c3025cd, Looper looper, int i10) {
        super(looper);
        this.f14488mh = false;
        this.f14486mf = c3025cd;
        this.f14485me = i10;
        this.f14484md = new C3028cg();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            while (!this.f14488mh) {
                C3027cf c3027cfM13329cq = this.f14484md.m13329cq();
                if (c3027cfM13329cq == null) {
                    synchronized (this) {
                        c3027cfM13329cq = this.f14484md.m13329cq();
                        if (c3027cfM13329cq == null) {
                            this.f14487mg = false;
                            return;
                        }
                    }
                }
                this.f14486mf.m13325a(c3027cfM13329cq);
                if (SystemClock.uptimeMillis() - jUptimeMillis >= this.f14485me) {
                    if (!sendMessage(obtainMessage())) {
                        C3264kf.m14463cl("Could not send handler message");
                    }
                    this.f14487mg = true;
                    return;
                }
            }
            this.f14487mg = false;
        } catch (Throwable th2) {
            this.f14487mg = false;
            throw th2;
        }
    }

    public void release() {
        this.f14488mh = true;
    }
}
