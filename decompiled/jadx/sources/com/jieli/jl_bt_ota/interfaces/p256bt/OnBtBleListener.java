package com.jieli.jl_bt_ota.interfaces.p256bt;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OnBtBleListener extends BluetoothGattCallback {
    public abstract void onBleConnection(BluetoothDevice bluetoothDevice, int i10);

    public void onConnectionUpdatedCallback(BluetoothGatt bluetoothGatt, int i10, int i11, int i12, int i13) {
    }

    public void onSwitchBleDevice(BluetoothDevice bluetoothDevice) {
    }
}
