package com.jieli.jl_bt_ota.model;

import com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator;
import com.jieli.jl_bt_ota.model.ble.BleConnectParam;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothOTAConfigure {
    public static final int PREFER_BLE = 0;
    public static final int PREFER_SPP = 1;
    private BleConnectParam bleConnectParam;
    private byte[] firmwareFileData;
    private String firmwareFilePath;
    private int priority;

    @Deprecated
    private String scanFilterData;
    private ICmdSnGenerator snGenerator;
    private boolean isUseReconnect = false;
    private boolean isUseAuthDevice = true;

    @Deprecated
    private int bleIntervalMs = 500;
    private int timeoutMs = 3000;

    @Deprecated
    private boolean isUseJLServer = false;
    private boolean isPriorityCallbackOtaFinish = false;
    private boolean isNeedChangeMtu = false;
    private int mtu = 20;
    private int bleScanMode = 1;

    public static BluetoothOTAConfigure createDefault() {
        return new BluetoothOTAConfigure();
    }

    public BleConnectParam getBleConnectParam() {
        return this.bleConnectParam;
    }

    @Deprecated
    public int getBleIntervalMs() {
        return this.bleIntervalMs;
    }

    public int getBleScanMode() {
        return this.bleScanMode;
    }

    public byte[] getFirmwareFileData() {
        return this.firmwareFileData;
    }

    public String getFirmwareFilePath() {
        return this.firmwareFilePath;
    }

    public int getMtu() {
        return this.mtu;
    }

    public int getPriority() {
        return this.priority;
    }

    @Deprecated
    public String getScanFilterData() {
        return this.scanFilterData;
    }

    public ICmdSnGenerator getSnGenerator() {
        return this.snGenerator;
    }

    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public boolean isAutoConnectBle() {
        BleConnectParam bleConnectParam;
        return (this.isUseReconnect || (bleConnectParam = this.bleConnectParam) == null || !bleConnectParam.isValid()) ? false : true;
    }

    public boolean isNeedChangeMtu() {
        return this.isNeedChangeMtu;
    }

    public boolean isPriorityCallbackOtaFinish() {
        return this.isPriorityCallbackOtaFinish;
    }

    public boolean isUseAuthDevice() {
        return this.isUseAuthDevice;
    }

    @Deprecated
    public boolean isUseJLServer() {
        return this.isUseJLServer;
    }

    public boolean isUseReconnect() {
        return this.isUseReconnect;
    }

    public BluetoothOTAConfigure setBleConnectParam(BleConnectParam bleConnectParam) {
        this.bleConnectParam = bleConnectParam;
        return this;
    }

    @Deprecated
    public BluetoothOTAConfigure setBleIntervalMs(int i10) {
        this.bleIntervalMs = i10;
        return this;
    }

    public BluetoothOTAConfigure setBleScanMode(int i10) {
        this.bleScanMode = i10;
        return this;
    }

    public BluetoothOTAConfigure setFirmwareFileData(byte[] bArr) {
        this.firmwareFileData = bArr;
        return this;
    }

    public BluetoothOTAConfigure setFirmwareFilePath(String str) {
        this.firmwareFilePath = str;
        return this;
    }

    public BluetoothOTAConfigure setMtu(int i10) {
        this.mtu = i10;
        return this;
    }

    public BluetoothOTAConfigure setNeedChangeMtu(boolean z10) {
        this.isNeedChangeMtu = z10;
        return this;
    }

    public BluetoothOTAConfigure setPriority(int i10) {
        this.priority = i10;
        return this;
    }

    public BluetoothOTAConfigure setPriorityCallbackOtaFinish(boolean z10) {
        this.isPriorityCallbackOtaFinish = z10;
        return this;
    }

    @Deprecated
    public BluetoothOTAConfigure setScanFilterData(String str) {
        this.scanFilterData = str;
        return this;
    }

    public BluetoothOTAConfigure setSnGenerator(ICmdSnGenerator iCmdSnGenerator) {
        this.snGenerator = iCmdSnGenerator;
        return this;
    }

    public BluetoothOTAConfigure setTimeoutMs(int i10) {
        if (i10 < 500) {
            i10 = 500;
        }
        this.timeoutMs = i10;
        return this;
    }

    public BluetoothOTAConfigure setUseAuthDevice(boolean z10) {
        this.isUseAuthDevice = z10;
        return this;
    }

    @Deprecated
    public BluetoothOTAConfigure setUseJLServer(boolean z10) {
        this.isUseJLServer = z10;
        return this;
    }

    public BluetoothOTAConfigure setUseReconnect(boolean z10) {
        this.isUseReconnect = z10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BluetoothOTAConfigure{priority=");
        sb2.append(this.priority);
        sb2.append(", isUseReconnect=");
        sb2.append(this.isUseReconnect);
        sb2.append(", isUseAuthDevice=");
        sb2.append(this.isUseAuthDevice);
        sb2.append(", timeoutMs=");
        sb2.append(this.timeoutMs);
        sb2.append(",\n firmwareFilePath='");
        sb2.append(this.firmwareFilePath);
        sb2.append("',\n firmwareFileData= ");
        byte[] bArr = this.firmwareFileData;
        sb2.append(bArr == null ? 0 : bArr.length);
        sb2.append(", isNeedChangeMtu=");
        sb2.append(this.isNeedChangeMtu);
        sb2.append(", mtu=");
        sb2.append(this.mtu);
        sb2.append(", bleScanMode=");
        sb2.append(this.bleScanMode);
        sb2.append(", isPriorityCallbackOtaFinish=");
        sb2.append(this.isPriorityCallbackOtaFinish);
        sb2.append(",\n snGenerator=");
        sb2.append(this.snGenerator);
        sb2.append(",\n bleConnectParam=");
        sb2.append(this.bleConnectParam);
        sb2.append('}');
        return sb2.toString();
    }
}
