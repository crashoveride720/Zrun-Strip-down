package com.jieli.jl_rcsp.model.network;

/* JADX INFO: loaded from: classes4.dex */
public class OTAParam {
    private byte[] otaData;
    private String otaFilePath;

    public OTAParam(String str, byte[] bArr) {
        this.otaFilePath = str;
        this.otaData = bArr;
    }

    public byte[] getOtaData() {
        return this.otaData;
    }

    public String getOtaFilePath() {
        return this.otaFilePath;
    }

    public OTAParam setOtaData(byte[] bArr) {
        this.otaData = bArr;
        return this;
    }

    public OTAParam setOtaFilePath(String str) {
        this.otaFilePath = str;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OTAParam{otaFilePath='");
        sb2.append(this.otaFilePath);
        sb2.append("', otaData=");
        byte[] bArr = this.otaData;
        sb2.append(bArr == null ? 0 : bArr.length);
        sb2.append('}');
        return sb2.toString();
    }

    public OTAParam(String str) {
        this(str, null);
    }

    public OTAParam(byte[] bArr) {
        this(null, bArr);
    }
}
