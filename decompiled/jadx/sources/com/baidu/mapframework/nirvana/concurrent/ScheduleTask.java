package com.baidu.mapframework.nirvana.concurrent;

import com.baidu.mapframework.nirvana.NirvanaTask;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ScheduleTask extends NirvanaTask implements Runnable {

    /* JADX INFO: renamed from: c */
    private long f20130c;

    public ScheduleTask(long j10) {
        this.f20130c = j10;
    }

    public long getDelay() {
        return this.f20130c;
    }
}
