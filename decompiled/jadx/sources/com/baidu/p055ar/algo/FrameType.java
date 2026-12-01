package com.baidu.p055ar.algo;

/* JADX INFO: loaded from: classes.dex */
public enum FrameType {
    TYPE_YUV(0),
    TYPE_RGB(1),
    TYPE_BGR(2),
    TYPE_RGBA(3),
    TYPE_GRAY(4);

    private int value;

    FrameType(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }
}
