package com.baidu.mapapi.map.bmsdk.p080ui;

/* JADX INFO: loaded from: classes2.dex */
public enum Located {
    CENTER(1),
    TOP(2),
    BOTTOM(4),
    LEFT(8),
    RIGHT(16),
    LEFT_TOP(10),
    LEFT_BOTTOM(12),
    RIGHT_TOP(18),
    RIGHT_BOTTOM(20);


    /* JADX INFO: renamed from: b */
    private int f19181b;

    Located(int i10) {
        this.f19181b = i10;
    }

    public int getNumber() {
        return this.f19181b;
    }
}
