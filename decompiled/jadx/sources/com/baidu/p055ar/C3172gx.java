package com.baidu.p055ar;

import com.baidu.p055ar.recg.IOnDeviceIRResult;

/* JADX INFO: renamed from: com.baidu.ar.gx */
/* JADX INFO: loaded from: classes.dex */
public class C3172gx implements IOnDeviceIRResult {
    public String arKey;
    public int arType;

    /* JADX INFO: renamed from: nB */
    public boolean f15054nB;

    /* JADX INFO: renamed from: nC */
    public String f15055nC;

    @Override // com.baidu.p055ar.recg.IOnDeviceIRResult
    public String getARKey() {
        return this.arKey;
    }

    @Override // com.baidu.p055ar.recg.IOnDeviceIRResult
    public int getARType() {
        return this.arType;
    }

    @Override // com.baidu.p055ar.recg.IOnDeviceIRResult
    public String getMessage() {
        return this.f15055nC;
    }

    @Override // com.baidu.p055ar.recg.IOnDeviceIRResult
    public boolean isSuccess() {
        return this.f15054nB;
    }
}
