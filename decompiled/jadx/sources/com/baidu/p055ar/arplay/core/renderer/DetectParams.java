package com.baidu.p055ar.arplay.core.renderer;

/* JADX INFO: loaded from: classes.dex */
public abstract class DetectParams {
    private long mFrameBufferAddr;
    private long mTimestamp;

    public long getFrameBufferAddr() {
        return this.mFrameBufferAddr;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public void setFrameBufferAddr(long j10) {
        this.mFrameBufferAddr = j10;
    }

    public void setTimestamp(long j10) {
        this.mTimestamp = j10;
    }
}
