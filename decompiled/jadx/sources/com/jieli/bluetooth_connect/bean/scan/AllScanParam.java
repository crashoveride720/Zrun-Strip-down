package com.jieli.bluetooth_connect.bean.scan;

import com.jieli.bluetooth_connect.impl.scan.ScanStrategy;

/* JADX INFO: loaded from: classes4.dex */
public class AllScanParam extends BleScanParam {
    private SppScanParam sppScanParam;

    public AllScanParam() {
        super(2);
        this.sppScanParam = new SppScanParam();
    }

    public static AllScanParam createByBleScanParam(BleScanParam bleScanParam) {
        return new AllScanParam().setScanDeviceStrategy(bleScanParam.getScanDeviceStrategy()).setBleScanMode(bleScanParam.getBleScanMode()).setAllowRepeatCallback(bleScanParam.isAllowRepeatCallback()).setSkipNoneNameDevice(bleScanParam.isSkipNoneNameDevice()).setScanTimeout(bleScanParam.getScanTimeout());
    }

    public SppScanParam getSppScanParam() {
        return this.sppScanParam;
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.BleScanParam, com.jieli.bluetooth_connect.bean.scan.ScanParam
    public AllScanParam setAllowRepeatCallback(boolean z10) {
        return (AllScanParam) super.setAllowRepeatCallback(z10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.BleScanParam
    public AllScanParam setBleScanMode(int i10) {
        return (AllScanParam) super.setBleScanMode(i10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.BleScanParam, com.jieli.bluetooth_connect.bean.scan.ScanParam
    public AllScanParam setScanDeviceStrategy(ScanStrategy scanStrategy) {
        return (AllScanParam) super.setScanDeviceStrategy(scanStrategy);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.BleScanParam, com.jieli.bluetooth_connect.bean.scan.ScanParam
    public AllScanParam setScanTimeout(long j10) {
        return (AllScanParam) super.setScanTimeout(j10);
    }

    @Override // com.jieli.bluetooth_connect.bean.scan.BleScanParam, com.jieli.bluetooth_connect.bean.scan.ScanParam
    public AllScanParam setSkipNoneNameDevice(boolean z10) {
        return (AllScanParam) super.setSkipNoneNameDevice(z10);
    }

    public AllScanParam setSppScanParam(SppScanParam sppScanParam) {
        this.sppScanParam = sppScanParam;
        return this;
    }
}
