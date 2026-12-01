package com.jieli.jl_rcsp.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public interface IBluetoothProxy {
    BluetoothDevice getConnectedDevice();

    boolean isDeviceConnected(BluetoothDevice bluetoothDevice);

    void notifyBtDeviceConnection(BluetoothDevice bluetoothDevice, int i10);

    void notifyReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr);

    boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);

    void setCmdSnGenerator(CmdSnGenerator cmdSnGenerator);
}
