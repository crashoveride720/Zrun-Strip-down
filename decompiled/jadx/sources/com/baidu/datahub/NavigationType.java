package com.baidu.datahub;

/* JADX INFO: loaded from: classes.dex */
public enum NavigationType {
    DRIVER(0),
    WALK(1),
    BIKE(2),
    ELECTRIC_BIKE(3);

    private int value;

    NavigationType(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i10) {
        this.value = i10;
    }
}
