package com.baidu.p055ar.arplay.core.renderer;

/* JADX INFO: loaded from: classes.dex */
public enum OutputFillMode {
    StretchToFill(0),
    KeepRatioFill(1),
    KeepRatioCrop(2);

    private final int value;

    OutputFillMode(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }
}
