package com.baidu.p055ar.marker;

/* JADX INFO: loaded from: classes.dex */
public enum ReturnType {
    RETURN_LONGTITUDE_LATITUDE(0),
    RETURN_6DOF_POSE(1),
    RETURN_LONGTITUDE_LATITUDE_6DOF_POSE(2);

    private int value;

    ReturnType(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }
}
