package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public class AiHandle {
    private int code;

    /* JADX INFO: renamed from: i */
    private int f64113i;

    /* JADX INFO: renamed from: id */
    private int f64114id;

    public AiHandle(int i10, int i11, int i12) {
        this.code = i10;
        this.f64114id = i11;
        this.f64113i = i12;
    }

    public int getCode() {
        return this.code;
    }

    public int getI() {
        return this.f64113i;
    }

    public int getId() {
        return this.f64114id;
    }

    public boolean isFail() {
        return !isSuccess();
    }

    public boolean isSuccess() {
        return this.code == 0;
    }
}
