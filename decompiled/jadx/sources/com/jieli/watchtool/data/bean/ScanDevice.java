package com.jieli.watchtool.data.bean;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.watchtool.util.AppUtil;

/* JADX INFO: loaded from: classes4.dex */
public class ScanDevice {
    private int connectStatus = 0;
    private BleScanMessage mBleScanMessage;
    private BluetoothDevice mDevice;

    public ScanDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        setDevice(bluetoothDevice);
        setBleScanMessage(bleScanMessage);
    }

    private void setDevice(BluetoothDevice bluetoothDevice) {
        this.mDevice = bluetoothDevice;
    }

    public BleScanMessage getBleScanMessage() {
        return this.mBleScanMessage;
    }

    public int getConnectStatus() {
        return this.connectStatus;
    }

    public BluetoothDevice getDevice() {
        return this.mDevice;
    }

    public void setBleScanMessage(BleScanMessage bleScanMessage) {
        this.mBleScanMessage = bleScanMessage;
    }

    public void setConnectStatus(int i10) {
        this.connectStatus = i10;
    }

    public String toString() {
        return "ScanDevice{mDevice=" + AppUtil.printBtDeviceInfo(this.mDevice) + ", connectStatus=" + this.connectStatus + ", mBleScanMessage=" + this.mBleScanMessage + '}';
    }
}
