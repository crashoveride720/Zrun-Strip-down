package com.jieli.bluetooth_connect.bean.ble;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.util.BluetoothUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BoundDeviceParam {
    private static final int RETRY_LIMIT = 2;
    private final BluetoothDevice device;
    private int retryCount;
    private final int retryLimit;
    private long startTime;

    public BoundDeviceParam(BluetoothDevice bluetoothDevice, int i10) {
        this.device = bluetoothDevice;
        this.retryLimit = i10;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public int getRetryLimit() {
        return this.retryLimit;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public boolean isOverLimit() {
        int i10 = this.retryCount + 1;
        this.retryCount = i10;
        return i10 > this.retryLimit;
    }

    public boolean isSameDevice(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceEquals(this.device, bluetoothDevice);
    }

    public void reset() {
        this.startTime = 0L;
        this.retryCount = 0;
    }

    public BoundDeviceParam setStartTime(long j10) {
        this.startTime = j10;
        return this;
    }

    public BoundDeviceParam(BluetoothDevice bluetoothDevice) {
        this(bluetoothDevice, 2);
    }
}
