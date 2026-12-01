package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public enum ErrType implements Const {
    AUTH(0),
    HTTP(1),
    UNKNOWN(-1);


    /* JADX INFO: renamed from: a */
    private final int f64132a;

    ErrType(int i10) {
        this.f64132a = i10;
    }

    public static ErrType valueOf(int i10) {
        if (i10 == 0) {
            return AUTH;
        }
        return i10 == 1 ? HTTP : UNKNOWN;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f64132a;
    }
}
