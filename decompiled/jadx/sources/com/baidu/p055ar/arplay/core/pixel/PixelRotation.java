package com.baidu.p055ar.arplay.core.pixel;

/* JADX INFO: loaded from: classes.dex */
public enum PixelRotation {
    NoRotation(0),
    RotateLeft(1),
    RotateRight(2),
    FlipVertical(3),
    FlipHorizontal(4),
    RotateRightFlipVertical(5),
    RotateRightFlipHorizontal(6),
    Rotate180(7);

    private final int value;

    PixelRotation(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }
}
