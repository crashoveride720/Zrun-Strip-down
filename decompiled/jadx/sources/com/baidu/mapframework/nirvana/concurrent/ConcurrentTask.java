package com.baidu.mapframework.nirvana.concurrent;

import com.baidu.mapframework.nirvana.NirvanaTask;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConcurrentTask extends NirvanaTask implements Runnable {

    /* JADX INFO: renamed from: c */
    private QueueToken f20128c = null;

    /* JADX INFO: renamed from: a */
    public QueueToken m17398a() {
        return this.f20128c;
    }

    public void setQueueToken(QueueToken queueToken) {
        this.f20128c = queueToken;
    }
}
