package com.jieli.watchtool.data.bean;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceConnectionData {
    private BluetoothDevice device;
    private int status;

    public DeviceConnectionData(BluetoothDevice bluetoothDevice, int i10) {
        setDevice(bluetoothDevice);
        setStatus(i10);
    }

    private void setDevice(BluetoothDevice bluetoothDevice) {
        this.device = bluetoothDevice;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }

    public String toString() {
        return "DeviceConnectionData{device=" + this.device + ", status=" + this.status + '}';
    }
}
