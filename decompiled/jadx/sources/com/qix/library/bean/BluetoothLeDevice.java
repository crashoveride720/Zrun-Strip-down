package com.qix.library.bean;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes3.dex */
public class BluetoothLeDevice {
    private BluetoothDevice bluetoothDevice;
    private int protocolType;
    private int rssi;
    private boolean supportHID;

    public BluetoothLeDevice(BluetoothDevice bluetoothDevice, int i10) {
        this.bluetoothDevice = bluetoothDevice;
        this.rssi = i10;
    }

    public BluetoothDevice getDevice() {
        return this.bluetoothDevice;
    }

    public int getProtocolType() {
        return this.protocolType;
    }

    public int getRssi() {
        return this.rssi;
    }

    public boolean isSupportHID() {
        return this.supportHID;
    }

    public void setDevice(BluetoothDevice bluetoothDevice) {
        this.bluetoothDevice = bluetoothDevice;
    }

    public void setProtocolType(int i10) {
        this.protocolType = i10;
    }

    public void setRssi(int i10) {
        this.rssi = i10;
    }

    public void setSupportHID(boolean z10) {
        this.supportHID = z10;
    }

    public String toString() {
        return "BluetoothLeDevice{address=" + this.bluetoothDevice.getAddress() + ",name=" + this.bluetoothDevice.getName() + ", rssi=" + this.rssi + ", supportHID=" + this.supportHID + '}';
    }
}
