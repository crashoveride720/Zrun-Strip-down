package com.baidu.mapapi.map.bmsdk.p080ui;

/* JADX INFO: loaded from: classes2.dex */
public enum UIGravity {
    LEFT(1),
    TOP(2),
    RIGHT(4),
    BOTTOM(8),
    CENTER_HORIZONTAL(16),
    CENTER_VERTICAL(32),
    CENTER(48);


    /* JADX INFO: renamed from: b */
    private int f19185b;

    UIGravity(int i10) {
        this.f19185b = i10;
    }

    public int getNumber() {
        return this.f19185b;
    }
}
