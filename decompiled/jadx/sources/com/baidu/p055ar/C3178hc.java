package com.baidu.p055ar;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.hc */
/* JADX INFO: loaded from: classes.dex */
public class C3178hc {
    private int mHeight;
    private long mTimestamp;
    private int mWidth;

    /* JADX INFO: renamed from: vT */
    private ByteBuffer f15068vT;

    public C3178hc(ByteBuffer byteBuffer, long j10) {
        this.f15068vT = byteBuffer;
        this.mTimestamp = j10;
    }

    public ByteBuffer getData() {
        return this.f15068vT;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setHeight(int i10) {
        this.mHeight = i10;
    }

    public void setWidth(int i10) {
        this.mWidth = i10;
    }
}
