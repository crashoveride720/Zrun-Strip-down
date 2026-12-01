package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public enum ThinAndSmoothAlgorithm {
    ALGORITHM_NONR(1),
    DOUGLAS_PEUCKER(2),
    BEZIER_SMOOTH(32);


    /* JADX INFO: renamed from: b */
    private final int f19055b;

    ThinAndSmoothAlgorithm(int i10) {
        this.f19055b = i10;
    }

    public int getValue() {
        return this.f19055b;
    }
}
