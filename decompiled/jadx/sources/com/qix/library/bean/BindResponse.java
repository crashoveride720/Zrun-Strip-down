package com.qix.library.bean;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class BindResponse {
    private String firmwaVersion;
    private byte[] functionBytes;
    private int functionConfig;
    private int functionConfig1;
    private long functionConfig2;
    private String pactVersion;
    private int platform;
    private int serialNumber;
    private int state;
    private String uiVersion;

    public String getFirmwaVersion() {
        return this.firmwaVersion;
    }

    public byte[] getFunctionBytes() {
        return this.functionBytes;
    }

    public int getFunctionConfig() {
        return this.functionConfig;
    }

    public int getFunctionConfig1() {
        return this.functionConfig1;
    }

    public long getFunctionConfig2() {
        return this.functionConfig2;
    }

    public String getPactVersion() {
        return this.pactVersion;
    }

    public int getPlatform() {
        return this.platform;
    }

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public int getState() {
        return this.state;
    }

    public String getUiVersion() {
        return this.uiVersion;
    }

    public void setFirmwaVersion(String str) {
        this.firmwaVersion = str;
    }

    public void setFunctionBytes(byte[] bArr) {
        this.functionBytes = bArr;
    }

    public void setFunctionConfig(int i10) {
        this.functionConfig = i10;
    }

    public void setFunctionConfig1(int i10) {
        this.functionConfig1 = i10;
    }

    public void setFunctionConfig2(long j10) {
        this.functionConfig2 = j10;
    }

    public void setPactVersion(String str) {
        this.pactVersion = str;
    }

    public void setPlatform(int i10) {
        this.platform = i10;
    }

    public void setSerialNumber(int i10) {
        this.serialNumber = i10;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public void setUiVersion(String str) {
        this.uiVersion = str;
    }

    public String toString() {
        return "BindResponse{state=" + this.state + ", pactVersion='" + this.pactVersion + "', firmwaVersion='" + this.firmwaVersion + "', platform=" + this.platform + ", serialNumber=" + this.serialNumber + ", functionConfig=" + this.functionConfig + ", functionConfig1=" + this.functionConfig1 + ", functionConfig2=" + this.functionConfig2 + ", uiVersion='" + this.uiVersion + "', functionBytes=" + Arrays.toString(this.functionBytes) + '}';
    }
}
