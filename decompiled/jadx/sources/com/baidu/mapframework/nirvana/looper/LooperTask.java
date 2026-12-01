package com.baidu.mapframework.nirvana.looper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LooperTask extends BaseLooperTask {

    /* JADX INFO: renamed from: e */
    private long f20157e;

    public LooperTask(String str) {
        this.f20157e = 0L;
        appendDescription(str);
    }

    public long getDelay() {
        return this.f20157e;
    }

    public void setDelay(long j10) {
        this.f20157e = j10;
    }

    @Override // com.baidu.mapframework.nirvana.NirvanaTask
    public String toString() {
        return "LooperTask{description=" + getDescription() + ", delay=" + this.f20157e + ", isCancel=" + isCancel() + '}';
    }

    public LooperTask(long j10) {
        this.f20157e = j10;
    }

    public LooperTask() {
        this.f20157e = 0L;
    }
}
