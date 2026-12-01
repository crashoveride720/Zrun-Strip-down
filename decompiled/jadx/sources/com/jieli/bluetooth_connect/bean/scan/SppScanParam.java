package com.jieli.bluetooth_connect.bean.scan;

import com.jieli.bluetooth_connect.impl.scan.ClassicScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.ScanStrategy;

/* JADX INFO: loaded from: classes4.dex */
public class SppScanParam extends ScanParam {
    public SppScanParam() {
        super(1);
        setScanDeviceStrategy((ScanStrategy) new ClassicScanStrategy(getScanStrategyParam()));
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public SppScanParam setAllowRepeatCallback(boolean z10) {
        return (SppScanParam) super.setAllowRepeatCallback(z10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public SppScanParam setScanDeviceStrategy(ScanStrategy scanStrategy) {
        return (SppScanParam) super.setScanDeviceStrategy(scanStrategy);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public SppScanParam setScanTimeout(long j10) {
        return (SppScanParam) super.setScanTimeout(j10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public SppScanParam setSkipNoneNameDevice(boolean z10) {
        return (SppScanParam) super.setSkipNoneNameDevice(z10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.ScanParam
    public String toString() {
        return "SppScanParam{isAllowRepeatCallback=" + isAllowRepeatCallback() + ", isSkipNoneNameDevice=" + isSkipNoneNameDevice() + ", scanTimeout=" + getScanTimeout() + ",\nscanStrategyParam=" + getScanStrategyParam() + ", scanStrategy=" + getScanDeviceStrategy() + '}';
    }
}
