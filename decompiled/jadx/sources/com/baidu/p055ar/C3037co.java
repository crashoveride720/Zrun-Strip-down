package com.baidu.p055ar;

import com.baidu.p055ar.cloud.ICloudIRResult;

/* JADX INFO: renamed from: com.baidu.ar.co */
/* JADX INFO: loaded from: classes.dex */
public class C3037co implements ICloudIRResult {
    public String arKey;
    public int arType;

    /* JADX INFO: renamed from: nB */
    public boolean f14536nB;

    /* JADX INFO: renamed from: nC */
    public String f14537nC;

    @Override // com.baidu.p055ar.cloud.ICloudIRResult
    public String getARKey() {
        return this.arKey;
    }

    @Override // com.baidu.p055ar.cloud.ICloudIRResult
    public int getARType() {
        return this.arType;
    }

    @Override // com.baidu.p055ar.cloud.ICloudIRResult
    public String getMessage() {
        return this.f14537nC;
    }

    @Override // com.baidu.p055ar.cloud.ICloudIRResult
    public boolean isSuccess() {
        return this.f14536nB;
    }
}
