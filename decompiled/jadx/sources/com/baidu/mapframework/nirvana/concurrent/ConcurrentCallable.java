package com.baidu.mapframework.nirvana.concurrent;

import com.baidu.mapframework.nirvana.NirvanaTask;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConcurrentCallable<T> extends NirvanaTask implements Callable<T> {

    /* JADX INFO: renamed from: c */
    private QueueToken f20119c = null;

    /* JADX INFO: renamed from: a */
    public QueueToken m17394a() {
        return this.f20119c;
    }

    public void setQueueToken(QueueToken queueToken) {
        this.f20119c = queueToken;
    }
}
