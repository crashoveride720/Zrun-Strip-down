package com.baidu.p055ar.marker;

/* JADX INFO: loaded from: classes.dex */
public enum WorkType {
    WORK_LOCALIZATION(2),
    WORK_NAVIGATION(3);

    private int value;

    WorkType(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }
}
