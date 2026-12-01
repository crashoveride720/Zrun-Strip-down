package com.jieli.jl_bt_ota.interfaces.p256bt;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.model.BleScanMessage;

/* JADX INFO: loaded from: classes4.dex */
public interface IBtAssistantCallback {
    void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10);

    void onAdapterStatus(boolean z10, boolean z11);

    void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i10);

    void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onDiscoveryStatus(boolean z10, boolean z11);

    void onHfpStatus(BluetoothDevice bluetoothDevice, int i10);
}
