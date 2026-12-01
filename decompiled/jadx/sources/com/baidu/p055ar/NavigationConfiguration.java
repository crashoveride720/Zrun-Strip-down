package com.baidu.p055ar;

/* JADX INFO: loaded from: classes.dex */
public enum NavigationConfiguration {
    VPAS(0),
    VIO(1),
    IMU(2),
    ARPedometer(3),
    NPC_VIO(4),
    NPC_IMU(5);

    private int value;

    NavigationConfiguration(int i10) {
        this.value = i10;
    }
}
