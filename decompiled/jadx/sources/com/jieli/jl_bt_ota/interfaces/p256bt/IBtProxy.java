package com.jieli.jl_bt_ota.interfaces.p256bt;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public interface IBtProxy {
    void setOnBtListener(OnBtListener onBtListener);

    boolean writeData(BluetoothDevice bluetoothDevice, byte[] bArr);
}
