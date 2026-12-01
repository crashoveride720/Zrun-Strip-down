package com.jieli.watchtool.tool.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BluetoothEventListener {
    public void onAdapterStatus(boolean z10) {
    }

    public void onBleMtuChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
    }

    public void onBtDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
    }

    public void onBtDiscoveryStatus(boolean z10, boolean z11) {
    }

    public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
    }

    public void onError(ErrorInfo errorInfo) {
    }

    public void onReceiveData(BluetoothDevice bluetoothDevice, byte[] bArr) {
    }

    public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
    }

    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
    }
}
