package com.qix.library.sdk;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.qix.library.bean.BluetoothLeDevice;

/* JADX INFO: loaded from: classes3.dex */
public interface BTConnectListener {
    void onBleDataBlockChanged(BluetoothGatt bluetoothGatt, int i10, int i11);

    void onCommand_d2a(byte[] bArr);

    void onCommand_d2a_raw(byte[] bArr);

    void onConnectDevice(BluetoothDevice bluetoothDevice);

    void onConnectState(int i10);

    void onScanDevice(BluetoothLeDevice bluetoothLeDevice);
}
