package com.jieli.bluetooth_connect.bean.scan;

import com.jieli.bluetooth_connect.impl.scan.JLScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.ScanStrategy;

/* JADX INFO: loaded from: classes4.dex */
public class BleScanParam extends ScanParam {
    private int bleScanMode;

    public BleScanParam() {
        this(0);
        this.bleScanMode = 1;
        setScanDeviceStrategy((ScanStrategy) new JLScanStrategy(getScanStrategyParam()));
    }

    public int getBleScanMode() {
        return this.bleScanMode;
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public BleScanParam setAllowRepeatCallback(boolean z10) {
        return (BleScanParam) super.setAllowRepeatCallback(z10);
    }

    public BleScanParam setBleScanMode(int i10) {
        this.bleScanMode = i10;
        return this;
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public BleScanParam setScanDeviceStrategy(ScanStrategy scanStrategy) {
        return (BleScanParam) super.setScanDeviceStrategy(scanStrategy);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public BleScanParam setScanTimeout(long j10) {
        return (BleScanParam) super.setScanTimeout(j10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public BleScanParam setSkipNoneNameDevice(boolean z10) {
        return (BleScanParam) super.setSkipNoneNameDevice(z10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public String toString() {
        return "BleScanParam{isAllowRepeatCallback=" + isAllowRepeatCallback() + ", isSkipNoneNameDevice=" + isSkipNoneNameDevice() + ", scanTimeout=" + getScanTimeout() + ", bleScanMode=" + this.bleScanMode + ",\nScanStrategyParam=" + getScanStrategyParam() + ", ScanStrategy=" + getScanDeviceStrategy() + '}';
    }

    public BleScanParam(int i10) {
        super(i10);
    }
}
