package com.baidu.p055ar;

/* JADX INFO: loaded from: classes.dex */
public enum NavigationType {
    None(-1),
    AREngine(0),
    ARCore(1),
    ARIMU(2),
    ARPedometer(3);

    private int value;

    NavigationType(int i10) {
        this.value = i10;
    }
}
