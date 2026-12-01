package com.jieli.jl_bt_ota.interfaces.p256bt;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public interface OnBtListener {
    void onConnection(BluetoothDevice bluetoothDevice, int i10);

    void onReceivedData(BluetoothDevice bluetoothDevice, byte[] bArr);
}
