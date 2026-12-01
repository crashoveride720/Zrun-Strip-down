package com.jieli.bluetooth_connect.bean.scan;

import com.jieli.bluetooth_connect.impl.scan.NoneScanStrategy;
import com.jieli.bluetooth_connect.impl.scan.ScanStrategy;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ScanParam {
    public static int SCAN_MIN_TIMEOUT = 2000;
    private final int scanType;
    private boolean isAllowRepeatCallback = false;
    private boolean isSkipNoneNameDevice = true;
    private ScanStrategy.Param scanStrategyParam = new ScanStrategy.Param();
    private ScanStrategy scanStrategy = new NoneScanStrategy();
    private long scanTimeout = 8000;

    public ScanParam(int i10) {
        this.scanType = i10;
    }

    public ScanStrategy getScanDeviceStrategy() {
        return this.scanStrategy;
    }

    public ScanStrategy.Param getScanStrategyParam() {
        return this.scanStrategyParam;
    }

    public long getScanTimeout() {
        return this.scanTimeout;
    }

    public int getScanType() {
        return this.scanType;
    }

    public boolean isAllowRepeatCallback() {
        return this.isAllowRepeatCallback;
    }

    public boolean isSkipNoneNameDevice() {
        return this.isSkipNoneNameDevice;
    }

    public ScanParam setAllowRepeatCallback(boolean z10) {
        this.isAllowRepeatCallback = z10;
        return this;
    }

    public ScanParam setScanDeviceStrategy(ScanStrategy scanStrategy) {
        this.scanStrategy = scanStrategy;
        return this;
    }

    public ScanParam setScanStrategyParam(ScanStrategy.Param param) {
        this.scanStrategyParam = param;
        return this;
    }

    public ScanParam setScanTimeout(long j10) {
        int i10 = SCAN_MIN_TIMEOUT;
        if (j10 < i10) {
            j10 = i10;
        }
        this.scanTimeout = j10;
        return this;
    }

    public ScanParam setSkipNoneNameDevice(boolean z10) {
        this.isSkipNoneNameDevice = z10;
        return this;
    }

    public String toString() {
        return "ScanParam{scanType=" + this.scanType + ", isAllowRepeatCallback=" + this.isAllowRepeatCallback + ", isSkipNoneNameDevice=" + this.isSkipNoneNameDevice + ", scanTimeout=" + this.scanTimeout + ",\nscanStrategyParam=" + this.scanStrategyParam + ", scanStrategy=" + this.scanStrategy + '}';
    }
}
